import { loginWithPassword, loginWithToken, normaliseNumber } from "@/lib/api";
import { defaultAccount } from "@/lib/account";
import { getSession, json, sessionCookie, COOKIE } from "@/lib/server-ctx";
import { saveCredentials, findCredentials, forget, readToken, storageBackend } from "@/lib/credentials";

/**
 * Sign in with the account number and password (or an existing token), exactly
 * like the mobile app. Optional `remember` stores the credentials encrypted so
 * the next visit can be restored without typing them again.
 *
 * `{ auto: true }` (sent by the gate on first load) signs in with the account
 * baked into lib/account.ts, so the site opens straight into the batches list.
 */
export async function POST(req: Request) {
  const body = await req.json().catch(() => ({}));
  const clientId = String(body.clientId ?? "cwbyifallertzia");
  // the app signs in with a mobile number; `email` is still accepted as an alias
  const rawAccount = String(body.number ?? body.email ?? "").trim();
  const isNumber = /^[\d\s+()-]+$/.test(rawAccount);
  const number = isNumber ? normaliseNumber(rawAccount) : rawAccount;
  const email = number;
  const password = String(body.password ?? "");
  const token = String(body.token ?? "").trim();
  const remember = Boolean(body.remember);
  const save = Boolean(body.save);
  const resume = Boolean(body.resume);
  const autoMode = Boolean(body.auto);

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

  // The site signs in on its own with the account it ships with.
  let auto = false;
  let account = email;
  let secret = password;
  if (autoMode) {
    const preset = defaultAccount();
    if (!preset) {
      return json({ ok: false, code: "NOT_CONFIGURED", message: "No account configured." }, 500);
    }
    account = preset.number;
    secret = preset.password;
    auto = true;
  }

  let res;
  if (account && secret) {
    res = await loginWithPassword(account, secret, { clientId });
  } else if (token) {
    res = await loginWithToken(token, { clientId });
  } else if (email && remember) {
    // re-login from the encrypted store
    stored = await findCredentials(email, password);
    if (!stored) return json({ ok: false, code: "BAD_CREDENTIALS", message: "Saved credentials did not match." }, 401);
    res = await loginWithToken(stored.token, { clientId });
  } else {
    return json({ ok: false, code: "MISSING_FIELDS", message: "Number and password are required." }, 400);
  }

  const sessionToken = res.data?.token || token || stored?.token || "";
  if (!res.ok || !sessionToken) {
    // The gate shows a connection failure, never "wrong credentials" — the
    // account is fixed, so a rejection here means the API could not be reached.
    return json(
      {
        ok: false,
        code: res.status === 0 ? "UPSTREAM_UNREACHABLE" : "SIGN_IN_UNAVAILABLE",
        message: res.message ?? "Sign-in could not be completed.",
        status: res.status,
        auto,
        account: account ? `${account.slice(0, 2)}…${account.slice(-2)}` : null,
        raw: (res as any).raw,
        upstreamBody: (res as any).body,
      },
      502,
    );
  }

  const authKey = stored?.authKey ?? current.authKey;
  let saved: { saved: boolean; backend: string; path?: string; error?: string } | undefined;
  if ((save || remember || auto) && account) {
    saved = await saveCredentials({ account, password: secret, token: sessionToken, authKey });
  }

  const headers = new Headers({ "Cache-Control": "no-store" });
  headers.append(
    "Set-Cookie",
    sessionCookie({
      token: sessionToken,
      user: res.data?.user ?? account,
      clientId,
      authKey,
      at: Date.now(),
    }),
  );
  headers.append("Set-Cookie", `cw_remember=${remember || save ? "1" : "0"}; Path=/; SameSite=Lax; Max-Age=${60 * 60 * 24 * 365}`);

  return new Response(
    JSON.stringify({
      ok: true,
      user: res.data?.user ?? account,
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
