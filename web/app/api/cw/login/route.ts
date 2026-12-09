import { loginWithToken } from "@/lib/api";
import { json } from "@/lib/server-ctx";

function encodeSession(obj: Record<string, unknown>) {
  return Buffer.from(JSON.stringify(obj), "utf8").toString("base64url");
}

export async function POST(req: Request) {
  const body = await req.json().catch(() => ({}));
  const token = String(body.token ?? "").trim();
  if (!token) return json({ ok: false, message: "Token required" }, 400);

  const res = await loginWithToken(token, { clientId: body.clientId });
  const payload = encodeSession({ token: res.data.token || token, clientId: body.clientId });
  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append(
    "Set-Cookie",
    `cw_session=${payload}; Path=/; HttpOnly; SameSite=Lax; Max-Age=${60 * 60 * 24 * 30}`,
  );
  return new Response(JSON.stringify({ ok: res.ok, upstream: res.upstream, message: res.message }), {
    status: 200,
    headers,
  });
}

export async function DELETE() {
  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append("Set-Cookie", "cw_session=; Path=/; HttpOnly; SameSite=Lax; Max-Age=0");
  return new Response(JSON.stringify({ ok: true }), { status: 200, headers });
}
