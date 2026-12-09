/**
 * Media/PDF proxy. Many media hosts send no CORS headers and expect server-side
 * auth, so requests are forwarded from here. Only allow-listed hosts may be fetched.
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
 * Media is usually served from these families; add your own with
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
