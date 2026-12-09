"use client";

import { useCallback, useEffect, useRef, useState } from "react";
import { useRouter, useSearchParams } from "next/navigation";
import { Suspense } from "react";
import Link from "next/link";

/**
 * The gate. A fresh visit signs itself in with the account the site ships with
 * and goes straight into the batches list — no form, nothing to type.
 *
 * If the API cannot be reached the page says so plainly and offers Retry; it
 * never reports the account as wrong. The manual form only appears if the
 * automatic sign-in is turned off (`CW_LOGIN_NUMBER` empty) or the visitor asks
 * to sign in with a different account.
 */
function Gate() {
  const router = useRouter();
  const params = useSearchParams();
  const next = params.get("next") || "/";
  const tried = useRef(false);

  const [state, setState] = useState<"working" | "blocked" | "manual">("working");
  const [message, setMessage] = useState("");
  const [reason, setReason] = useState<string>("");
  const [busy, setBusy] = useState(false);
  const [number, setNumber] = useState("");
  const [password, setPassword] = useState("");
  const [formError, setFormError] = useState("");
  const [showKey, setShowKey] = useState(false);
  const [key, setKey] = useState("");
  const [keyMsg, setKeyMsg] = useState("");
  const [keyBusy, setKeyBusy] = useState(false);

  const saveKey = async () => {
    setKeyBusy(true);
    setKeyMsg("");
    const res = await fetch("/api/cw/authkey", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ authKey: key.trim() }),
    })
      .then((r) => r.json())
      .catch(() => ({ ok: false, message: "The server could not be reached." }));
    setKeyBusy(false);
    setKeyMsg(res.ok ? "Saved." : res.message || "That key was not accepted.");
    if (res.ok) setTimeout(() => setShowKey(false), 900);
  };

  const auto = useCallback(async () => {
    setState("working");
    const res = await fetch("/api/cw/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ auto: true }),
    })
      .then((r) => r.json())
      .catch(() => ({ ok: false, message: "The server could not be reached." }));

    if (res.ok) {
      router.replace(next);
      router.refresh();
      return;
    }
    // An account that is not configured falls back to the form; anything else is
    // a connection problem, which is stated as such.
    if (res.code === "NOT_CONFIGURED") {
      setState("manual");
      return;
    }
    setMessage(res.message || "The server could not be reached.");
    // The automatic sign-in is a convenience, not a gate: if the API rejects it,
    // offer the manual form rather than stopping the visitor here.
    if (res.code === "SIGN_IN_UNAVAILABLE") {
      setReason(res.message || "");
      setState("manual");
      return;
    }
    setState("blocked");
  }, [next, router]);

  useEffect(() => {
    if (tried.current) return;
    tried.current = true;
    auto();
  }, [auto]);

  const submit = async (e: React.FormEvent) => {
    e.preventDefault();
    setBusy(true);
    setFormError("");
    const res = await fetch("/api/cw/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ number, password, remember: true }),
    })
      .then((r) => r.json())
      .catch(() => ({ ok: false, message: "The server could not be reached." }));
    setBusy(false);
    if (res.ok) {
      router.replace(next);
      router.refresh();
    } else {
      setFormError(res.message || "Sign-in could not be completed.");
    }
  };

  return (
    <div className="flex min-h-dvh flex-col bg-canvas">
      <div className="bg-brand px-4 pb-8 pt-10 text-white">
        <div className="mx-auto flex max-w-md flex-col items-center gap-2 text-center">
          <span className="flex h-14 w-14 items-center justify-center rounded-full bg-white text-brand ring-4 ring-white/25">
            <svg viewBox="0 0 24 24" width="26" height="26" aria-hidden>
              <path d="M5 20V4l6 4 3-4 5 3v9l-4 3-4-3-6 4Z" fill="currentColor" opacity="0.92" />
            </svg>
          </span>
          <h1 className="text-xl font-bold tracking-tight">SixEightFive</h1>
          <p className="text-xs text-white/80">Loading your batches and lectures.</p>
        </div>
      </div>

      <div className="mx-auto -mt-5 w-full max-w-md flex-1 px-4 pb-10">
        <div className="rounded-2xl border border-line bg-surface p-4 shadow-lg">
          {state === "working" && (
            <div className="flex flex-col items-center gap-3 py-8">
              <span className="h-6 w-6 animate-spin rounded-full border-2 border-brand/25 border-t-brand" />
              <p className="text-xs text-muted">Signing in…</p>
            </div>
          )}

          {state === "blocked" && (
            <div className="space-y-3">
              <p className="flex items-center gap-1.5 text-xs font-bold">
                <span className="rounded bg-rose-600 px-1.5 py-0.5 text-[10px] uppercase tracking-wide text-white">
                  Failed
                </span>
                Could not connect
              </p>
              <p className="text-[11px] leading-relaxed text-muted">{message}</p>
              <div className="flex flex-wrap gap-2">
                <button
                  onClick={auto}
                  className="rounded-full bg-brand px-3 py-1.5 text-[11px] font-semibold text-white"
                >
                  Retry
                </button>
                <Link
                  href="/status"
                  className="rounded-full border border-line px-3 py-1.5 text-[11px] font-semibold"
                >
                  Connection test
                </Link>
                <button
                  onClick={() => setState("manual")}
                  className="rounded-full border border-line px-3 py-1.5 text-[11px] font-semibold"
                >
                  Sign in manually
                </button>
              </div>
            </div>
          )}

          {state === "manual" && (
            <form onSubmit={submit} className="space-y-3">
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
              {reason && !formError && (
                <p className="text-[11px] leading-relaxed text-muted">{reason}</p>
              )}
              {formError && <p className="text-[11px] font-medium text-warn">{formError}</p>}
              <button
                disabled={busy || number.length < 10 || !password}
                className="w-full rounded-lg bg-brand py-2.5 text-sm font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Signing in…" : "Sign in"}
              </button>

              <button
                type="button"
                onClick={() => setShowKey((v) => !v)}
                className="w-full text-center text-[11px] font-semibold text-muted hover:text-brand"
              >
                {showKey ? "Hide auth key" : "Have an auth key?"}
              </button>

              {showKey && (
                <div className="space-y-2 rounded-lg border border-line bg-canvas p-2.5">
                  <input
                    value={key}
                    onChange={(e) => setKey(e.target.value.trim().slice(0, 16))}
                    placeholder="16-character auth key"
                    className="w-full rounded-lg border border-line bg-surface p-2.5 font-mono text-xs outline-none focus:border-brand"
                  />
                  <button
                    type="button"
                    onClick={saveKey}
                    disabled={keyBusy || key.length !== 16}
                    className="w-full rounded-lg bg-brand py-2 text-xs font-semibold text-white disabled:opacity-50"
                  >
                    {keyBusy ? "Checking…" : "Save key"}
                  </button>
                  {keyMsg && <p className="text-[11px] text-muted">{keyMsg}</p>}
                </div>
              )}
            </form>
          )}
        </div>
      </div>
    </div>
  );
}

export default function LoginPage() {
  return (
    <Suspense fallback={<div className="p-8 text-sm text-muted">Loading…</div>}>
      <Gate />
    </Suspense>
  );
}
