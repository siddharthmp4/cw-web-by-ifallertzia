"use client";

import { useEffect, useState } from "react";
import Link from "next/link";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { HistoryIcon, PlayIcon, TrashIcon } from "@/components/icons";
import { clearHistory, getHistory, removeHistory, subscribe, type HistoryEntry } from "@/lib/store";
import { encodeLecture } from "@/lib/enc";

/** `history.historyListView` — LecturesActivity's watch history. */
export default function HistoryPage() {
  const [items, setItems] = useState<HistoryEntry[]>([]);
  useEffect(() => {
    const sync = () => setItems(getHistory());
    sync();
    return subscribe(sync);
  }, []);

  const href = (h: HistoryEntry) =>
    `/watch/${h.id}?batchId=${h.batchId}&l=${encodeLecture(h as unknown as Record<string, unknown>)}`;

  return (
    <>
      <Header title="Watch history" back />
      <PageContainer>
        {items.length > 0 && (
          <div className="mb-3 flex justify-end">
            <button
              onClick={() => {
                clearHistory();
                setItems([]);
              }}
              className="flex items-center gap-1 rounded-full border border-line bg-surface px-3 py-1 text-[11px] font-medium text-warn"
            >
              <TrashIcon size={13} /> Clear all
            </button>
          </div>
        )}
        {items.length === 0 ? (
          <EmptyState
            icon={<HistoryIcon size={34} />}
            title="Nothing watched yet"
            hint="Open any lecture — your progress is stored on this device, just like the app."
            action={
              <Link href="/batches" className="rounded-full bg-brand px-4 py-1.5 text-xs font-semibold text-white">
                Find a lecture
              </Link>
            }
          />
        ) : (
          <ul className="space-y-2">
            {items.map((h) => (
              <li
                key={String(h.id)}
                className="flex items-center gap-3 rounded-xl border border-line bg-surface p-2"
              >
                <Link href={href(h)} className="flex min-w-0 flex-1 items-center gap-3">
                  <span className="relative flex h-12 w-20 shrink-0 items-center justify-center overflow-hidden rounded-lg bg-brand/10 text-brand">
                    {h.posterUrl ? (
                      // eslint-disable-next-line @next/next/no-img-element
                      <img src={String(h.posterUrl)} alt="" className="h-full w-full object-cover" />
                    ) : (
                      <PlayIcon size={16} />
                    )}
                  </span>
                  <span className="min-w-0 flex-1">
                    <span className="block truncate text-xs font-semibold">{String(h.lessonName)}</span>
                    <span className="block truncate text-[10px] text-muted">
                      {h.batchName ?? `Batch #${h.batchId}`} · {new Date(h.watchedAt).toLocaleString()}
                    </span>
                    {typeof h.position === "number" && h.position > 5 && (
                      <span className="mt-1 block h-1 w-full rounded bg-line">
                        <span
                          className="block h-1 rounded bg-brand"
                          style={{ width: `${Math.min(100, (h.position / 3600) * 100)}%` }}
                        />
                      </span>
                    )}
                  </span>
                </Link>
                <button
                  onClick={() => removeHistory(String(h.id))}
                  aria-label="Remove from history"
                  className="rounded-full p-2 text-muted hover:text-warn"
                >
                  <TrashIcon size={15} />
                </button>
              </li>
            ))}
          </ul>
        )}
      </PageContainer>
    </>
  );
}
