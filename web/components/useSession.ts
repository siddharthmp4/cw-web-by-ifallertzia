"use client";

import { useEffect, useState } from "react";

export type SessionState = "checking" | "active" | "unavailable" | "blocked";

/**
 * Reports whether the visitor already has a session. It never signs anyone in: a
 * session is created only by the form on /login, with the number and password
 * the visitor types.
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
      setMessage(current?.message);
      setState("blocked");
    })();
    return () => {
      cancelled = true;
    };
  }, [tick]);

  return { state, message, retry: () => setTick((t) => t + 1) };
}
