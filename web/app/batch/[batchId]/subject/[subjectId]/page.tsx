"use client";

import Link from "next/link";
import { useParams } from "next/navigation";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { ChevronRight, GridIcon } from "@/components/icons";
import { useApi } from "@/components/useApi";
import { WhyEmpty } from "@/components/WhyEmpty";
import { encodeLecture } from "@/lib/enc";
import type { Chapter, Lecture } from "@/lib/types";

/** Chapter list for a subject. */
export default function SubjectPage() {
  const { batchId, subjectId } = useParams<{ batchId: string; subjectId: string }>();
  const chapters = useApi<Chapter[]>(`/api/cw/chapters/${batchId}?subjectId=${encodeURIComponent(subjectId)}`);
  // Subjects without chapters (e.g. "Intro") keep their classes at subject
  // level — show them straight away instead of an empty chapter list.
  const hasChapters = (chapters.data ?? []).length > 0;
  const classes = useApi<Lecture[]>(
    !chapters.loading && !hasChapters
      ? `/api/cw/lectures/${batchId}?subjectId=${encodeURIComponent(subjectId)}&chapterId=`
      : null,
    [chapters.loading, hasChapters],
  );

  return (
    <>
      <Header title="Chapters" back />
      <PageContainer>
        <p className="mb-3 text-[11px] text-muted">
          Batch #{batchId} · subject {decodeURIComponent(subjectId)}
        </p>
        {chapters.loading ? (
          <ul className="space-y-2">
            {Array.from({ length: 4 }).map((_, i) => (
              <li key={i} className="skeleton h-16 rounded-xl" />
            ))}
          </ul>
        ) : !hasChapters ? (
          classes.loading ? (
            <ul className="space-y-2">
              {Array.from({ length: 4 }).map((_, i) => (
                <li key={i} className="skeleton h-16 rounded-xl" />
              ))}
            </ul>
          ) : (classes.data ?? []).length === 0 ? (
            <>
              <EmptyState
                icon={<GridIcon size={32} />}
                title="No content here yet"
                hint="This subject has no chapters or classes published."
              />
              <WhyEmpty batchId={batchId} subjectId={subjectId} />
            </>
          ) : (
            <ul className="space-y-2">
              {(classes.data ?? []).map((lec) => (
                <li key={lec.id}>
                  <Link
                    href={`/watch/${lec.id}?batchId=${batchId}&l=${encodeLecture(
                      lec as unknown as Record<string, unknown>,
                    )}`}
                    className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm hover:border-brand/40"
                  >
                    <span className="flex h-9 w-9 items-center justify-center rounded-lg bg-brand/10 text-xs font-bold text-brand">
                      {String((lec as any).clsno ?? "•")}
                    </span>
                    <span className="min-w-0 flex-1">
                      <span className="block truncate text-xs font-semibold">{lec.lessonName}</span>
                      <span className="text-[11px] text-muted">
                        {String((lec as any).timeDuration ?? "")} {String((lec as any).date ?? "")}
                      </span>
                    </span>
                    <ChevronRight size={14} className="text-muted" />
                  </Link>
                </li>
              ))}
            </ul>
          )
        ) : (
          <ul className="space-y-2">
            {(chapters.data ?? []).map((c) => (
              <li key={c.id}>
                <Link
                  href={`/chapter/${c.id}?batchId=${batchId}&subjectId=${encodeURIComponent(subjectId)}`}
                  className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm hover:border-brand/40"
                >
                  <span className="flex h-9 w-9 items-center justify-center rounded-lg bg-brand/10 text-xs font-bold text-brand">
                    {String(c.id).split("-c").pop()}
                  </span>
                  <span className="min-w-0 flex-1">
                    <span className="block truncate text-sm font-semibold">{String(c.name)}</span>
                    <span className="block text-[11px] text-muted">
                      {c.classes ? `${c.classes} classes` : "classes"} · {c.notes ? `${c.notes} notes` : "notes"}
                    </span>
                  </span>
                  <ChevronRight size={18} className="text-muted" />
                </Link>
              </li>
            ))}
          </ul>
        )}
      </PageContainer>
    </>
  );
}
