"use client";

import { useCallback, useEffect, useRef, useState } from "react";

export interface ApiState<T> {
  data: T | undefined;
  loading: boolean;
  /** human-readable failure reason */
  error?: string;
  /** HTTP status of the failed call (0 = network) */
  status?: number;
  /** machine code, e.g. NOT_AUTHORISED */
  code?: string;
  upstream?: "live" | "demo";
  reload: () => void;
}

/** Tiny fetch hook with abort + reload, used by every page. */
export function useApi<T>(url: string | null, deps: unknown[] = []): ApiState<T> {
  const [data, setData] = useState<T>();
  const [loading, setLoading] = useState(Boolean(url));
  const [error, setError] = useState<string>();
  const [status, setStatus] = useState<number>();
  const [code, setCode] = useState<string>();
  const [upstream, setUpstream] = useState<"live" | "demo">();
  const [tick, setTick] = useState(0);
  const ctrl = useRef<AbortController | null>(null);

  const reload = useCallback(() => setTick((t) => t + 1), []);

  useEffect(() => {
    if (!url) {
      setData(undefined);
      setLoading(false);
      return;
    }
    ctrl.current?.abort();
    const ac = new AbortController();
    ctrl.current = ac;
    setLoading(true);
    setError(undefined);
    fetch(url, { signal: ac.signal })
      .then(async (r) => {
        const json = await r.json();
        if (ac.signal.aborted) return;
        setData(json?.data);
        setUpstream(json?.upstream);
        if (json && json.ok === false) {
          setError(json.message ?? "request failed");
          setStatus(json.status ?? 0);
          setCode(json.code);
        } else {
          setError(undefined);
          setStatus(undefined);
          setCode(undefined);
        }
      })
      .catch((e) => {
        if (e?.name !== "AbortError") {
          setError(e?.message ?? "network error");
          setStatus(0);
          setCode("NETWORK");
        }
      })
      .finally(() => {
        if (!ac.signal.aborted) setLoading(false);
      });
    return () => ac.abort();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [url, tick, ...deps]);

  return { data, loading, error, status, code, upstream, reload };
}

/** Debounce helper for the search box. */
export function useDebounced<T>(value: T, delay = 350): T {
  const [v, setV] = useState(value);
  useEffect(() => {
    const t = setTimeout(() => setV(value), delay);
    return () => clearTimeout(t);
  }, [value, delay]);
  return v;
}
