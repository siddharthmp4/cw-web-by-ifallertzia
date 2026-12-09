import { verifyAuthKey } from "@/lib/api";
import { json, COOKIE } from "@/lib/server-ctx";

export async function POST(req: Request) {
  const body = await req.json().catch(() => ({}));
  const authKey = String(body.authKey ?? "").trim();
  const res = await verifyAuthKey(authKey, { clientId: body.clientId });
  const ok = res.ok && Boolean(res.data?.valid);
  const headers = new Headers({ "Cache-Control": "no-store" });
  if (ok) headers.append("Set-Cookie", `cw_authkey=${encodeURIComponent(authKey)}; ${COOKIE}; Max-Age=${60 * 60 * 24 * 90}`);
  return new Response(JSON.stringify({ ok, data: res.data, upstream: res.upstream, message: res.message }), {
    status: 200,
    headers,
  });
}
