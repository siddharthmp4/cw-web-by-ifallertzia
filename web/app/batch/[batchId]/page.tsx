"use client";

import Link from "next/link";
import { useParams } from "next/navigation";
import { useEffect, useState } from "react";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { BookIcon, ChevronRight, DownloadIcon, HeartIcon, ShareIcon } from "@/components/icons";
import { Failure } from "@/components/Failure";
import { useApi } from "@/components/useApi";
import { useSession } from "@/components/useSession";
import { getFavourites, subscribe, toggleFavourite } from "@/lib/store";
import type { Batch, Subject } from "@/lib/types";

/** Batch landing page with its subject list. */
export default function BatchPage() {
  const { batchId } = useParams<{ batchId: string }>();
  const id = String(batchId);
  const [paid, setPaid] = useState(false);
  const session = useSession();
  const ready = session.state === "active";
  const subjects = useApi<Subject[]>(ready ? `/api/cw/subjects/${id}${paid ? "?paid=1" : ""}` : null, [paid]);
  const feed = useApi<{ items: Batch[] }>(ready ? `/api/cw/batches?page=1&limit=50` : null);
  const batch = feed.data?.items.find((b) => String(b.id) === id);

  useEffect(() => {
    if (batch && String(batch.isPaid ?? "0") !== "0") setPaid(true);
    else if (feed.data && String(feed.data.items.find((b) => String(b.id) === id)?.isPaid ?? "0") === "0") {
      /* free batch → keep the short route */
    }
  }, [batch, feed.data, id]);
  const [fav, setFav] = useState(false);

  useEffect(() => {
    const sync = () => setFav(getFavourites().some((b) => String(b.id) === id));
    sync();
    return subscribe(sync);
  }, [id]);

  const share = async () => {
    const url = window.location.href;
    if (navigator.share) await navigator.share({ title: batch?.batchName ?? "Batch", url });
    else await navigator.clipboard.writeText(url);
  };

  return (
    <>
      <Header title={batch?.batchName ?? `Batch #${id}`} back />
      <PageContainer>
        <div className="mb-4 overflow-hidden rounded-2xl border border-line bg-surface shadow-sm">
          <div className="relative aspect-[16/7] w-full">
            {/* eslint-disable-next-line @next/next/no-img-element */}
            <img src={batch?.imageUrl ?? "/placeholder.svg"} alt="" className="h-full w-full object-cover" />
            <div className="absolute inset-0 bg-gradient-to-t from-black/75 to-black/5" />
            <div className="absolute bottom-3 left-3 right-3">
              <h1 className="text-base font-bold text-white">{batch?.batchName ?? `Batch #${id}`}</h1>
              <p className="text-[11px] text-white/80">
                {batch?.instructorName ?? "Faculty"} · #{id}
              </p>
            </div>
          </div>
          <div className="flex items-center gap-2 p-3">
            <button
              onClick={() => batch && setFav(toggleFavourite(batch))}
              className={`flex items-center gap-1.5 rounded-full border px-3 py-1.5 text-[11px] font-semibold ${
                fav ? "border-rose-300 bg-rose-50 text-rose-500 dark:bg-rose-500/10" : "border-line text-muted"
              }`}
            >
              <HeartIcon size={13} filled={fav} /> {fav ? "Saved" : "Save"}
            </button>
            <button
              onClick={share}
              className="flex items-center gap-1.5 rounded-full border border-line px-3 py-1.5 text-[11px] font-semibold text-muted"
            >
              <ShareIcon size={13} /> Share
            </button>
            <Link
              href="/downloads"
              className="flex items-center gap-1.5 rounded-full border border-line px-3 py-1.5 text-[11px] font-semibold text-muted"
            >
              <DownloadIcon size={13} /> Downloads
            </Link>
            <Link
              href={`/batch/${id}/extract`}
              className="rounded-full border border-line px-3 py-1.5 text-[11px] font-semibold text-muted"
            >
              Extract
            </Link>
            <span className="ml-auto rounded-full bg-brand/10 px-2 py-1 text-[10px] font-bold text-brand">
              {String(batch?.isPaid ?? "0") === "0" ? "FREE" : "PAID"}
            </span>
          </div>
        </div>

        <h2 className="mb-2 text-sm font-bold">Subjects</h2>
        {subjects.error && !subjects.loading && (
          <div className="mb-2">
            <Failure
              result={{ ok: false, status: subjects.status ?? 0, data: null, message: subjects.error, upstream: subjects.upstream ?? "live" }}
              title="Subjects failed to load"
              onRetry={subjects.reload}
            />
          </div>
        )}
        {subjects.loading ? (
          <ul className="space-y-2">
            {Array.from({ length: 5 }).map((_, i) => (
              <li key={i} className="skeleton h-14 rounded-xl" />
            ))}
          </ul>
        ) : (subjects.data ?? []).length === 0 ? (
          <EmptyState icon={<BookIcon size={32} />} title="No subjects found" hint="This batch has no published subjects yet." />
        ) : (
          <ul className="space-y-2">
            {(subjects.data ?? []).map((s) => (
              <li key={s.id}>
                <Link
                  href={`/batch/${id}/subject/${s.id}`}
                  className="flex items-center gap-3 rounded-xl border border-line bg-surface p-3 shadow-sm hover:border-brand/40"
                >
                  <span className="flex h-10 w-10 items-center justify-center rounded-full bg-brand/10 text-sm font-bold text-brand">
                    {String(s.name).slice(0, 1)}
                  </span>
                  <span className="min-w-0 flex-1">
                    <span className="block truncate text-sm font-semibold">{String(s.name)}</span>
                    <span className="block truncate text-[11px] text-muted">
                      {s.teacher ? `${s.teacher} · ` : ""}
                      {s.totalChapters ? `${s.totalChapters} chapters` : "chapter list"}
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
