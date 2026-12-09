/**
 * Decide whether a media URL must go through the media proxy. Protected CDNs are
 * proxied (they need server-side auth); public CORS-enabled hosts load directly.
 */
const PROXY_SUFFIX = [
  ".asmultiverse.org",
  ".careerwill.com",
  ".careerwillapp.com",
  ".brightcove.com",
  ".brightcove.net",
  ".amazonaws.com",
  ".cloudfront.net",
  ".akamaized.net",
  ".googleusercontent.com",
];
const DIRECT_HOSTS = [
  "test-streams.mux.dev",
  "dash.akamaized.net",
  "download.blender.org",
  "storage.googleapis.com",
  "edge.api.brightcove.com",
];
/** Everything that is not a known public host goes through the proxy. */
const ALWAYS_PROXY = ["download", "pdf", "notes", "file"];

export function mediaUrl(url: string): string {
  if (!url) return url;
  let parsed: URL;
  try {
    parsed = new URL(url, typeof window !== "undefined" ? window.location.origin : "http://localhost");
  } catch {
    return url;
  }
  if (parsed.origin === (typeof window !== "undefined" ? window.location.origin : "")) return url;
  const host = parsed.hostname.toLowerCase();
  if (DIRECT_HOSTS.some((h) => host === h)) return url;
  // protected CDNs, and anything that looks like a document download
  const looksLikeDocument = ALWAYS_PROXY.some(
    (k) => parsed.pathname.toLowerCase().includes(k) || parsed.search.toLowerCase().includes(k),
  );
  if (looksLikeDocument || PROXY_SUFFIX.some((s) => host.endsWith(s))) {
    return `/api/cw/file?u=${encodeURIComponent(url)}`;
  }
  if (parsed.protocol !== "http:" && parsed.protocol !== "https:") return url;
  return `/api/cw/file?u=${encodeURIComponent(url)}`;
}

/** Hosts that may be proxied by /api/cw/file. */
export const PROXY_ALLOWED_SUFFIX = PROXY_SUFFIX;
