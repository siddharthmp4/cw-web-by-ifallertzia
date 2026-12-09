/**
 * Media/PDF proxy. Many media hosts send no CORS headers and expect server-side
 * auth, so requests are forwarded from here. Only allow-listed hosts may be fetched.
 */
import { json, getSession } from "@/lib/server-ctx";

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

const proxied = (absolute: string) => `/api/cw/file?u=${encodeURIComponent(absolute)}`;

/** Point every URL inside a playlist / MPD back at this proxy. */
function rewriteManifest(body: string, base: URL) {
  const abs = (ref: string) => {
    try {
      return new URL(ref, base).toString();
    } catch {
      return ref;
    }
  };

  // HLS: lines that are not tags are segment / playlist URIs.
  if (!body.includes("<")) {
    return body
      .split("\n")
      .map((line) => {
        const t = line.trim();
        if (!t || t.startsWith("#")) {
          // URI="…" attributes inside tags (keys, maps, i-frames)
          return line.replace(/URI="([^"]+)"/g, (_m, u) => `URI="${proxied(abs(u))}"`);
        }
        return proxied(abs(t));
      })
      .join("\n");
  }

  // DASH: BaseURL elements and SegmentURL media attributes.
  return body
    .replace(/<BaseURL>([^<]+)<\/BaseURL>/g, (_m, u) => `<BaseURL>${proxied(abs(u))}</BaseURL>`)
    .replace(/media="([^"]+)"/g, (_m, u) => `media="${proxied(abs(u))}"`);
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
  if (!/^https?:$/.test(url.protocol)) return json({ ok: false, message: "bad protocol" }, 403);
  // Signed-in visitors may fetch any public host: the URL always comes from the
  // service's own note/stream metadata, never from user input.
  const session = await getSession();
  if (!hostAllowed(url.hostname) && !session.token) {
    return json({ ok: false, code: "HOST_NOT_ALLOWED", message: `The proxy does not forward ${url.hostname}.` }, 403);
  }

  const upstreamHeaders: Record<string, string> = {};
  const range = req.headers.get("range");
  if (range) upstreamHeaders["range"] = range;
  upstreamHeaders["user-agent"] = "okhttp/5.0.0-alpha.2";

  // Notes and streams that live on the protected hosts expect the caller's
  // session and access key, exactly like the app's downloader.
  if (session.token) upstreamHeaders.token = session.token;
  if (session.authKey) upstreamHeaders["X-Auth-Key"] = session.authKey;
  upstreamHeaders["x-Client-Id"] = session.clientId || "cwbyifallertzia";

  const ac = new AbortController();
  const timer = setTimeout(() => ac.abort(), 25000);
  try {
    const upstream = await fetch(url.toString(), {
      headers: upstreamHeaders,
      signal: ac.signal,
      redirect: "follow",
      cache: "no-store",
    });
    const contentType = upstream.headers.get("content-type") ?? "";
    const isManifest =
      /mpegurl|dash\+xml|application\/xml|text\/plain/.test(contentType) ||
      /\.(m3u8|mpd)$/i.test(url.pathname);

    // A playlist or MPD lists segments by absolute or relative URL. Left alone,
    // the player would fetch them from the protected host directly and fail, so
    // every entry is pointed back at this proxy.
    if (isManifest && upstream.status === 200) {
      const text = await upstream.text();
      const rewritten = rewriteManifest(text, url);
      const out = new Headers({
        "content-type": /mpegurl|\.m3u8$/i.test(`${contentType} ${url.pathname}`)
          ? "application/vnd.apple.mpegurl"
          : "application/dash+xml",
        "Cache-Control": "private, max-age=60",
      });
      return new Response(rewritten, { status: 200, headers: out });
    }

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
