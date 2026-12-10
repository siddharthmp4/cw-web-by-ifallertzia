"use client";

import { Suspense, useEffect, useState } from "react";
import { useRouter } from "next/navigation";

/**
 * Sign-in. Nothing happens on its own: the visitor types the number and the
 * password, and the site signs in with exactly that. Once in, it opens the app.
 */
function Gate() {
  const router = useRouter();

  const [checking, setChecking] = useState(true);
  const [number, setNumber] = useState("");
  const [password, setPassword] = useState("");
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState("");

  // already signed in (a previous visit) → straight in
  useEffect(() => {
    let live = true;
    fetch("/api/cw/login", { cache: "no-store" })
      .then((r) => r.json())
      .then((j) => {
        if (!live) return;
        if (j?.signedIn) {
          router.replace("/");
          router.refresh();
          return;
        }
        setChecking(false);
      })
      .catch(() => live && setChecking(false));
    return () => {
      live = false;
    };
  }, [router]);

  const submit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (busy) return;
    setBusy(true);
    setError("");
    const res = await fetch("/api/cw/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ number, password, remember: true }),
    })
      .then((r) => r.json())
      .catch(() => ({ ok: false, message: "The server could not be reached." }));
    setBusy(false);
    if (res.ok) {
      router.replace("/");
      router.refresh();
      return;
    }
    setError(res.message || "Sign-in could not be completed.");
  };

  return (
    <div className="flex min-h-dvh flex-col bg-canvas">
      <div className="bg-brand px-4 pb-10 pt-12 text-white">
        <div className="mx-auto flex max-w-sm flex-col items-center gap-2 text-center">
          <span className="text-2xl font-extrabold tracking-tight">SixEightFive</span>
          <p className="text-[11px] text-white/80">made with ♥️ by Rishi</p>
        </div>
      </div>

      <div className="mx-auto -mt-6 w-full max-w-sm flex-1 px-4 pb-10">
        <div className="rounded-2xl border border-line bg-surface p-4 shadow-lg">
          {checking ? (
            <div className="flex flex-col items-center gap-3 py-10">
              <span className="h-6 w-6 animate-spin rounded-full border-2 border-brand/25 border-t-brand" />
            </div>
          ) : (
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

              {error && <p className="text-[11px] font-medium text-warn">{error}</p>}

              <button
                disabled={busy || number.length < 10 || !password}
                className="w-full rounded-lg bg-brand py-2.5 text-sm font-semibold text-white disabled:opacity-50"
              >
                {busy ? "Signing in…" : "Sign in"}
              </button>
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
