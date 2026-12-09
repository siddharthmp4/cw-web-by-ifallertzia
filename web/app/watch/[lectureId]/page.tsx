"use client";

import Link from "next/link";
import { useParams, useSearchParams } from "next/navigation";
import { Suspense, useCallback, useEffect, useMemo, useState } from "react";
import { Header, PageContainer } from "@/components/Shell";
import { VideoPlayer } from "@/components/Player";
import { ChevronRight, DownloadIcon, InfoIcon, PlayIcon, PdfIcon } from "@/components/icons";
import { useApi } from "@/components/useApi";
import { decodeLecture } from "@/lib/enc";
import { mediaUrl } from "@/lib/media";
import { Failure } from "@/components/Failure";
import { WhyEmpty } from "@/components/WhyEmpty";
import { addDownload, addHistory, getHistory, savePosition, subscribe } from "@/lib/store";
import type { Lecture, NoteDoc, PlaybackSource } from "@/lib/types";

/** Player page. */
function WatchInner() {
  const { lectureId } = useParams<{ lectureId: string }>();
  const params = useSearchParams();
  const batchId = params.get("batchId") ?? "";
  const raw = params.get("l");
  const lecture = useMemo<Record<string, unknown>>(
    () => (raw ? decodeLecture(raw) : { id: lectureId, lessonName: "Lecture" }),
    [raw, lectureId],
  );

  const notesTopic = String(lecture.topicId ?? "");
  const notes = useApi<NoteDoc[]>(
    notesTopic ? `/api/cw/notes/${batchId}?topicId=${notesTopic}` : null,
  );

  const playUrl = useMemo(() => {
    const qs = new URLSearchParams({ batchId });
    if (raw) qs.set("l", raw);
    return `/api/cw/play/${lectureId}?${qs.toString()}`;
  }, [lectureId, batchId, raw]);

  const playback = useApi<PlaybackSource>(playUrl);

  const saved = useMemo(() => {
    const h = getHistory().find((x) => String(x.id) === String(lectureId));
    return h?.position ?? 0;
  }, [lectureId]);

  useEffect(() => {
    if (!playback.data) return;
    addHistory({
      ...(lecture as unknown as Lecture),
      batchId,
      topicId: notesTopic,
      batchName: `Batch #${batchId}`,
    });
  }, [playback.data, lecture, batchId, notesTopic]);

  const onProgress = useCallback(
    (t: number) => {
      savePosition(String(lectureId), Math.floor(t));
    },
    [lectureId],
  );

  const title = String(lecture.lessonName ?? playback.data?.title ?? "Lecture");

  return (
    <>
      <Header title={title} back />
      <PageContainer>
        {playback.loading && (
          <div className="skeleton aspect-video w-full rounded-xl" />
        )}
        {playback.error && !playback.data && (
          <Failure
            result={{
              ok: false,
              status: playback.status ?? 0,
              data: null,
              message: playback.error,
              upstream: playback.upstream ?? "live",
            }}
            title="This lecture could not be opened"
            onRetry={playback.reload}
          />
        )}
        {playback.error && !playback.loading && (
          <WhyEmpty
            batchId={batchId}
            subjectId={String(lecture.subjectId ?? "")}
            chapterId={String(lecture.chapterId ?? "")}
            topicId={String(lecture.topicId ?? "")}
          />
        )}
        {playback.data && (
          <VideoPlayer source={playback.data} startAt={saved} onProgress={onProgress} />
        )}

        <div className="mt-3 rounded-xl border border-line bg-surface p-3">
          <div className="flex items-start gap-2">
            <div className="min-w-0 flex-1">
              <h1 className="text-sm font-bold leading-snug">{title}</h1>
              <p className="mt-1 flex flex-wrap items-center gap-x-2 gap-y-0.5 text-[11px] text-muted">
                <span>Batch #{batchId}</span>
                {lecture.timeDuration != null && <span>· {String(lecture.timeDuration)}</span>}
                {lecture.startDateTime != null && <span>· {String(lecture.startDateTime)}</span>}
              </p>
            </div>
            {playback.upstream === "demo" ? (
              <span className="shrink-0 rounded-full bg-amber-100 px-2 py-0.5 text-[10px] font-bold text-amber-700 dark:bg-amber-400/20 dark:text-amber-300">
                DEMO STREAM
              </span>
            ) : playback.error ? (
              <span className="shrink-0 rounded-full bg-rose-100 px-2 py-0.5 text-[10px] font-bold text-rose-600 dark:bg-rose-500/15 dark:text-rose-300">
                {playback.error.slice(0, 28)}
              </span>
            ) : null}
          </div>

          {playback.data && playback.data.downloadUrl && (
            <button
              onClick={() => {
                const url = mediaUrl(playback.data!.downloadUrl!);
                addDownload({
                  id: String(lectureId),
                  title,
                  url,
                  kind: "video",
                });
                const a = document.createElement("a");
                a.href = url;
                a.download = `${title.replace(/[^\w.-]+/g, "_")}.mp4`;
                a.click();
              }}
              className="mt-3 flex w-full items-center justify-center gap-1.5 rounded-lg bg-brand px-3 py-2 text-xs font-semibold text-white"
            >
              <DownloadIcon size={14} /> Download this lecture
            </button>
          )}
          <p className="mt-2 flex items-start gap-1 text-[10px] leading-relaxed text-muted">
            <InfoIcon size={12} className="mt-0.5 shrink-0" />
            DRM-protected lectures stream through ClearKey/Widevine. Downloads of DRM content are
            only offered when the upstream provides a plain URL (same rule the app applies).
          </p>
        </div>

        {notesTopic && (notes.data ?? []).length > 0 && (
          <section className="mt-4">
            <h2 className="mb-2 text-sm font-bold">Notes for this topic</h2>
            <ul className="space-y-2">
              {(notes.data ?? []).map((doc) => (
                <li
                  key={doc.id}
                  className="flex items-center gap-3 rounded-xl border border-line bg-surface p-2.5"
                >
                  <span className="flex h-9 w-9 items-center justify-center rounded-lg bg-rose-50 text-rose-500 dark:bg-rose-500/10">
                    <PdfIcon size={16} />
                  </span>
                  <span className="min-w-0 flex-1 truncate text-xs font-semibold">{doc.docTitle}</span>
                  <a
                    href={mediaUrl(doc.docUrl)}
                    target="_blank"
                    rel="noreferrer"
                    className="rounded-full border border-line px-2.5 py-1 text-[11px] font-semibold text-brand"
                  >
                    Open
                  </a>
                </li>
              ))}
            </ul>
          </section>
        )}

        <div className="mt-4 grid grid-cols-2 gap-2">
          <Link
            href={`/chapter/${String(lecture.chapterId ?? lecture.topicId ?? "x")}?batchId=${batchId}`}
            className="rounded-xl border border-line bg-surface p-3 text-xs font-semibold"
          >
            <PlayIcon size={14} className="mb-1 text-brand" />
            Back to topic
          </Link>
          <Link
            href={`/batch/${batchId}`}
            className="rounded-xl border border-line bg-surface p-3 text-xs font-semibold"
          >
            <ChevronRight size={14} className="mb-1 text-brand" />
            All subjects
          </Link>
        </div>
      </PageContainer>
    </>
  );
}

export default function WatchPage() {
  return (
    <Suspense fallback={<div className="p-6 text-sm text-muted">Loading player…</div>}>
      <WatchInner />
    </Suspense>
  );
}
