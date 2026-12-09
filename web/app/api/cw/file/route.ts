/**
 * Media/PDF proxy.
 *
 * Why it exists (and why it's not a free-for-all):
 *  - Media hosts (Brightcove, S3, `downloadApi`) send no CORS headers and need
 *    `Range` support; hls.js/dash.js and PDF.js are happier going same-origin.
 *  - The signed upstream may require the `X-Auth-Key` / cookies the browser does
 *    not have.
 *
 * SSRF guard — only these origins may be proxied:
 */
import { json } from "@/lib/server-ctx";

const ALLOWED_HOSTS = new Set([
  "storage.googleapis.com",
  "test-streams.mux.dev",
  "dash.akamaized.net",
  "download.blender.org",
  "edge.api.brightcove.com",
  "players.akamai.com",
  "d2qohgpffhaffh.cloudfront.net",
  "picsum.photos",
  "d1d3xs5gc9g0yj.cloudfront.net",
]);

/**
 * Any host that appears in a thumbnail / poster / notes URL also needs to pass.
 * CareerWill media is usually served from these families; add your own with
 * CW_MEDIA_HOSTS="host1,host2" if a CDN is missing.
 */
const ALLOWED_SUFFIX = [
  ".asmultiverse.org",
  ".careerwill.com",
  ".careerwillapp.com",
  ".brightcove.com",
  ".brightcove.net",
  ".amazonaws.com",
  ".cloudfront.net",
  ".akamaized.net",
  ".googleusercontent.com",
  ".cloudinary.com",
  ".digitaloceanspaces.com",
  ".azureedge.net",
  ".b-cdn.net",
  ".mux.com",
];

function extraHosts() {
  return (process.env.CW_MEDIA_HOSTS ?? "")
    .split(",")
    .map((h) => h.trim().toLowerCase())
    .filter(Boolean);
}

function hostAllowed(host: string) {
  const h = host.toLowerCase();
  if (ALLOWED_HOSTS.has(h)) return true;
  if (extraHosts().includes(h)) return true;
  return ALLOWED_SUFFIX.some((s) => h.endsWith(s));
}

export async function GET(req: Request) {
  const target = new URL(req.url).searchParams.get("u");
  if (!target) return json({ ok: false, message: "missing u" }, 400);
  let url: URL;
  try {
    url = new URL(target);
  } catch {
    return json({ ok: false, message: "bad url" }, 400);
  }
  if (!/^https?:$/.test(url.protocol) || !hostAllowed(url.hostname)) {
    return json({ ok: false, message: "host not allowed" }, 403);
  }

  const upstreamHeaders: Record<string, string> = {};
  const range = req.headers.get("range");
  if (range) upstreamHeaders["range"] = range;
  const ua = req.headers.get("user-agent");
  if (ua) upstreamHeaders["user-agent"] = ua;

  const ac = new AbortController();
  const timer = setTimeout(() => ac.abort(), 25000);
  try {
    const upstream = await fetch(url.toString(), {
      headers: upstreamHeaders,
      signal: ac.signal,
      redirect: "follow",
      cache: "no-store",
    });
    const out = new Headers();
    for (const h of ["content-type", "content-length", "content-range", "accept-ranges", "last-modified", "etag"]) {
      const v = upstream.headers.get(h);
      if (v) out.set(h, v);
    }
    out.set("Cache-Control", "private, max-age=300");
    out.set("Access-Control-Allow-Origin", "same-origin");
    return new Response(upstream.body, { status: upstream.status, headers: out });
  } catch (e: any) {
    return json({ ok: false, message: e?.message ?? "proxy error" }, 502);
  } finally {
    clearTimeout(timer);
  }
}
