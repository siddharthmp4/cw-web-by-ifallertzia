"use client";

import Link from "next/link";
import { useParams, useSearchParams } from "next/navigation";
import { Suspense, useEffect, useState } from "react";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { Failure } from "@/components/Failure";
import { WhyEmpty } from "@/components/WhyEmpty";
import { BookIcon, ChevronRight, PlayIcon } from "@/components/icons";
import { useApi } from "@/components/useApi";
import type { Lecture, NoteDoc } from "@/lib/types";
import { encodeLecture } from "@/lib/enc";
import { mediaUrl } from "@/lib/media";

type Kind = "class" | "notes" | "dpp";
const TABS: Array<{ id: Kind; label: string }> = [
  { id: "class", label: "Classes" },
  { id: "notes", label: "Notes" },
  { id: "dpp", label: "DPP" },
];

/** Chapter screen with Classes / Notes / DPP tabs. */
function ChapterInner() {
  const { chapterId } = useParams<{ chapterId: string }>();
  const params = useSearchParams();
  const batchId = params.get("batchId") ?? "";
  const subjectId = params.get("subjectId") ?? "";
  const [kind, setKind] = useState<Kind>("class");

  // Classes come from the class list, not from topics: /batch-topic answers 401
  // while /class-list answers 200 for the same chapter. This is the screen the
  // app shows — a chapter's videos — so it reads the class list directly.
  const lectures = useApi<Lecture[]>(
    kind === "class"
      ? `/api/cw/lectures/${batchId}?topicId=&subjectId=${encodeURIComponent(
          subjectId,
        )}&chapterId=${encodeURIComponent(chapterId)}`
      : null,
    [kind, subjectId, chapterId],
  );

  // Notes and DPP also hang off the chapter, so read them here too: the topic
  // list 401s for this account, and going through it would hide the documents
  // the service is happy to return for the chapter itself.
  const docs = useApi<NoteDoc[]>(
    kind === "class"
      ? null
      : `/api/cw/notes/${batchId}?topicId=&chapterId=${encodeURIComponent(
          chapterId,
        )}&subjectId=${encodeURIComponent(subjectId)}&kind=${kind}`,
    [kind, subjectId, chapterId],
  );


  // reset scroll on tab change like a ViewPager page
  useEffect(() => {
    window.scrollTo({ top: 0, behavior: "smooth" });
  }, [kind]);

  return (
    <>
      <Header title="Chapter" back />
      <PageContainer>
        <div className="mb-3 flex gap-1 rounded-full border border-line bg-surface p-1">
          {TABS.map((t) => (
            <button
              key={t.id}
              onClick={() => setKind(t.id)}
              className={`flex-1 rounded-full px-3 py-1.5 text-xs font-semibold ${
                kind === t.id ? "bg-brand text-white" : "text-muted"
              }`}
            >
              {t.label}
            </button>
          ))}
        </div>

        {kind === "class" && (
          <>
            {lectures.loading ? (
              <ul className="space-y-2">
                {Array.from({ length: 5 }).map((_, i) => (
                  <li key={i} className="skeleton h-20 rounded-xl" />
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
                <EmptyState
                  icon={<BookIcon size={32} />}
                  title="No classes in this chapter"
                  hint="This chapter has no videos published yet."
                />
                <WhyEmpty batchId={batchId} subjectId={subjectId} chapterId={chapterId} />
              </>
            ) : (
              <ul className="space-y-2">
                {(lectures.data ?? []).map((lec, idx) => (
                  <li key={lec.id}>
                    <Link
                      href={`/watch/${lec.id}?batchId=${batchId}&l=${encodeLecture(
                        lec as unknown as Record<string, unknown>,
                      )}`}
                      className="flex gap-3 rounded-xl border border-line bg-surface p-2 shadow-sm hover:border-brand/40"
                    >
                      <span className="flex h-14 w-24 shrink-0 items-center justify-center overflow-hidden rounded-lg bg-brand/10">
                        {lec.posterUrl ? (
                          // eslint-disable-next-line @next/next/no-img-element
                          <img src={String(lec.posterUrl)} alt="" className="h-full w-full object-cover" />
                        ) : (
                          <PlayIcon size={14} className="text-brand" />
                        )}
                      </span>
                      <span className="min-w-0 flex-1">
                        <span className="block text-[10px] font-semibold uppercase tracking-wide text-brand">
                          Class {String((lec as any).clsno ?? idx + 1)}
                        </span>
                        <span className="mt-0.5 block line-clamp-2 text-xs font-semibold">{lec.lessonName}</span>
                        <span className="block text-[11px] text-muted">
                          {String((lec as any).timeDuration ?? "")} {String((lec as any).date ?? "")}
                        </span>
                      </span>
                      <ChevronRight size={16} className="mt-4 text-muted" />
                    </Link>
                  </li>
                ))}
              </ul>
            )}
          </>
        )}

        {kind !== "class" && docs.loading && (
          <ul className="space-y-2">
            {Array.from({ length: 4 }).map((_, i) => (
              <li key={i} className="skeleton h-16 rounded-xl" />
            ))}
          </ul>
        )}

        {kind !== "class" && !docs.loading && docs.error && (
          <Failure
            result={{
              ok: false,
              status: docs.status ?? 0,
              data: null,
              message: docs.error,
              upstream: docs.upstream ?? "live",
            }}
            title={`${kind === "notes" ? "Notes" : "DPP"} could not be loaded`}
            onRetry={docs.reload}
          />
        )}

        {kind !== "class" && !docs.loading && !docs.error && (docs.data ?? []).length === 0 && (
          <>
            <EmptyState
              icon={<BookIcon size={32} />}
              title={kind === "notes" ? "No notes in this chapter" : "No DPP in this chapter"}
              hint="The service returned no documents for this chapter."
            />
            <WhyEmpty batchId={batchId} subjectId={subjectId} chapterId={chapterId} />
          </>
        )}

        {kind !== "class" && !docs.loading && !docs.error && (docs.data ?? []).length > 0 && (
          <ul className="space-y-2">
            {(docs.data ?? []).map((doc) => (
              <li
                key={String(doc.id)}
                className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm"
              >
                <span className="min-w-0 flex-1">
                  <span className="block truncate text-sm font-semibold">{doc.docTitle}</span>
                  <span className="block text-[11px] text-muted">{doc.size ? `· ${doc.size}` : ""}</span>
                </span>
                <a
                  href={mediaUrl(doc.docUrl)}
                  target="_blank"
                  rel="noreferrer"
                  className="rounded-full border border-line px-2.5 py-1 text-[11px] font-semibold text-brand"
                >
                  View
                </a>
              </li>
            ))}
          </ul>
        )}

      </PageContainer>
    </>
  );
}

export default function ChapterPage() {
  return (
    <Suspense fallback={<div className="p-6 text-sm text-muted">Loading…</div>}>
      <ChapterInner />
    </Suspense>
  );
}
