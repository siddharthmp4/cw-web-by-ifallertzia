"use client";

import Link from "next/link";
import { diagnose } from "@/lib/diagnose";
import type { ApiResult } from "@/lib/types";
import { CloseIcon, InfoIcon } from "./icons";

/**
 * Renders a failed request with a clear FAILED badge, the reason, and the steps
 * that usually fix it. Used anywhere a list can come back empty.
 */
export function Failure<T>({
  result,
  title = "Could not load",
  onRetry,
  compact,
}: {
  result?: ApiResult<T>;
  title?: string;
  onRetry?: () => void;
  compact?: boolean;
}) {
  const d = diagnose(result);
  if (d.status === "OK") return null;

  return (
    <div
      role="alert"
      className={`rounded-xl border border-rose-300/70 bg-rose-50 text-rose-800 dark:border-rose-500/30 dark:bg-rose-500/10 dark:text-rose-200 ${
        compact ? "px-3 py-2" : "p-3"
      }`}
    >
      <div className="flex items-start gap-2">
        <CloseIcon size={15} className="mt-0.5 shrink-0" />
        <div className="min-w-0 flex-1">
          <p className="flex flex-wrap items-center gap-1.5 text-xs font-bold">
            <span className="rounded bg-rose-600 px-1.5 py-0.5 text-[10px] uppercase tracking-wide text-white">
              Failed
            </span>
            {title}
            <span className="rounded bg-rose-600/15 px-1.5 py-0.5 font-mono text-[10px]">
              {result?.raw?.responseCode ? `${d.code} · ${result.raw.responseCode}` : d.code}
            </span>
          </p>
          <p className="mt-1 text-[11px] leading-relaxed">{d.reason}</p>
          {result?.message && (
            <p className="mt-1 break-words font-mono text-[10px] leading-relaxed opacity-90">
              service said: {result.message}
            </p>
          )}
          {result?.body && (
            <p className="mt-0.5 break-all font-mono text-[10px] leading-relaxed opacity-70">
              {result.body}
            </p>
          )}
          {!compact && d.fixes.length > 0 && (
            <>
              <p className="mt-2 flex items-center gap-1 text-[10px] font-semibold uppercase tracking-wide opacity-80">
                <InfoIcon size={11} /> Why and what to do
              </p>
              <ul className="mt-1 list-disc space-y-0.5 pl-4 text-[11px] leading-relaxed">
                {d.fixes.map((f) => (
                  <li key={f}>{f}</li>
                ))}
              </ul>
            </>
          )}
          <div className="mt-2 flex flex-wrap items-center gap-2">
            {onRetry && (
              <button
                onClick={onRetry}
                className="rounded-full bg-rose-600 px-2.5 py-1 text-[11px] font-semibold text-white"
              >
                Retry
              </button>
            )}
            <Link href="/status" className="rounded-full border border-rose-400/60 px-2.5 py-1 text-[11px] font-semibold">
              Connection test
            </Link>
          </div>
        </div>
      </div>
    </div>
  );
}
