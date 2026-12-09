"use client";

import Link from "next/link";
import { useParams, useSearchParams } from "next/navigation";
import { Suspense, useState } from "react";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import {
  ChevronLeft,
  ClockIcon,
  DownloadIcon,
  PdfIcon,
  PlayIcon,
  ShareIcon,
} from "@/components/icons";
import { useApi } from "@/components/useApi";
import { addDownload, addHistory, getHistory, subscribe } from "@/lib/store";
import { encodeLecture } from "@/lib/enc";
import { mediaUrl } from "@/lib/media";
import { Failure } from "@/components/Failure";
import { WhyEmpty } from "@/components/WhyEmpty";
import type { Lecture, NoteDoc } from "@/lib/types";
import { useEffect } from "react";

/** Classes (lectures) and PDF notes for one topic. */
function TopicInner() {
  const { chapterId, topicId } = useParams<{ chapterId: string; topicId: string }>();
  const params = useSearchParams();
  const batchId = params.get("batchId") ?? "";
  const kind = params.get("kind") ?? "class";
  const isNotes = kind === "notes" || kind === "dpp";

  const subjectId = params.get("subjectId") ?? "";
  const lectures = useApi<Lecture[]>(
    isNotes
      ? null
      : `/api/cw/lectures/${batchId}?topicId=${topicId}&subjectId=${encodeURIComponent(
          subjectId,
        )}&chapterId=${chapterId}`,
  );
  const notes = useApi<NoteDoc[]>(
    isNotes
      ? `/api/cw/notes/${batchId}?topicId=${topicId}&chapterId=${chapterId}&subjectId=${encodeURIComponent(
          subjectId,
        )}&kind=${kind}`
      : null,
  );
  const [watchedIds, setWatchedIds] = useState<string[]>([]);

  useEffect(() => {
    const sync = () => setWatchedIds(getHistory().map((h) => String(h.id)));
    sync();
    return subscribe(sync);
  }, []);

  const downloadNote = (doc: NoteDoc) => {
    const url = mediaUrl(doc.docUrl);
    addDownload({ id: String(doc.id), title: doc.docTitle, url, kind: "pdf", size: doc.size ? String(doc.size) : undefined });
    const a = document.createElement("a");
    a.href = url;
    a.download = `${doc.docTitle}.pdf`;
    a.click();
  };

  return (
    <>
      <Header title={isNotes ? "Notes" : "Classes"} back />
      <PageContainer>
        <div className="mb-3 flex items-center gap-2 text-[11px] text-muted">
          <ChevronLeft size={13} />
          <span className="truncate">Topic {decodeURIComponent(topicId)}</span>
          <Link href="/downloads" className="ml-auto flex items-center gap-1 text-brand">
            <DownloadIcon size={13} /> Downloads
          </Link>
        </div>

        {!isNotes && (
          <>
            {lectures.loading ? (
              <ul className="space-y-2">
                {Array.from({ length: 5 }).map((_, i) => (
                  <li key={i} className="skeleton h-24 rounded-xl" />
                ))}
              </ul>
            ) : lectures.error ? (
              <Failure
                result={{
                  ok: false,
                  status: lectures.status ?? 0,
                  data: null,
                  message: lectures.error,
                  upstream: lectures.upstream ?? "live",
                }}
                title="Classes could not be loaded"
                onRetry={lectures.reload}
              />
            ) : (lectures.data ?? []).length === 0 ? (
              <>
                <EmptyState icon={<PlayIcon size={28} />} title="No classes in this chapter" />
                <WhyEmpty batchId={batchId} subjectId={subjectId} chapterId={chapterId} topicId={topicId} />
              </>
            ) : (
              <ul className="space-y-2">
                {(lectures.data ?? []).map((lec, idx) => {
                  const watched = watchedIds.includes(String(lec.id));
                  const href = `/watch/${lec.id}?batchId=${batchId}&l=${encodeLecture(
                    lec as unknown as Record<string, unknown>,
                  )}`;
                  return (
                    <li
                      key={lec.id}
                      className="overflow-hidden rounded-xl border border-line bg-surface shadow-sm"
                    >
                      <Link
                        href={href}
                        onClick={() =>
                          addHistory({
                            ...(lec as any),
                            batchId,
                            topicId: String(topicId),
                            batchName: `Batch #${batchId}`,
                          })
                        }
                        className="flex gap-3 p-2"
                      >
                        <span className="relative flex h-16 w-28 shrink-0 items-center justify-center overflow-hidden rounded-lg bg-brand/10">
                          {lec.posterUrl ? (
                            // eslint-disable-next-line @next/next/no-img-element
                            <img src={String(lec.posterUrl)} alt="" className="h-full w-full object-cover" />
                          ) : null}
                          <span className="absolute inset-0 m-auto flex h-8 w-8 items-center justify-center rounded-full bg-black/55 text-white">
                            <PlayIcon size={12} />
                          </span>
                          {lec.timeDuration && (
                            <span className="absolute bottom-1 right-1 rounded bg-black/70 px-1 text-[9px] font-medium text-white">
                              {String(lec.timeDuration)}
                            </span>
                          )}
                          {watched && (
                            <span className="absolute left-1 top-1 rounded bg-brand px-1 text-[9px] font-bold text-white">
                              WATCHED
                            </span>
                          )}
                        </span>
                        <span className="min-w-0 flex-1">
                          <span className="flex items-center gap-1 text-[10px] font-semibold uppercase tracking-wide text-brand">
                            Lecture {idx + 1}
                            {String(lec.clsStatus ?? "1") === "0" && (
                              <span className="rounded bg-amber-400 px-1 text-[9px] text-black">SOON</span>
                            )}
                          </span>
                          <span className="mt-0.5 block line-clamp-2 text-xs font-semibold">
                            {String(lec.lessonName)}
                          </span>
                          <span className="mt-1 flex items-center gap-2 text-[10px] text-muted">
                            <ClockIcon size={11} />
                            {String(lec.startDateTime ?? "").replace(/-/g, " ")}
                          </span>
                        </span>
                      </Link>
                    </li>
                  );
                })}
              </ul>
            )}
          </>
        )}

        {isNotes && (
          <>
            {notes.error && !notes.loading ? (
              <Failure
                result={{
                  ok: false,
                  status: notes.status ?? 0,
                  data: null,
                  message: notes.error,
                  upstream: notes.upstream ?? "live",
                }}
                title="Notes could not be loaded"
                onRetry={notes.reload}
              />
            ) : notes.loading ? (
              <ul className="space-y-2">
                {Array.from({ length: 3 }).map((_, i) => (
                  <li key={i} className="skeleton h-16 rounded-xl" />
                ))}
              </ul>
            ) : (notes.data ?? []).length === 0 ? (
              <>
                <EmptyState icon={<PdfIcon size={30} />} title="No notes uploaded" />
                <WhyEmpty batchId={batchId} subjectId={subjectId} chapterId={chapterId} topicId={topicId} />
              </>
            ) : (
              <ul className="space-y-2">
                {(notes.data ?? []).map((doc) => (
                  <li
                    key={doc.id}
                    className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm"
                  >
                    <span className="flex h-10 w-10 items-center justify-center rounded-lg bg-rose-50 text-rose-500 dark:bg-rose-500/10">
                      <PdfIcon size={18} />
                    </span>
                    <span className="min-w-0 flex-1">
                      <span className="block truncate text-sm font-semibold">{doc.docTitle}</span>
                      <span className="block text-[11px] text-muted">
                        {doc.publishedAt ?? ""} {doc.size ? `· ${doc.size}` : ""}
                      </span>
                    </span>
                    <a
                      href={mediaUrl(doc.docUrl)}
                      target="_blank"
                      rel="noreferrer"
                      className="rounded-full border border-line px-2.5 py-1 text-[11px] font-semibold text-brand"
                    >
                      View
                    </a>
                    <button
                      onClick={() => downloadNote(doc)}
                      aria-label={`Download ${doc.docTitle}`}
                      className="rounded-full bg-brand p-2 text-white"
                    >
                      <DownloadIcon size={14} />
                    </button>
                  </li>
                ))}
              </ul>
            )}
          </>
        )}
      </PageContainer>
    </>
  );
}

export default function TopicPage() {
  return (
    <Suspense fallback={<div className="p-6 text-sm text-muted">Loading…</div>}>
      <TopicInner />
    </Suspense>
  );
}
