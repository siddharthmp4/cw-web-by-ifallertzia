import { loginWithPassword, loginWithToken } from "@/lib/api";
import { getSession, json, sessionCookie, COOKIE } from "@/lib/server-ctx";
import { saveCredentials, findCredentials, forget, readToken, storageBackend } from "@/lib/credentials";

/**
 * Sign in with email + password, or with an existing token.
 * Optional `remember` stores the credentials encrypted so the next visit can be
 * restored without typing them again.
 */
export async function POST(req: Request) {
  const body = await req.json().catch(() => ({}));
  const clientId = String(body.clientId ?? "cwbyifallertzia");
  const email = String(body.email ?? "").trim();
  const password = String(body.password ?? "");
  const token = String(body.token ?? "").trim();
  const remember = Boolean(body.remember);
  const save = Boolean(body.save);
  const resume = Boolean(body.resume);

  const current = await getSession();
  let stored: { token: string; authKey?: string } | null = null;

  // "Remember me" restore: no form input, reuse the encrypted record already on
  // the server so a returning visitor lands straight in the app.
  if (resume) {
    stored = email && password ? await findCredentials(email, password) : null;
    const fallbackToken = stored ? null : await readToken(email || undefined);
    const saved: { token: string; authKey?: string } | null = stored ?? (fallbackToken ? { token: fallbackToken } : null);
    if (!saved) return json({ ok: false, code: "NO_SAVED_LOGIN", message: "No saved login yet." }, 404);
    const check = await loginWithToken(saved.token, { clientId });
    if (!check.ok || !(check.data?.token || saved.token)) {
      return json({ ok: false, code: "SESSION_EXPIRED", message: "The saved login has expired — sign in again." }, 401);
    }
    const headers = new Headers({ "Cache-Control": "no-store" });
    headers.append(
      "Set-Cookie",
      sessionCookie({
        token: check.data?.token || saved.token,
        user: check.data?.user ?? current.user ?? email,
        clientId,
        authKey: saved.authKey ?? current.authKey,
        at: Date.now(),
      }),
    );
    headers.append("Set-Cookie", `cw_remember=1; Path=/; SameSite=Lax; Max-Age=${60 * 60 * 24 * 365}`);
    return new Response(
      JSON.stringify({ ok: true, resumed: true, user: check.data?.user ?? current.user ?? null }),
      { status: 200, headers },
    );
  }

  let res;
  if (email && password) {
    res = await loginWithPassword(email, password, { clientId });
  } else if (token) {
    res = await loginWithToken(token, { clientId });
  } else if (email && remember) {
    // re-login from the encrypted store
    stored = await findCredentials(email, password);
    if (!stored) return json({ ok: false, code: "BAD_CREDENTIALS", message: "Saved credentials did not match." }, 401);
    res = await loginWithToken(stored.token, { clientId });
  } else {
    return json({ ok: false, code: "MISSING_FIELDS", message: "Email and password are required." }, 400);
  }

  const sessionToken = res.data?.token || token || stored?.token || "";
  if (!res.ok || !sessionToken) {
    return json(
      {
        ok: false,
        code: res.status === 401 || res.status === 403 ? "INVALID_CREDENTIALS" : "UPSTREAM",
        message: res.message ?? "Sign-in failed.",
        status: res.status,
      },
      401,
    );
  }

  const authKey = stored?.authKey ?? current.authKey;
  let saved: { saved: boolean; backend: string; path?: string; error?: string } | undefined;
  if (save && email) {
    saved = await saveCredentials({ email, password, token: sessionToken, authKey });
  } else if (remember && email) {
    saved = await saveCredentials({ email, password, token: sessionToken, authKey });
  }

  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append(
    "Set-Cookie",
    sessionCookie({
      token: sessionToken,
      user: res.data?.user ?? email,
      clientId,
      authKey,
      at: Date.now(),
    }),
  );
  headers.append("Set-Cookie", `cw_remember=${remember || save ? "1" : "0"}; Path=/; SameSite=Lax; Max-Age=${60 * 60 * 24 * 365}`);

  return new Response(
    JSON.stringify({
      ok: true,
      user: res.data?.user ?? email,
      saved,
      storage: { backend: storageBackend(), path: saved?.path },
    }),
    { status: 200, headers },
  );
}

/** Current session state, including whether credentials are remembered. */
export async function GET() {
  const s = await getSession();
  return json({
    ok: true,
    signedIn: Boolean(s.token),
    user: s.user ?? null,
    hasAuthKey: Boolean(s.authKey),
  });
}

/** Sign out. `forget=1` also deletes the stored credentials. */
export async function DELETE(req: Request) {
  const s = await getSession();
  const forgetAll = new URL(req.url).searchParams.get("forget") === "1";
  if (forgetAll && s.user) await forget(s.user);
  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append("Set-Cookie", `cw_session=; ${COOKIE}; Max-Age=0`);
  headers.append("Set-Cookie", `cw_remember=; Path=/; Max-Age=0`);
  return new Response(JSON.stringify({ ok: true }), { status: 200, headers });
}
