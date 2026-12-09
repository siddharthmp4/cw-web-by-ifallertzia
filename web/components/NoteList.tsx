"use client";

import { DownloadIcon, PdfIcon } from "@/components/icons";
import { addDownload } from "@/lib/store";
import { mediaUrl } from "@/lib/media";
import type { NoteDoc } from "@/lib/types";

/**
 * Documents (notes / DPP) as a list with a view and a download action. Every row
 * is a real file from the service: View opens it, Download saves it and records
 * it on the Downloads page.
 */
export function NoteList({ docs, batchId }: { docs: NoteDoc[]; batchId?: string }) {
  const download = (doc: NoteDoc) => {
    const url = mediaUrl(String(doc.docUrl ?? ""));
    const title = String(doc.docTitle ?? "Document");
    addDownload({
      id: String(doc.id),
      title,
      url,
      kind: "pdf",
      size: doc.size ? String(doc.size) : undefined,
    });
    const a = document.createElement("a");
    a.href = url;
    a.download = `${title.replace(/[^\w.-]+/g, "_")}.pdf`;
    a.click();
  };

  return (
    <ul className="space-y-2">
      {docs.map((doc) => {
        const url = mediaUrl(String(doc.docUrl ?? ""));
        return (
          <li
            key={String(doc.id)}
            className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm"
          >
            <span className="flex h-10 w-10 shrink-0 items-center justify-center rounded-lg bg-rose-50 text-rose-500 dark:bg-rose-500/10">
              <PdfIcon size={18} />
            </span>
            <span className="min-w-0 flex-1">
              <span className="block truncate text-sm font-semibold">{String(doc.docTitle ?? "Document")}</span>
              <span className="block text-[11px] text-muted">
                {[doc.publishedAt, doc.size, batchId ? `Batch #${batchId}` : ""]
                  .filter(Boolean)
                  .join(" · ")}
              </span>
            </span>
            <a
              href={url}
              target="_blank"
              rel="noreferrer"
              className="shrink-0 rounded-full border border-line px-2.5 py-1 text-[11px] font-semibold text-brand"
            >
              View
            </a>
            <button
              onClick={() => download(doc)}
              aria-label={`Download ${String(doc.docTitle ?? "document")}`}
              className="shrink-0 rounded-full bg-brand p-2 text-white"
            >
              <DownloadIcon size={14} />
            </button>
          </li>
        );
      })}
    </ul>
  );
}
