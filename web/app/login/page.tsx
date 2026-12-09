"use client";

import { useEffect, useState } from "react";
import { useRouter, useSearchParams } from "next/navigation";
import { Suspense } from "react";
import Link from "next/link";
import { CheckIcon, InfoIcon, KeyIcon, UserIcon } from "@/components/icons";

/**
 * Sign-in screen. This is the landing page until a session exists — nothing else
 * loads before it. The account number and password (or an existing token), with
 * an option to remember the login on the server.
 */
function LoginInner() {
  const router = useRouter();
  const params = useSearchParams();
  const next = params.get("next") || "/";

  const [mode, setMode] = useState<"password" | "authkey">("password");
  const [useToken, setUseToken] = useState(false);
  const [number, setNumber] = useState("");
  const [password, setPassword] = useState("");
  const [token, setToken] = useState("");
  const [authKey, setAuthKey] = useState("");
  const [remember, setRemember] = useState(true);
  const [busy, setBusy] = useState(false);
  const [msg, setMsg] = useState<{ ok: boolean; text: string; detail?: string }>();
  const [storage, setStorage] = useState<any>();

  const loadStorage = () =>
    fetch("/api/cw/storage")
      .then((r) => r.json())
      .then(setStorage)
      .catch(() => {});

  useEffect(() => {
    loadStorage();
  }, []);

  const submit = async (e: React.FormEvent) => {
    e.preventDefault();
    setBusy(true);
    setMsg(undefined);
    try {
      const res = await fetch("/api/cw/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(
          useToken
            ? { token, remember }
            : { number: number.trim(), password, remember },
        ),
      });
      const json = await res.json();
      if (json.ok) {
        const where =
          json.saved?.backend === "supabase"
            ? "saved to your database"
            : json.saved?.path
              ? `saved to ${json.saved.path}`
              : "session started";
        setMsg({ ok: true, text: `Signed in. Login ${where}.` });
        loadStorage();
        router.replace(next);
        router.refresh();
      } else {
        setMsg({ ok: false, text: json.message ?? "Sign-in failed.", detail: json.code });
      }
    } catch (e: any) {
      setMsg({ ok: false, text: e?.message ?? "Network error.", detail: "NETWORK" });
    } finally {
      setBusy(false);
    }
  };

  // One click re-uses the login already saved on the server.
  const resume = async () => {
    setBusy(true);
    setMsg(undefined);
    try {
      const res = await fetch("/api/cw/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ resume: true, number: number.trim(), remember: true }),
      });
      const json = await res.json();
      if (json.ok) {
        router.replace(next);
        router.refresh();
      } else {
        setMsg({ ok: false, text: json.message ?? "Could not restore the saved login.", detail: json.code });
        loadStorage();
      }
    } catch (e: any) {
      setMsg({ ok: false, text: e?.message ?? "Network error.", detail: "NETWORK" });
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
          ? { ok: true, text: "Access key accepted." }
          : { ok: false, text: json.message ?? "Key rejected. It must be 16 characters.", detail: "BAD_KEY" },
      );
    } finally {
      setBusy(false);
    }
  };

  return (
    <div className="flex min-h-dvh flex-col bg-canvas">
      {/* brand strip */}
      <div className="bg-brand px-4 pb-8 pt-10 text-white">
        <div className="mx-auto flex max-w-md flex-col items-center gap-2 text-center">
          <span className="flex h-14 w-14 items-center justify-center rounded-full bg-white text-brand ring-4 ring-white/25">
            <svg viewBox="0 0 24 24" width="26" height="26" aria-hidden>
              <path d="M5 20V4l6 4 3-4 5 3v9l-4 3-4-3-6 4Z" fill="currentColor" opacity="0.92" />
            </svg>
          </span>
          <h1 className="text-xl font-bold tracking-tight">cwbyifallertzia</h1>
          <p className="text-xs text-white/80">Sign in to load your batches and lectures.</p>
        </div>
      </div>

      <div className="mx-auto -mt-5 w-full max-w-md flex-1 px-4 pb-10">
        <div className="rounded-2xl border border-line bg-surface p-4 shadow-lg">
          {storage?.hasStored && (
            <div className="mb-3 flex items-center justify-between gap-2 rounded-xl border border-brand/30 bg-brand/5 px-3 py-2">
              <span className="text-[11px] leading-tight text-muted">
                A saved login was found
                {storage.user ? (
                  <>
                    {" for "}
                    <strong className="text-ink">{storage.user}</strong>
                  </>
                ) : null}
                .
              </span>
              <button
                type="button"
                onClick={resume}
                disabled={busy}
                className="shrink-0 rounded-full bg-brand px-3 py-1 text-[11px] font-semibold text-white disabled:opacity-50"
              >
                Use it
              </button>
            </div>
          )}

          <div className="mb-3 flex rounded-full border border-line bg-canvas p-1">
            <button
              onClick={() => setMode("password")}
              className={`flex flex-1 items-center justify-center gap-1.5 rounded-full py-1.5 text-xs font-semibold ${
                mode === "password" ? "bg-brand text-white" : "text-muted"
              }`}
            >
              <UserIcon size={14} /> Sign in
            </button>
            <button
              onClick={() => setMode("authkey")}
              className={`flex flex-1 items-center justify-center gap-1.5 rounded-full py-1.5 text-xs font-semibold ${
                mode === "authkey" ? "bg-brand text-white" : "text-muted"
              }`}
            >
              <KeyIcon size={14} /> Access key
            </button>
          </div>

          {mode === "password" ? (
            <form onSubmit={submit} className="space-y-3">
              {!useToken ? (
                <>
                  <div>
                    <label className="mb-1 block text-xs font-semibold" htmlFor="number">
                      Number
                    </label>
                    <input
                      id="number"
                      type="tel"
                      inputMode="numeric"
                      autoComplete="tel"
                      value={number}
                      onChange={(e) => setNumber(e.target.value.replace(/[^0-9]/g, "").slice(0, 10))}
                      placeholder="10-digit mobile number"
                      className="w-full rounded-lg border border-line bg-canvas p-2.5 text-sm tracking-wide outline-none focus:border-brand"
                    />
                  </div>
                  <div>
                    <label className="mb-1 block text-xs font-semibold" htmlFor="password">
                      Password
                    </label>
                    <input
                      id="password"
                      type="password"
                      autoComplete="current-password"
                      value={password}
                      onChange={(e) => setPassword(e.target.value)}
                      className="w-full rounded-lg border border-line bg-canvas p-2.5 text-sm outline-none focus:border-brand"
                    />
                  </div>
                </>
              ) : (
                <div>
                  <label className="mb-1 block text-xs font-semibold" htmlFor="token">
                    Session token
                  </label>
                  <textarea
                    id="token"
                    rows={4}
                    value={token}
                    onChange={(e) => setToken(e.target.value)}
                    className="w-full rounded-lg border border-line bg-canvas p-2 font-mono text-[11px] outline-none focus:border-brand"
                  />
                </div>
              )}

              <label className="flex items-start gap-2 text-[11px] text-muted">
                <input
                  type="checkbox"
                  checked={remember}
                  onChange={(e) => setRemember(e.target.checked)}
                  className="mt-0.5 h-3.5 w-3.5 accent-[#488259]"
                />
                <span>
                  Remember this login. Your details are encrypted before being saved
                  {storage?.backend === "supabase" ? " in the database" : " on the server"}.
                </span>
              </label>

              <button
                disabled={busy || (useToken ? !token.trim() : number.trim().length < 10 || !password)}
                className="w-full rounded-lg bg-brand py-2.5 text-sm font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Signing in…" : "Sign in"}
              </button>
              <button
                type="button"
                onClick={() => setUseToken((v) => !v)}
                className="w-full text-center text-[11px] font-medium text-brand"
              >
                {useToken ? "Use number & password" : "Use a token instead"}
              </button>
            </form>
          ) : (
            <form onSubmit={saveKey} className="space-y-3">
              <div>
                <label className="mb-1 block text-xs font-semibold" htmlFor="authkey">
                  16-character access key
                </label>
                <input
                  id="authkey"
                  value={authKey}
                  onChange={(e) => setAuthKey(e.target.value.toUpperCase())}
                  maxLength={16}
                  placeholder="XXXXXXXXXXXXXXXX"
                  className="w-full rounded-lg border border-line bg-canvas p-2.5 text-center font-mono text-sm tracking-[0.3em] outline-none focus:border-brand"
                />
              </div>
              <button
                disabled={busy || authKey.trim().length !== 16}
                className="w-full rounded-lg bg-brand py-2.5 text-sm font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Checking…" : "Save access key"}
              </button>
              <p className="text-[11px] text-muted">
                Sign in with your number and password first, then add the key if some content stays locked.
              </p>
            </form>
          )}

          {msg && (
            <div
              className={`mt-3 rounded-lg px-3 py-2 text-[11px] ${
                msg.ok
                  ? "bg-brand/10 text-brand"
                  : "bg-rose-50 text-rose-700 dark:bg-rose-500/10 dark:text-rose-300"
              }`}
            >
              <p className="flex items-start gap-1.5 font-semibold">
                {msg.ok ? <CheckIcon size={13} className="mt-0.5 shrink-0" /> : null}
                {msg.text}
              </p>
              {msg.detail && <p className="mt-0.5 font-mono text-[10px] opacity-70">code: {msg.detail}</p>}
            </div>
          )}
        </div>

        {storage && (
          <div className="mt-3 flex items-start gap-2 rounded-xl border border-line bg-surface/70 px-3 py-2 text-[10px] leading-relaxed text-muted">
            <InfoIcon size={12} className="mt-0.5 shrink-0" />
            <span>
              {storage.note}
              {storage.path ? (
                <>
                  {" "}
                  <code className="break-all">{storage.path}</code>
                </>
              ) : null}
            </span>
          </div>
        )}

        <p className="mt-4 text-center text-[11px] text-muted">
          <Link href="/status" className="font-semibold text-brand underline">
            Connection test
          </Link>
        </p>
      </div>
    </div>
  );
}

export default function LoginPage() {
  return (
    <Suspense fallback={<div className="p-8 text-sm text-muted">Loading…</div>}>
      <LoginInner />
    </Suspense>
  );
}
