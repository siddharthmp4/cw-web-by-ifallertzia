"use client";

import { useCallback, useEffect, useRef, useState } from "react";
import { BatchCard, BatchCardSkeleton } from "@/components/BatchCard";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { BookIcon, FilterIcon } from "@/components/icons";
import { Failure } from "@/components/Failure";
import type { Batch } from "@/lib/types";

type Filter = "all" | "free" | "paid";

/** Batches feed with infinite scroll. */
export default function BatchesPage() {
  const [items, setItems] = useState<Batch[]>([]);
  const [page, setPage] = useState(1);
  const [hasMore, setHasMore] = useState(true);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState<Filter>("all");
  const [error, setError] = useState<{ status: number; message: string } | undefined>();
  const sentinel = useRef<HTMLDivElement | null>(null);
  const loadingRef = useRef(false);

  const load = useCallback(async (p: number) => {
    if (loadingRef.current) return;
    loadingRef.current = true;
    setLoading(true);
    try {
      const res = await fetch(`/api/cw/batches?page=${p}&limit=12`);
      const json = await res.json();
      const next: Batch[] = json?.data?.items ?? [];
      setItems((prev) => (p === 1 ? next : [...prev, ...next.filter((n) => !prev.some((x) => x.id === n.id))]));
      setHasMore(Boolean(json?.data?.hasMore));
      if (json?.ok === false)
        setError({ status: json.status ?? 0, message: json.message ?? "upstream error" });
      else setError(undefined);
    } catch (e: any) {
      setError({ status: 0, message: e?.message ?? "network error" });
    } finally {
      setLoading(false);
      loadingRef.current = false;
    }
  }, []);

  useEffect(() => {
    load(1);
  }, [load]);

  // infinite scroll — the APK triggers the next page when the last row renders
  useEffect(() => {
    const el = sentinel.current;
    if (!el || !hasMore) return;
    const io = new IntersectionObserver(
      (entries) => {
        if (entries[0].isIntersecting && !loadingRef.current) {
          setPage((p) => {
            const next = p + 1;
            load(next);
            return next;
          });
        }
      },
      { rootMargin: "300px" },
    );
    io.observe(el);
    return () => io.disconnect();
  }, [hasMore, load]);

  const shown = items.filter((b) =>
    filter === "all" ? true : filter === "free" ? String(b.isPaid ?? "0") === "0" : String(b.isPaid ?? "0") !== "0",
  );

  return (
    <>
      <Header title="All Batches" back />
      <PageContainer>
        <div className="mb-3 flex items-center gap-2">
          <FilterIcon size={16} className="text-muted" />
          {(["all", "free", "paid"] as Filter[]).map((f) => (
            <button
              key={f}
              onClick={() => setFilter(f)}
              className={`rounded-full px-3 py-1 text-xs font-semibold capitalize ${
                filter === f ? "bg-brand text-white" : "border border-line bg-surface text-muted"
              }`}
            >
              {f}
            </button>
          ))}
          <span className="ml-auto text-[11px] text-muted">{shown.length} loaded</span>
        </div>

        <div className="grid grid-cols-1 gap-3 sm:grid-cols-2 lg:grid-cols-3">
          {shown.map((b, i) => (
            <BatchCard key={b.id} batch={b} priority={i < 3} />
          ))}
          {loading && Array.from({ length: 6 }).map((_, i) => <BatchCardSkeleton key={`s${i}`} />)}
        </div>

        {!loading && shown.length === 0 && (
          <EmptyState icon={<BookIcon size={34} />} title="No batches here" hint="Try another filter." />
        )}
        {error && (
          <div className="mt-3">
            <Failure
              result={{ ok: false, status: error.status, data: null, message: error.message, upstream: "live" }}
              title="Could not load batches"
              onRetry={() => {
                setPage(1);
                load(1);
              }}
            />
          </div>
        )}
        <div ref={sentinel} className="h-10" />
        {!hasMore && shown.length > 0 && (
          <p className="pb-4 text-center text-[11px] text-muted">You’ve reached the end · {items.length} batches</p>
        )}
      </PageContainer>
    </>
  );
}
