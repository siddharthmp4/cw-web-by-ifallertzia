"use client";

import { Suspense, useEffect, useState } from "react";
import { useRouter, useSearchParams } from "next/navigation";
import { BatchCard, BatchCardSkeleton } from "@/components/BatchCard";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { CloseIcon, SearchIcon } from "@/components/icons";
import { useDebounced } from "@/components/useApi";
import { clearRecentSearches, getRecentSearches, pushRecentSearch, subscribe } from "@/lib/store";
import type { Batch } from "@/lib/types";

/** Port of SearchActivity + C0270 (>=3 chars) + C0271 (render results). */
function SearchInner() {
  const params = useSearchParams();
  const router = useRouter();
  const [q, setQ] = useState(params.get("q") ?? "");
  const debounced = useDebounced(q, 320);
  const [items, setItems] = useState<Batch[]>([]);
  const [loading, setLoading] = useState(false);
  const [recent, setRecent] = useState<string[]>([]);

  useEffect(() => {
    setRecent(getRecentSearches());
    return subscribe(() => setRecent(getRecentSearches()));
  }, []);

  useEffect(() => {
    const term = debounced.trim();
    if (term.length < 3) {
      setItems([]);
      setLoading(false);
      return;
    }
    const ac = new AbortController();
    setLoading(true);
    fetch(`/api/cw/search?q=${encodeURIComponent(term)}`, { signal: ac.signal })
      .then((r) => r.json())
      .then((json) => {
        if (!ac.signal.aborted) setItems(json?.data ?? []);
      })
      .catch(() => {})
      .finally(() => !ac.signal.aborted && setLoading(false));
    return () => ac.abort();
  }, [debounced]);

  useEffect(() => {
    if (debounced.trim().length >= 3) pushRecentSearch(debounced);
  }, [debounced]);

  return (
    <>
      <Header title="Search" back />
      <PageContainer>
        <div className="mb-3 flex items-center gap-2 rounded-full border border-line bg-surface px-4 py-2.5 shadow-sm">
          <SearchIcon size={18} className="text-muted" />
          <input
            autoFocus
            value={q}
            onChange={(e) => setQ(e.target.value)}
            onKeyDown={(e) => {
              if (e.key === "Enter" && q.trim().length >= 3) {
                pushRecentSearch(q);
                router.replace(`/search?q=${encodeURIComponent(q.trim())}`);
              }
            }}
            placeholder="Search batches, teachers, batch id…"
            aria-label="Search"
            className="w-full bg-transparent text-sm outline-none"
          />
          {q && (
            <button onClick={() => setQ("")} aria-label="Clear">
              <CloseIcon size={16} />
            </button>
          )}
        </div>

        {q.trim().length > 0 && q.trim().length < 3 && (
          <p className="mb-3 text-center text-xs text-muted">
            Please write at least 3 characters to search…
          </p>
        )}

        {!q && recent.length > 0 && (
          <div className="mb-4">
            <div className="mb-2 flex items-center justify-between">
              <p className="text-[11px] font-semibold uppercase tracking-wide text-muted">
                Recent searches
              </p>
              <button
                onClick={() => {
                  clearRecentSearches();
                  setRecent([]);
                }}
                className="text-[11px] font-medium text-brand"
              >
                Clear
              </button>
            </div>
            <div className="flex flex-wrap gap-1.5">
              {recent.map((r) => (
                <button
                  key={r}
                  onClick={() => setQ(r)}
                  className="rounded-full border border-line bg-surface px-2.5 py-1 text-[11px] hover:text-brand"
                >
                  {r}
                </button>
              ))}
            </div>
          </div>
        )}

        <div className="grid grid-cols-1 gap-3 sm:grid-cols-2 lg:grid-cols-3">
          {loading
            ? Array.from({ length: 4 }).map((_, i) => <BatchCardSkeleton key={i} />)
            : items.map((b) => <BatchCard key={b.id} batch={b} />)}
        </div>

        {!loading && debounced.trim().length >= 3 && items.length === 0 && (
          <EmptyState
            icon={<SearchIcon size={32} />}
            title="No results"
            hint={`Nothing matched “${debounced}”. Try the batch id or teacher name.`}
          />
        )}
        {!q && recent.length === 0 && (
          <EmptyState
            icon={<SearchIcon size={32} />}
            title="Search the library"
            hint="Type at least 3 characters — batch names, faculty and ids all work."
          />
        )}
      </PageContainer>
    </>
  );
}

export default function SearchPage() {
  return (
    <Suspense fallback={<div className="p-6 text-sm text-muted">Loading search…</div>}>
      <SearchInner />
    </Suspense>
  );
}
