/**
 * Decide whether a media URL must go through our signed/authorised proxy.
 *
 * - Upstream (asmultiverse / careerwill / brightcove / S3) media needs the
 *   server-side auth that the browser doesn't have → proxy it.
 * - Public CORS-enabled demo CDNs are fetched directly by the browser, so the
 *   player isn't limited by the server's own egress.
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
const DIRECT_HOSTS = ["test-streams.mux.dev", "dash.akamaized.net", "download.blender.org", "storage.googleapis.com"];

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
  if (!parsed.protocol.startsWith("http") && !PROXY_SUFFIX.some((s) => host.endsWith(s))) return url;
  return `/api/cw/file?u=${encodeURIComponent(url)}`;
}

/** Hosts that may be proxied by /api/cw/file (kept in sync with the route). */
export const PROXY_ALLOWED_SUFFIX = PROXY_SUFFIX;
