"use client";

import { useEffect, useState } from "react";

export type SessionState = "checking" | "active" | "unavailable";

/**
 * Makes sure the visitor has a session before any content is requested.
 *
 * Asks `/api/cw/login` for the current state; if there is none it asks the same
 * endpoint to sign in with the account the site ships with. `active` means the
 * calls that follow will work; `unavailable` means the API could not be reached,
 * which the caller shows as a connection failure.
 */
export function useSession(): { state: SessionState; retry: () => void } {
  const [state, setState] = useState<SessionState>("checking");
  const [tick, setTick] = useState(0);

  useEffect(() => {
    let cancelled = false;
    setState("checking");
    (async () => {
      const current = await fetch("/api/cw/login", { cache: "no-store" })
        .then((r) => r.json())
        .catch(() => null);
      if (cancelled) return;
      if (current?.signedIn) {
        setState("active");
        return;
      }
      const res = await fetch("/api/cw/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ auto: true }),
      })
        .then((r) => r.json())
        .catch(() => null);
      if (cancelled) return;
      setState(res?.ok ? "active" : "unavailable");
    })();
    return () => {
      cancelled = true;
    };
  }, [tick]);

  return { state, retry: () => setTick((t) => t + 1) };
}
