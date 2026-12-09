"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";
import { Header, PageContainer } from "@/components/Shell";
import { CheckIcon, InfoIcon, KeyIcon, UserIcon } from "@/components/icons";

/**
 * SigninActivity — email + password (POST /login-other) or an existing JWT
 * (GET /login-token), plus the 16-char X-Auth-Key for paid routes.
 */
export default function LoginPage() {
  const router = useRouter();
  const [mode, setMode] = useState<"password" | "authkey">("password");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [token, setToken] = useState("");
  const [authKey, setAuthKey] = useState("");
  const [useToken, setUseToken] = useState(false);
  const [busy, setBusy] = useState(false);
  const [msg, setMsg] = useState<{ ok: boolean; text: string }>();
  const [session, setSession] = useState<{ signedIn: boolean; user?: string | null }>({ signedIn: false });

  const refresh = () =>
    fetch("/api/cw/login")
      .then((r) => r.json())
      .then((j) => setSession({ signedIn: Boolean(j.signedIn), user: j.user }))
      .catch(() => {});

  useEffect(() => {
    refresh();
  }, []);

  const submit = async (e: React.FormEvent) => {
    e.preventDefault();
    setBusy(true);
    setMsg(undefined);
    try {
      const res = await fetch("/api/cw/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(useToken ? { token } : { email, password }),
      });
      const json = await res.json();
      if (json.ok) {
        setMsg({ ok: true, text: `Signed in as ${json.user ?? "your account"}.` });
        refresh();
        setTimeout(() => router.push("/batches"), 800);
      } else {
        setMsg({ ok: false, text: json.message ?? "Sign-in failed." });
      }
    } catch (e: any) {
      setMsg({ ok: false, text: e?.message ?? "network error" });
    } finally {
      setBusy(false);
    }
  };

  const saveKey = async (e: React.FormEvent) => {
    e.preventDefault();
    setBusy(true);
    setMsg(undefined);
    try {
      const res = await fetch("/api/cw/authkey", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ authKey }),
      });
      const json = await res.json();
      setMsg(
        json.ok
          ? { ok: true, text: "Auth key accepted — paid routes unlocked." }
          : { ok: false, text: json.message ?? "Key rejected. It must be 16 characters and valid upstream." },
      );
      if (json.ok) setTimeout(() => router.push("/batches"), 800);
    } finally {
      setBusy(false);
    }
  };

  const signOut = async () => {
    await fetch("/api/cw/login", { method: "DELETE" });
    setSession({ signedIn: false });
    setMsg({ ok: true, text: "Signed out." });
  };

  return (
    <>
      <Header title="Sign in" back />
      <PageContainer>
        <div className="mx-auto max-w-md space-y-4">
          <div className="rounded-2xl bg-brand p-4 text-white shadow">
            <p className="text-lg font-bold">CareerWill account</p>
            <p className="text-xs text-white/80">
              Use the same email &amp; password as the CareerWill app. The session token is stored
              server-side in an httpOnly cookie.
            </p>
          </div>

          {session.signedIn && (
            <div className="flex items-center justify-between rounded-xl border border-brand/30 bg-brand/10 px-3 py-2">
              <p className="text-xs font-semibold text-brand">
                Signed in{session.user ? ` as ${session.user}` : ""}
              </p>
              <button onClick={signOut} className="text-[11px] font-semibold text-warn">
                Sign out
              </button>
            </div>
          )}

          <div className="flex rounded-full border border-line bg-surface p-1">
            <button
              onClick={() => setMode("password")}
              className={`flex flex-1 items-center justify-center gap-1.5 rounded-full py-1.5 text-xs font-semibold ${
                mode === "password" ? "bg-brand text-white" : "text-muted"
              }`}
            >
              <UserIcon size={14} /> Email &amp; password
            </button>
            <button
              onClick={() => setMode("authkey")}
              className={`flex flex-1 items-center justify-center gap-1.5 rounded-full py-1.5 text-xs font-semibold ${
                mode === "authkey" ? "bg-brand text-white" : "text-muted"
              }`}
            >
              <KeyIcon size={14} /> Auth key
            </button>
          </div>

          {mode === "password" ? (
            <form onSubmit={submit} className="space-y-3 rounded-2xl border border-line bg-surface p-4">
              {!useToken ? (
                <>
                  <label className="block text-xs font-semibold" htmlFor="email">
                    Email / user id
                  </label>
                  <input
                    id="email"
                    type="text"
                    autoComplete="username"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    placeholder="you@example.com"
                    className="w-full rounded-lg border border-line bg-canvas p-2 text-sm outline-none focus:border-brand"
                  />
                  <label className="block text-xs font-semibold" htmlFor="password">
                    Password
                  </label>
                  <input
                    id="password"
                    type="password"
                    autoComplete="current-password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    className="w-full rounded-lg border border-line bg-canvas p-2 text-sm outline-none focus:border-brand"
                  />
                </>
              ) : (
                <>
                  <label className="block text-xs font-semibold" htmlFor="token">
                    Existing session token (JWT)
                  </label>
                  <textarea
                    id="token"
                    rows={4}
                    value={token}
                    onChange={(e) => setToken(e.target.value)}
                    placeholder="eyJhbGciOi…"
                    className="w-full rounded-lg border border-line bg-canvas p-2 font-mono text-[11px] outline-none focus:border-brand"
                  />
                </>
              )}
              <button
                disabled={busy || (useToken ? !token.trim() : !email.trim() || !password)}
                className="w-full rounded-lg bg-brand py-2 text-xs font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Signing in…" : "Sign in"}
              </button>
              <button
                type="button"
                onClick={() => setUseToken((v) => !v)}
                className="w-full text-center text-[11px] font-medium text-brand"
              >
                {useToken ? "Use email & password instead" : "I have a token instead"}
              </button>
            </form>
          ) : (
            <form onSubmit={saveKey} className="space-y-3 rounded-2xl border border-line bg-surface p-4">
              <label className="block text-xs font-semibold" htmlFor="authkey">
                16-character auth key
              </label>
              <input
                id="authkey"
                value={authKey}
                onChange={(e) => setAuthKey(e.target.value.toUpperCase())}
                maxLength={16}
                placeholder="XXXXXXXXXXXXXXXX"
                className="w-full rounded-lg border border-line bg-canvas p-2 text-center font-mono text-sm tracking-[0.3em] outline-none focus:border-brand"
              />
              <p className="flex items-start gap-1 text-[10px] text-muted">
                <InfoIcon size={12} className="mt-0.5 shrink-0" />
                Sent as the <code>X-Auth-Key</code> header on every request. The APK generates one
                through its own task flow (<code>/generate</code> → <code>/verify</code>).
              </p>
              <button
                disabled={busy || authKey.trim().length !== 16}
                className="w-full rounded-lg bg-brand py-2 text-xs font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Checking…" : "Save auth key"}
              </button>
            </form>
          )}

          {msg && (
            <p
              className={`flex items-start gap-1.5 rounded-lg px-3 py-2 text-[11px] font-medium ${
                msg.ok
                  ? "bg-brand/10 text-brand"
                  : "bg-rose-50 text-rose-600 dark:bg-rose-500/10 dark:text-rose-400"
              }`}
            >
              {msg.ok && <CheckIcon size={13} className="mt-0.5 shrink-0" />} {msg.text}
            </p>
          )}

          <p className="text-center text-[11px] text-muted">
            Trouble connecting?{" "}
            <Link href="/status" className="font-semibold text-brand underline">
              Open the connection self-test
            </Link>
          </p>
        </div>
      </PageContainer>
    </>
  );
}
