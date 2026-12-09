"use client";

import { useEffect, useState } from "react";

export type SessionState = "checking" | "active" | "unavailable" | "blocked";

/**
 * Makes sure the visitor has a session before any content is requested.
 *
 * Asks `/api/cw/login` for the current state; if there is none it asks the same
 * endpoint to sign in with the account the site ships with. `active` means the
 * calls that follow will work; `unavailable` means the API could not be reached,
 * which the caller shows as a connection failure.
 */
export function useSession(): { state: SessionState; message?: string; retry: () => void } {
  const [state, setState] = useState<SessionState>("checking");
  const [message, setMessage] = useState<string>();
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
      if (res?.ok) {
        setState("active");
        return;
      }
      // A rejection needs the visitor's own account; a dead connection does not.
      setMessage(res?.message);
      setState(res?.code === "SIGN_IN_UNAVAILABLE" ? "blocked" : "unavailable");
    })();
    return () => {
      cancelled = true;
    };
  }, [tick]);

  return { state, message, retry: () => setTick((t) => t + 1) };
}
