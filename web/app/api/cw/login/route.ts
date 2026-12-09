import { loginWithPassword, loginWithToken } from "@/lib/api";
import { json, encodeSession, COOKIE } from "@/lib/server-ctx";

/**
 * Two sign-in paths, both from SigninActivity:
 *   • email + password  → POST /login-other   (response data.token)
 *   • existing JWT      → GET  /login-token
 * On success the token is stored in an httpOnly cookie, like SharedPreferences `tok`.
 */
export async function POST(req: Request) {
  const body = await req.json().catch(() => ({}));
  const clientId = String(body.clientId ?? "cw-web");
  const email = String(body.email ?? "").trim();
  const password = String(body.password ?? "");
  const token = String(body.token ?? "").trim();

  let res;
  if (email && password) {
    res = await loginWithPassword(email, password, { clientId });
  } else if (token) {
    res = await loginWithToken(token, { clientId });
  } else {
    return json({ ok: false, message: "Email + password or a token is required." }, 400);
  }

  const sessionToken = res.data?.token || token;
  if (!res.ok || !sessionToken) {
    return json({
      ok: false,
      upstream: res.upstream,
      message: res.message ?? "Sign-in failed. Check the credentials and that the upstream is reachable.",
    });
  }

  const payload = encodeSession({ token: sessionToken, user: res.data?.user ?? email, clientId });
  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append("Set-Cookie", `cw_session=${payload}; ${COOKIE}; Max-Age=${60 * 60 * 24 * 30}`);
  return new Response(JSON.stringify({ ok: true, upstream: res.upstream, user: res.data?.user ?? email }), {
    status: 200,
    headers,
  });
}

export async function GET() {
  const { sessionCtx } = await import("@/lib/server-ctx");
  const ctx = await sessionCtx();
  return json({ ok: true, signedIn: Boolean(ctx.token), user: ctx.user ?? null });
}

export async function DELETE() {
  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append("Set-Cookie", `cw_session=; ${COOKIE}; Max-Age=0`);
  return new Response(JSON.stringify({ ok: true }), { status: 200, headers });
}
