"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import { Header, PageContainer } from "@/components/Shell";
import { CheckIcon, InfoIcon, KeyIcon, UserIcon } from "@/components/icons";

/**
 * SigninActivity port.
 * The APK supports two sign-in paths:
 *   1. token login (`/login-token`) — a JWT you paste in
 *   2. email/password (`/login-other`)
 * plus a 16-char `X-Auth-Key` that unlocks paid routes (`/generate` + `/verify`).
 */
export default function LoginPage() {
  const router = useRouter();
  const [mode, setMode] = useState<"token" | "authkey">("token");
  const [token, setToken] = useState("");
  const [authKey, setAuthKey] = useState("");
  const [busy, setBusy] = useState(false);
  const [msg, setMsg] = useState<{ ok: boolean; text: string }>();

  const submitToken = async (e: React.FormEvent) => {
    e.preventDefault();
    setBusy(true);
    setMsg(undefined);
    try {
      const res = await fetch("/api/cw/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ token }),
      });
      const json = await res.json();
      if (json.ok) {
        setMsg({ ok: true, text: "Signed in. Session stored on this device." });
        setTimeout(() => router.push("/batches"), 700);
      } else {
        setMsg({ ok: false, text: json.message ?? "Could not sign in." });
      }
    } finally {
      setBusy(false);
    }
  };

  const submitKey = async (e: React.FormEvent) => {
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
      if (json.ok) setMsg({ ok: true, text: "Auth key accepted — paid routes unlocked." });
      else setMsg({ ok: false, text: "Invalid key. It must be 16 characters." });
    } finally {
      setBusy(false);
    }
  };

  return (
    <>
      <Header title="Sign in" back />
      <PageContainer>
        <div className="mx-auto max-w-md">
          <div className="mb-4 rounded-2xl bg-brand p-4 text-white shadow">
            <p className="text-lg font-bold">Welcome back</p>
            <p className="text-xs text-white/80">
              Sign in to sync your session. Favourites, history and downloads stay on this device.
            </p>
          </div>

          <div className="mb-4 flex rounded-full border border-line bg-surface p-1">
            <button
              onClick={() => setMode("token")}
              className={`flex flex-1 items-center justify-center gap-1.5 rounded-full py-1.5 text-xs font-semibold ${
                mode === "token" ? "bg-brand text-white" : "text-muted"
              }`}
            >
              <UserIcon size={14} /> Token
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

          {mode === "token" ? (
            <form onSubmit={submitToken} className="space-y-3 rounded-2xl border border-line bg-surface p-4">
              <label className="block text-xs font-semibold" htmlFor="token">
                Session token (JWT)
              </label>
              <textarea
                id="token"
                value={token}
                onChange={(e) => setToken(e.target.value)}
                rows={4}
                placeholder="eyJhbGciOi...."
                className="w-full rounded-lg border border-line bg-canvas p-2 font-mono text-[11px] outline-none focus:border-brand"
              />
              <button
                disabled={busy || !token.trim()}
                className="w-full rounded-lg bg-brand py-2 text-xs font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Verifying…" : "Sign in with token"}
              </button>
            </form>
          ) : (
            <form onSubmit={submitKey} className="space-y-3 rounded-2xl border border-line bg-surface p-4">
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
                The APK generates this key through its own task flow (`/generate` → `/verify`). It is
                required by paid routes and sent as the <code>X-Auth-Key</code> header.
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
              className={`mt-3 flex items-center gap-1.5 rounded-lg px-3 py-2 text-[11px] font-medium ${
                msg.ok
                  ? "bg-brand/10 text-brand"
                  : "bg-rose-50 text-rose-600 dark:bg-rose-500/10 dark:text-rose-400"
              }`}
            >
              {msg.ok && <CheckIcon size={13} />} {msg.text}
            </p>
          )}
        </div>
      </PageContainer>
    </>
  );
}
