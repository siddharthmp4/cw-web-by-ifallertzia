"use client";

import { useEffect, useState } from "react";
import { InfoIcon } from "./icons";

interface Row {
  label: string;
  status: number;
  rows: number;
  message: string | null;
}

/**
 * Shown under an empty list so "nothing here" always has a reason attached.
 * It asks /api/cw/probe for the same batch/subject/chapter/topic the screen is
 * showing and prints one line per upstream call: what it answered and how many
 * rows came back. An empty screen then explains itself instead of looking blank.
 */
export function WhyEmpty({
  batchId,
  subjectId,
  chapterId,
  topicId,
}: {
  batchId: string;
  subjectId?: string;
  chapterId?: string;
  topicId?: string;
}) {
  const [open, setOpen] = useState(false);
  const [rows, setRows] = useState<Row[] | null>(null);
  const [playback, setPlayback] = useState<Record<string, unknown> | null>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (!open || !batchId) return;
    const qs = new URLSearchParams({ batchId });
    if (subjectId) qs.set("subjectId", subjectId);
    if (chapterId) qs.set("chapterId", chapterId);
    if (topicId) qs.set("topicId", topicId);
    setError(null);
    fetch(`/api/cw/probe?${qs.toString()}`)
      .then((r) => r.json())
      .then((j) => {
        if (j?.ok === false && !j?.results) {
          setError(j.message ?? "the check could not run");
          return;
        }
        setRows(
          (j?.results ?? []).map((r: any) => ({
            label: r.label,
            status: r.status,
            rows: r.rows,
            message: r.message,
          })),
        );
        setPlayback(j?.playback ?? null);
      })
      .catch((e) => setError(String(e?.message ?? e)));
  }, [open, batchId, subjectId, chapterId, topicId]);

  if (!batchId) return null;

  return (
    <div className="mt-3 rounded-xl border border-line bg-surface p-3">
      <button
        onClick={() => setOpen((v) => !v)}
        className="flex w-full items-center gap-1.5 text-left text-[11px] font-semibold text-brand"
      >
        <InfoIcon size={12} />
        {open ? "Hide the API check" : "Why is this empty? Run the API check"}
      </button>

      {open && (
        <div className="mt-2 space-y-1 font-mono text-[10px] leading-relaxed">
          {error && <p className="text-rose-600">check failed: {error}</p>}
          {!rows && !error && <p className="text-muted">asking the service…</p>}
          {rows?.map((r) => (
            <p key={r.label} className="flex flex-wrap gap-x-2">
              <span className={r.status >= 200 && r.status < 400 && r.rows > 0 ? "text-emerald-600" : "text-rose-600"}>
                {String(r.status).padStart(3, " ")}
              </span>
              <span className="text-muted">{r.label}</span>
              <span className="text-muted">· rows {r.rows}</span>
              {r.message && <span className="opacity-70">· {r.message}</span>}
            </p>
          ))}
          {playback && Boolean((playback as any).drm) && (
            <p className="flex flex-wrap gap-x-2">
              <span
                className={(playback as any).drm.link ? "text-emerald-600" : "text-rose-600"}
              >
                {String((playback as any).drm.status ?? 0).padStart(3, " ")}
              </span>
              <span className="text-muted">drm link</span>
              <span className="opacity-70">
                {(playback as any).drm.link
                  ? "stream link issued"
                  : `no stream link${(playback as any).drm.message ? ` · ${(playback as any).drm.message}` : ""}`}
              </span>
            </p>
          )}
          {playback && (
            <p className="flex flex-wrap gap-x-2 border-t border-line pt-1">
              <span className={playback.playable ? "text-emerald-600" : "text-rose-600"}>
                {String(playback.status ?? 0).padStart(3, " ")}
              </span>
              <span className="text-muted">class-detail</span>
              <span className="text-muted">· ext {String(playback.lessonExt ?? "?")}</span>
              <span className="opacity-70">
                · {playback.playable ? "playable" : `no link${playback.message ? ` · ${playback.message}` : ""}`}
              </span>
            </p>
          )}
        </div>
      )}
    </div>
  );
}
