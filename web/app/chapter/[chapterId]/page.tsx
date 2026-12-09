"use client";

import Link from "next/link";
import { useParams, useSearchParams } from "next/navigation";
import { Suspense, useEffect, useState } from "react";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { Failure } from "@/components/Failure";
import { WhyEmpty } from "@/components/WhyEmpty";
import { BookIcon, ChevronRight, PlayIcon } from "@/components/icons";
import { useApi } from "@/components/useApi";
import type { Topic } from "@/lib/types";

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
  const topics = useApi<Topic[]>(
    `/api/cw/topics/${encodeURIComponent(chapterId)}?kind=${kind}&subjectId=${encodeURIComponent(
      subjectId,
    )}&chapterId=${encodeURIComponent(chapterId)}`,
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

        {topics.loading ? (
          <ul className="space-y-2">
            {Array.from({ length: 5 }).map((_, i) => (
              <li key={i} className="skeleton h-14 rounded-xl" />
            ))}
          </ul>
        ) : topics.error ? (
          <Failure
            result={{
              ok: false,
              status: topics.status ?? 0,
              data: null,
              message: topics.error,
              upstream: topics.upstream ?? "live",
            }}
            title={`${kind === "class" ? "Classes" : kind === "notes" ? "Notes" : "DPP"} could not be loaded`}
            onRetry={topics.reload}
          />
        ) : (topics.data ?? []).length === 0 ? (
          <>
          <EmptyState
            icon={<BookIcon size={32} />}
            title={`No ${kind === "class" ? "classes" : kind} in this chapter`}
            hint="This chapter may not have any content yet."
          />
          <WhyEmpty batchId={batchId} subjectId={subjectId} chapterId={chapterId} />
          </>
        ) : (
          <ul className="space-y-2">
            {(topics.data ?? []).map((t) => (
              <li key={t.id}>
                <Link
                  href={
                    kind === "class"
                      ? `/chapter/${chapterId}/topic/${t.id}?batchId=${batchId}&subjectId=${encodeURIComponent(subjectId)}`
                      : `/chapter/${chapterId}/topic/${t.id}?batchId=${batchId}&kind=${kind}&subjectId=${encodeURIComponent(subjectId)}`
                  }
                  className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm hover:border-brand/40"
                >
                  <span className="flex h-9 w-9 items-center justify-center rounded-full bg-brand/10 text-brand">
                    <PlayIcon size={13} />
                  </span>
                  <span className="min-w-0 flex-1">
                    <span className="block truncate text-sm font-semibold">{t.topicName}</span>
                    <span className="block text-[11px] text-muted">
                      {kind === "class" ? "Video lectures" : kind === "notes" ? "PDF notes" : "Daily practice problems"}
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

export default function ChapterPage() {
  return (
    <Suspense fallback={<div className="p-6 text-sm text-muted">Loading…</div>}>
      <ChapterInner />
    </Suspense>
  );
}
