/**
 * Signed upstream client — a faithful port of the APK's
 * `qgrapx.C0126` (HeaderUtil), `qgrapx.C0344` (HMAC signer) and `qgrapx.C0229`
 * (RequestNetworkController). Server-side only: the HMAC secret must never
 * reach the browser.
 *
 * NOTE: `secret` is kept in config.ts, not here, so this module stays generic.
 */

export const DEFAULT_SECRET = "1mBD4OQnsBMBaN6oISWwTmryX1lHjkW9XLZhsirCOT0=";
/** hard-coded "startapi" id from MainActivity.m445() */
export const START_API = "5eb393ee95fab7468a79d187";
/** remote config document (RunnableC0158) */
export const CONFIG_URL = "https://abhiguru143.github.io/asmultiverse/app.json";
/** brightcove account used for live classes (C0109) */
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

/** HMAC-SHA256(ts, secret) base64 — mirrors C0344.m2532 */
export async function madxSignature(ts: string, secret = DEFAULT_SECRET) {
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

/** Base64(ts) with NO_WRAP, like android.util.Base64.NO_WRAP */
export function madxAuthKey(ts: string) {
  return Buffer.from(ts, "utf8").toString("base64");
}

/**
 * Build the header set of C0126.m2279() plus the per-request signature headers.
 */
export async function buildHeaders(input: SigningInput): Promise<Record<string, string>> {
  const ts = String(Math.floor(Date.now() / 1000));
  return {
    "x-Client-Id": input.clientId || "fallback-web",
    token: input.token || "",
    usertype: "",
    appver: input.appVer || "21.06",
    apptype: "android",
    Connection: "keep-alive",
    "Cache-Control": "no-cache",
    "Content-Type": "application/json",
    "MadX-Auth-Key": madxAuthKey(ts),
    "MadX-Auth-Signature": await madxSignature(ts, input.secret || DEFAULT_SECRET),
    "X-Auth-Key": input.authKey || "",
  };
}

/** GET/POST with the APK's semantics: querystring for GET, JSON body for POST. */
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
