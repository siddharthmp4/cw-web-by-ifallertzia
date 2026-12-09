"use client";

import { useEffect, useState } from "react";
import Link from "next/link";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { DownloadIcon, PdfIcon, PlayIcon, TrashIcon } from "@/components/icons";
import { getDownloads, removeDownload, subscribe, type DownloadEntry } from "@/lib/store";

/** Web stand-in for the APK's DownloadManager list (`/AS-MULTIVERSE` folder view). */
export default function DownloadsPage() {
  const [items, setItems] = useState<DownloadEntry[]>([]);
  useEffect(() => {
    const sync = () => setItems(getDownloads());
    sync();
    return subscribe(sync);
  }, []);

  return (
    <>
      <Header title="Downloads" back />
      <PageContainer>
        <p className="mb-3 rounded-xl border border-line bg-surface p-3 text-[11px] leading-relaxed text-muted">
          The Android app saves files to its <code>AS-MULTIVERSE</code> folder via DownloadManager.
          Browsers can’t write to a fixed folder, so files here are re-downloadable links kept in
          this device’s storage.
        </p>

        {items.length === 0 ? (
          <EmptyState
            icon={<DownloadIcon size={32} />}
            title="No downloads yet"
            hint="Downloads you start from a lecture or notes list show up here."
            action={
              <Link href="/batches" className="rounded-full bg-brand px-4 py-1.5 text-xs font-semibold text-white">
                Browse batches
              </Link>
            }
          />
        ) : (
          <ul className="space-y-2">
            {items.map((d) => (
              <li key={d.id} className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3">
                <span
                  className={`flex h-10 w-10 items-center justify-center rounded-lg ${
                    d.kind === "pdf"
                      ? "bg-rose-50 text-rose-500 dark:bg-rose-500/10"
                      : "bg-brand/10 text-brand"
                  }`}
                >
                  {d.kind === "pdf" ? <PdfIcon size={18} /> : <PlayIcon size={14} />}
                </span>
                <span className="min-w-0 flex-1">
                  <span className="block truncate text-xs font-semibold">{d.title}</span>
                  <span className="block text-[10px] text-muted">
                    {d.kind.toUpperCase()} {d.size ? `· ${d.size}` : ""} · {new Date(d.at).toLocaleString()}
                  </span>
                </span>
                <a
                  href={d.url}
                  download
                  className="rounded-full bg-brand px-3 py-1 text-[11px] font-semibold text-white"
                >
                  Save
                </a>
                <button
                  onClick={() => removeDownload(d.id)}
                  aria-label="Remove"
                  className="rounded-full p-1.5 text-muted hover:text-warn"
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
