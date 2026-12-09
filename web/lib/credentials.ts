import { readFile, writeFile, mkdir, rm } from "node:fs/promises";
import path from "node:path";
import { createCipheriv, createDecipheriv, randomBytes, scryptSync, timingSafeEqual } from "node:crypto";

/**
 * Encrypted credential store.
 *
 * The sign-in form can remember email + password — but never in plain text.
 * Each record is encrypted with AES-256-GCM using a key derived from:
 *
 *   CW_SECRET (or VERCEL_PROJECT_ID as a fallback)  +  a per-record salt
 *
 * Where it lands:
 *   • local / any Node host  →  <repo>/.data/credentials.json
 *   • Vercel                 →  /tmp/.cwbyifallertzia/credentials.json  (serverless FS
 *                               is read-only except /tmp, and /tmp is per-instance)
 *   • Supabase / KV / Redis  →  set SUPABASE_URL + SUPABASE_SERVICE_KEY and rows are
 *                               written there instead, which survives redeploys
 *
 * Every operation is best-effort: a failure never blocks sign-in.
 */

export interface CredentialRecord {
  id: string;
  /** mobile number the account signs in with */
  account: string;
  passwordEnc: string;
  token: string;
  authKey?: string;
  createdAt: string;
  updatedAt: string;
}

interface StoreFile {
  version: 1;
  records: CredentialRecord[];
}

const SUPABASE_URL = process.env.SUPABASE_URL;
const SUPABASE_KEY = process.env.SUPABASE_SERVICE_KEY;
const TABLE = process.env.SUPABASE_CREDENTIALS_TABLE || "cw_credentials";

export function storageBackend(): "supabase" | "file" {
  return SUPABASE_URL && SUPABASE_KEY ? "supabase" : "file";
}

export function storagePath(): string {
  if (process.env.CW_DATA_DIR) return path.join(process.env.CW_DATA_DIR, "credentials.json");
  // Vercel's filesystem is read-only apart from /tmp
  if (process.env.VERCEL) return path.join("/tmp", ".cwbyifallertzia", "credentials.json");
  return path.join(process.cwd(), "..", ".data", "credentials.json");
}

/* ── encryption ─────────────────────────────────────────────────────────── */

function masterSecret(): string {
  return (
    process.env.CW_SECRET ||
    process.env.VERCEL_PROJECT_ID ||
    "cwbyifallertzia-local-development-secret"
  );
}

function encrypt(plain: string): string {
  if (!plain) return "";
  const salt = randomBytes(16);
  const iv = randomBytes(12);
  const key = scryptSync(masterSecret(), salt, 32);
  const cipher = createCipheriv("aes-256-gcm", key, iv);
  const enc = Buffer.concat([cipher.update(plain, "utf8"), cipher.final()]);
  const tag = cipher.getAuthTag();
  return `v1.${salt.toString("base64url")}.${iv.toString("base64url")}.${tag.toString("base64url")}.${enc.toString("base64url")}`;
}

export function decrypt(payload: string): string {
  if (!payload?.startsWith("v1.")) return "";
  try {
    const [, saltB64, ivB64, tagB64, dataB64] = payload.split(".");
    const salt = Buffer.from(saltB64, "base64url");
    const iv = Buffer.from(ivB64, "base64url");
    const tag = Buffer.from(tagB64, "base64url");
    const data = Buffer.from(dataB64, "base64url");
    const key = scryptSync(masterSecret(), salt, 32);
    const decipher = createDecipheriv("aes-256-gcm", key, iv);
    decipher.setAuthTag(tag);
    return Buffer.concat([decipher.update(data), decipher.final()]).toString("utf8");
  } catch {
    return "";
  }
}

/* ── file backend ───────────────────────────────────────────────────────── */

async function readStore(): Promise<StoreFile> {
  try {
    const raw = await readFile(storagePath(), "utf8");
    const parsed = JSON.parse(raw) as StoreFile;
    if (!Array.isArray(parsed?.records)) return { version: 1, records: [] };
    // records written before the move to numbers carried `email`
    parsed.records = parsed.records.map((r: any) => ({ ...r, account: r.account ?? r.email ?? "" }));
    return parsed;
  } catch {
    return { version: 1, records: [] };
  }
}

async function writeStore(store: StoreFile) {
  const file = storagePath();
  await mkdir(path.dirname(file), { recursive: true });
  await writeFile(file, JSON.stringify(store, null, 2), { mode: 0o600 });
}

/* ── supabase backend ───────────────────────────────────────────────────── */

async function sb(pathname: string, init: RequestInit = {}) {
  const res = await fetch(`${SUPABASE_URL}/rest/v1/${pathname}`, {
    ...init,
    headers: {
      apikey: SUPABASE_KEY!,
      Authorization: `Bearer ${SUPABASE_KEY}`,
      "Content-Type": "application/json",
      Prefer: "return=representation",
      ...(init.headers ?? {}),
    },
    cache: "no-store",
  });
  if (!res.ok) throw new Error(`supabase ${res.status}`);
  return res.status === 204 ? null : res.json();
}

/* ── public API ─────────────────────────────────────────────────────────── */

export async function saveCredentials(input: {
  /** mobile number (or email) of the account */
  account: string;
  password?: string;
  token: string;
  authKey?: string;
}): Promise<{ saved: boolean; backend: string; path?: string; error?: string }> {
  const now = new Date().toISOString();
  try {
    if (storageBackend() === "supabase") {
      const existing = await sb(
        `${TABLE}?select=id,created_at&account=eq.${encodeURIComponent(input.account)}&limit=1`,
      );
      const row = {
        account: input.account,
        password_enc: input.password ? encrypt(input.password) : "",
        token: input.token,
        auth_key: input.authKey ?? "",
        updated_at: now,
      };
      if (Array.isArray(existing) && existing.length) {
        await sb(`${TABLE}?id=eq.${encodeURIComponent(existing[0].id)}`, {
          method: "PATCH",
          body: JSON.stringify(row),
        });
      } else {
        await sb(TABLE, { method: "POST", body: JSON.stringify({ ...row, created_at: now }) });
      }
      return { saved: true, backend: "supabase" };
    }

    const store = await readStore();
    const idx = store.records.findIndex((r) => r.account === input.account);
    const record: CredentialRecord = {
      id: idx >= 0 ? store.records[idx].id : randomBytes(8).toString("hex"),
      account: input.account,
      passwordEnc: input.password ? encrypt(input.password) : idx >= 0 ? store.records[idx].passwordEnc : "",
      token: input.token,
      authKey: input.authKey ?? (idx >= 0 ? store.records[idx].authKey : undefined),
      createdAt: idx >= 0 ? store.records[idx].createdAt : now,
      updatedAt: now,
    };
    if (idx >= 0) store.records[idx] = record;
    else store.records.push(record);
    await writeStore(store);
    return { saved: true, backend: "file", path: storagePath() };
  } catch (e: any) {
    return { saved: false, backend: storageBackend(), error: e?.message ?? "save failed" };
  }
}

export async function findCredentials(
  account: string,
  password: string,
): Promise<{ token: string; authKey?: string } | null> {
  try {
    if (storageBackend() === "supabase") {
      const rows = await sb(
        `${TABLE}?select=*&account=eq.${encodeURIComponent(account)}&limit=1`,
      );
      const row = Array.isArray(rows) ? rows[0] : null;
      if (!row) return null;
      const stored = decrypt(row.password_enc);
      if (!stored || !safeEqual(stored, password)) return null;
      return { token: row.token, authKey: row.auth_key || undefined };
    }
    const store = await readStore();
    const rec = store.records.find((r) => r.account === account);
    if (!rec) return null;
    const stored = decrypt(rec.passwordEnc);
    if (!stored || !safeEqual(stored, password)) return null;
    return { token: rec.token, authKey: rec.authKey };
  } catch {
    return null;
  }
}

export async function readToken(account?: string): Promise<string | null> {
  try {
    if (storageBackend() === "supabase") {
      const q = account ? `&account=eq.${encodeURIComponent(account)}` : "";
      const rows = await sb(`${TABLE}?select=token&limit=1${q}`);
      return Array.isArray(rows) && rows[0]?.token ? rows[0].token : null;
    }
    const store = await readStore();
    return store.records[0]?.token ?? null;
  } catch {
    return null;
  }
}

export async function forget(account: string) {
  try {
    if (storageBackend() === "supabase") {
      await sb(`${TABLE}?account=eq.${encodeURIComponent(account)}`, { method: "DELETE" });
      return;
    }
    const store = await readStore();
    store.records = store.records.filter((r) => r.account !== account);
    await writeStore(store);
  } catch {
    /* ignore */
  }
}

export async function wipeStore() {
  try {
    if (storageBackend() === "supabase") return;
    await rm(storagePath(), { force: true });
  } catch {
    /* ignore */
  }
}

function safeEqual(a: string, b: string) {
  const ab = Buffer.from(a);
  const bb = Buffer.from(b);
  if (ab.length !== bb.length) return false;
  return timingSafeEqual(ab, bb);
}
