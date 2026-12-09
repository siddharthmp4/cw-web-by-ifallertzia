/**
 * Signed API client. Server-side only: the signing secret never reaches the
 * browser.
 */

export const DEFAULT_SECRET = "1mBD4OQnsBMBaN6oISWwTmryX1lHjkW9XLZhsirCOT0=";
/** config bootstrap id */
export const START_API = "5eb393ee95fab7468a79d187";
/** remote config document */
export const CONFIG_URL = "https://abhiguru143.github.io/asmultiverse/app.json";
/** account used for live classes */
export const BRIGHTCOVE_ACCOUNT = "6206459123001";

export interface SigningInput {
  clientId: string;
  token?: string;
  appVer?: string;
  cwkey?: string;
  authKey?: string;
  secret?: string;
}

function b64urlToB64(s: string) {
  return s.replace(/-/g, "+").replace(/_/g, "/");
}

function bytesToB64(bytes: Uint8Array) {
  let bin = "";
  for (const b of bytes) bin += String.fromCharCode(b);
  return Buffer.from(bin, "binary").toString("base64");
}

/** HMAC-SHA256(ts, secret) base64 */
export async function signTimestamp(ts: string, secret = DEFAULT_SECRET) {
  const key = await crypto.subtle.importKey(
    "raw",
    Buffer.from(secret, "base64"),
    { name: "HMAC", hash: "SHA-256" },
    false,
    ["sign"],
  );
  const sig = await crypto.subtle.sign("HMAC", key, Buffer.from(ts, "utf8"));
  return b64urlToB64(bytesToB64(new Uint8Array(sig)));
}

/**
 * The session tag the service may append to a token. Requests must carry the
 * bare token; the app stores it stripped, so do the same.
 */
const TOKEN_TAGS = ["@ASMultiverseAppZ", "@ASMultiverse"];

/** Strip anything the service adds around a token before it is used as a header. */
export function cleanToken(raw?: string) {
  let t = String(raw ?? "").trim();
  if (!t) return "";
  t = t.replace(/^Bearer\s+/i, "").trim();
  for (const tag of TOKEN_TAGS) {
    if (t.endsWith(tag)) t = t.slice(0, -tag.length);
    if (t.startsWith(tag)) t = t.slice(tag.length);
  }
  return t.trim();
}

/** True when the value looked tagged (used by the probe, never shown in full). */
export function tokenLooksTagged(raw?: string) {
  const t = String(raw ?? "");
  return TOKEN_TAGS.some((tag) => t.includes(tag)) || /^Bearer\s/i.test(t);
}

/** Base64(ts) */
export function timestampKey(ts: string) {
  return Buffer.from(ts, "utf8").toString("base64");
}

/** Build the header set plus the per-request signature headers. */
export async function buildHeaders(input: SigningInput): Promise<Record<string, string>> {
  const ts = String(Math.floor(Date.now() / 1000));
  return {
    "x-Client-Id": input.clientId || "fallback-web",
    token: cleanToken(input.token),
    usertype: "",
    appver: input.appVer || "21.06",
    apptype: "android",
    Connection: "keep-alive",
    "Cache-Control": "no-cache",
    "Content-Type": "application/json",
    "MadX-Auth-Key": timestampKey(ts),
    "MadX-Auth-Signature": await signTimestamp(ts, input.secret || DEFAULT_SECRET),
    // only when there is a key: an empty X-Auth-Key header is read as a bad key
    ...(input.authKey ? { "X-Auth-Key": input.authKey } : {}),
  };
}

/** GET/POST helper: querystring for GET, JSON body for POST. */
export async function signedFetch(
  url: string,
  opts: {
    method?: "GET" | "POST";
    query?: Record<string, string | number | undefined>;
    body?: unknown;
    headers: Record<string, string>;
    timeoutMs?: number;
  },
): Promise<{ status: number; text: string; json: any }> {
  let finalUrl = url;
  if (opts.query && Object.keys(opts.query).length) {
    const u = new URL(url);
    for (const [k, v] of Object.entries(opts.query)) {
      if (v !== undefined) u.searchParams.set(k, String(v));
    }
    finalUrl = u.toString();
  }
  const ac = new AbortController();
  const timer = setTimeout(() => ac.abort(), opts.timeoutMs ?? 12000);
  try {
    const res = await fetch(finalUrl, {
      method: opts.method ?? "GET",
      headers: opts.headers,
      body: opts.method === "POST" ? JSON.stringify(opts.body ?? {}) : undefined,
      signal: ac.signal,
      cache: "no-store",
    });
    const text = await res.text();
    let json: any = null;
    try {
      json = JSON.parse(text);
    } catch {
      /* non-JSON upstream */
    }
    return { status: res.status, text, json };
  } finally {
    clearTimeout(timer);
  }
}
