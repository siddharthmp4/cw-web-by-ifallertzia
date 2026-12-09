"use client";

import { useRef, useState } from "react";
import { useParams } from "next/navigation";
import { Header, PageContainer } from "@/components/Shell";
import { DownloadIcon, InfoIcon, PlayIcon, PdfIcon } from "@/components/icons";
import { addDownload } from "@/lib/store";

/**
 * ExtractBatchesActivity — walk the whole batch tree and collect every playable
 * lecture link + PDF. The server streams NDJSON progress; we render it like the
 * APK's `log_textview` console.
 */
export default function ExtractPage() {
  const { batchId } = useParams<{ batchId: string }>();
  const [logs, setLogs] = useState<string[]>([]);
  const [classes, setClasses] = useState<any[]>([]);
  const [notes, setNotes] = useState<any[]>([]);
  const [running, setRunning] = useState(false);
  const abort = useRef<AbortController | null>(null);

  const start = async () => {
    setRunning(true);
    setLogs([]);
    setClasses([]);
    setNotes([]);
    const ac = new AbortController();
    abort.current = ac;
    try {
      const res = await fetch(`/api/cw/extract/${batchId}`, { method: "POST", signal: ac.signal });
      if (!res.body) throw new Error("no stream");
      const reader = res.body.getReader();
      const dec = new TextDecoder();
      let buf = "";
      while (true) {
        const { value, done } = await reader.read();
        if (done) break;
        buf += dec.decode(value, { stream: true });
        const lines = buf.split("\n");
        buf = lines.pop() ?? "";
        for (const line of lines) {
          if (!line.trim()) continue;
          const evt = JSON.parse(line);
          if (evt.type === "log") setLogs((l) => [...l, evt.message]);
          else if (evt.type === "class") setClasses((c) => [...c, evt.data]);
          else if (evt.type === "note") setNotes((n) => [...n, evt.data]);
          else if (evt.type === "error") setLogs((l) => [...l, `⚠ ${evt.message}`]);
        }
      }
    } catch (e: any) {
      if (e?.name !== "AbortError") setLogs((l) => [...l, `⚠ ${e.message}`]);
    } finally {
      setRunning(false);
    }
  };

  const stop = () => {
    abort.current?.abort();
    setRunning(false);
    setLogs((l) => [...l, "Stopped by user."]);
  };

  const exportAll = () => {
    const lines = [
      ...classes.map((c) => `[CLASS] (${c.subject} › ${c.chapter} › ${c.topic}) ${c.lesson}: ${c.url}`),
      ...notes.map((n) => `[NOTES] (${n.subject} › ${n.chapter}) ${n.docTitle}: ${n.docUrl}`),
    ];
    const blob = new Blob([lines.join("\n")], { type: "text/plain" });
    const a = document.createElement("a");
    a.href = URL.createObjectURL(blob);
    a.download = `batch-${batchId}-linkdump.txt`;
    a.click();
  };

  return (
    <>
      <Header title="Extract batch" back />
      <PageContainer>
        <div className="mb-3 rounded-xl border border-line bg-surface p-3">
          <p className="text-xs font-semibold">Bulk export</p>
          <p className="mt-1 flex items-start gap-1 text-[11px] leading-relaxed text-muted">
            <InfoIcon size={12} className="mt-0.5 shrink-0" />
            Walks every subject → chapter → topic of batch #{batchId} and collects class links and
            PDFs. This is the same crawl the app’s “Extract Batch” screen performs.
          </p>
          <div className="mt-3 flex gap-2">
            {!running ? (
              <button
                onClick={start}
                className="flex-1 rounded-lg bg-brand py-2 text-xs font-semibold text-white"
              >
                Start extracting
              </button>
            ) : (
              <button
                onClick={stop}
                className="flex-1 rounded-lg bg-warn py-2 text-xs font-semibold text-white"
              >
                Stop
              </button>
            )}
            <button
              onClick={exportAll}
              disabled={classes.length + notes.length === 0}
              className="rounded-lg border border-line px-3 text-xs font-semibold disabled:opacity-40"
            >
              Export .txt
            </button>
          </div>
        </div>

        {(running || logs.length > 0) && (
          <div className="mb-3 max-h-44 overflow-y-auto rounded-xl border border-line bg-black/90 p-3 font-mono text-[10px] leading-relaxed text-green-300 no-scrollbar">
            {logs.map((l, i) => (
              <p key={i}>› {l}</p>
            ))}
            {running && <p className="animate-pulse">▌</p>}
          </div>
        )}

        {classes.length > 0 && (
          <section className="mb-3">
            <h2 className="mb-1 flex items-center gap-1 text-xs font-bold">
              <PlayIcon size={12} /> {classes.length} classes
            </h2>
            <ul className="max-h-64 space-y-1 overflow-y-auto no-scrollbar">
              {classes.map((c, i) => (
                <li key={i} className="flex items-center gap-2 rounded-lg border border-line bg-surface p-2">
                  <span className="min-w-0 flex-1">
                    <span className="block truncate text-[11px] font-semibold">{c.lesson}</span>
                    <span className="block truncate text-[10px] text-muted">
                      {c.topic} · {c.kind}
                    </span>
                  </span>
                  <button
                    onClick={() =>
                      addDownload({ id: c.downloadUrl || c.url, title: c.lesson, url: c.downloadUrl || c.url, kind: "video" })
                    }
                    className="rounded-full bg-brand/10 p-1.5 text-brand"
                    aria-label="Save link"
                  >
                    <DownloadIcon size={12} />
                  </button>
                </li>
              ))}
            </ul>
          </section>
        )}

        {notes.length > 0 && (
          <section>
            <h2 className="mb-1 flex items-center gap-1 text-xs font-bold">
              <PdfIcon size={12} /> {notes.length} notes
            </h2>
            <ul className="max-h-64 space-y-1 overflow-y-auto no-scrollbar">
              {notes.map((n, i) => (
                <li key={i} className="flex items-center gap-2 rounded-lg border border-line bg-surface p-2">
                  <span className="min-w-0 flex-1 truncate text-[11px] font-semibold">{n.docTitle}</span>
                  <button
                    onClick={() => addDownload({ id: String(n.id), title: n.docTitle, url: n.docUrl, kind: "pdf" })}
                    className="rounded-full bg-brand/10 p-1.5 text-brand"
                    aria-label="Save note"
                  >
                    <DownloadIcon size={12} />
                  </button>
                </li>
              ))}
            </ul>
          </section>
        )}
      </PageContainer>
    </>
  );
}
