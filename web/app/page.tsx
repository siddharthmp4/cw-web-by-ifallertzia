"use client";

import Link from "next/link";
import { useEffect, useMemo, useState } from "react";
import { BatchCard, BatchCardSkeleton } from "@/components/BatchCard";
import {
  ChevronRight,
  DownloadIcon,
  GridIcon,
  HeartIcon,
  HistoryIcon,
  InfoIcon,
  PlayIcon,
  SearchIcon,
  CloseIcon,
  BookIcon,
} from "@/components/icons";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { Failure } from "@/components/Failure";
import { useApi } from "@/components/useApi";
import { useSession } from "@/components/useSession";
import { getFavourites, getHistory, getDownloads, subscribe, getRecentSearches } from "@/lib/store";
import { encodeLecture } from "@/lib/enc";
import type { Batch, HistoryEntry } from "@/lib/types";

type Tab = "home" | "all" | "free";

const TABS: Array<{ id: Tab; label: string }> = [
  { id: "home", label: "Home" },
  { id: "all", label: "All Batches" },
  { id: "free", label: "Free Batches" },
];

export default function HomePage() {
  const [tab, setTab] = useState<Tab>("home");
  const [q, setQ] = useState("");
  // the home page carries the gate: it signs the visitor in before asking for data
  const session = useSession();
  const batches = useApi<{ items: Batch[]; hasMore: boolean }>(
    session.state === "active" ? `/api/cw/batches?page=1&limit=50` : null,
  );
  const config = useApi<any>(`/api/cw/config`);
  const [stats, setStats] = useState({ fav: 0, history: 0, downloads: 0 });
  const [recent, setRecent] = useState<string[]>([]);
  const [bannerClosed, setBannerClosed] = useState(false);

  useEffect(() => {
    const sync = () => {
      setStats({
        fav: getFavourites().length,
        history: getHistory().length,
        downloads: getDownloads().length,
      });
      setRecent(getRecentSearches());
    };
    sync();
    return subscribe(sync);
  }, []);

  const items = batches.data?.items ?? [];

  const filtered = useMemo(() => {
    const term = q.trim().toLowerCase();
    let list = items;
    if (term.length >= 2) {
      list = list.filter(
        (b) =>
          b.batchName.toLowerCase().includes(term) ||
          String(b.instructorName ?? "").toLowerCase().includes(term) ||
          String(b.id).includes(term),
      );
    }
    if (tab === "free") list = list.filter((b) => String(b.isPaid ?? "0") === "0");
    return list;
  }, [items, q, tab]);

  const featured = items.slice(0, 4);
  const history: HistoryEntry[] = typeof window !== "undefined" ? getHistory().slice(0, 5) : [];
  const announcement = config.data?.config?.announcement;

  return (
    <>
      <Header />
      <PageContainer>
        {/* search entry */}
        <form
          action="/search"
          className="mb-3 flex items-center gap-2 rounded-full border border-line bg-surface px-4 py-2.5 shadow-sm"
        >
          <SearchIcon className="text-muted" size={18} />
          <input
            type="search"
            name="q"
            placeholder="Search batches, teachers, batch id…"
            aria-label="Search batches"
            className="w-full bg-transparent text-sm outline-none placeholder:text-muted"
          />
          <button
            type="submit"
            className="rounded-full bg-brand px-3 py-1 text-xs font-semibold text-white"
          >
            Go
          </button>
        </form>

        {/* quick actions */}
        <div className="mb-4 grid grid-cols-4 gap-2">
          {[
            { href: "/batches", label: "Batches", icon: GridIcon, count: items.length },
            { href: "/history", label: "History", icon: HistoryIcon, count: stats.history },
            { href: "/favourites", label: "Saved", icon: HeartIcon, count: stats.fav },
            { href: "/downloads", label: "Downloads", icon: DownloadIcon, count: stats.downloads },
          ].map((a) => (
            <Link
              key={a.href}
              href={a.href}
              className="flex flex-col items-center gap-1 rounded-2xl border border-line bg-surface py-3 text-[11px] font-medium text-muted shadow-sm hover:text-brand"
            >
              <a.icon size={20} className="text-brand" />
              {a.label}
              <span className="rounded-full bg-brand/10 px-1.5 text-[10px] font-semibold text-brand">
                {a.count}
              </span>
            </Link>
          ))}
        </div>

        {/* announcement banner (imageSlider / announcement* prefs) */}
        {announcement?.visible && !bannerClosed && (
          <div className="mb-4 flex items-start gap-3 rounded-2xl border border-brand/30 bg-brand/10 p-3">
            <InfoIcon className="mt-0.5 shrink-0 text-brand" size={18} />
            <div className="min-w-0 flex-1">
              <p className="text-xs font-bold text-brand">{announcement.title}</p>
              {announcement.description && (
                <p className="mt-0.5 line-clamp-2 text-[11px] text-muted">{announcement.description}</p>
              )}
            </div>
            <button
              onClick={() => setBannerClosed(true)}
              aria-label="Dismiss"
              className="rounded-full p-1 text-muted hover:bg-surface"
            >
              <CloseIcon size={15} />
            </button>
          </div>
        )}

        {/* featured carousel */}
        {tab === "home" && featured.length > 0 && (
          <section className="mb-5">
            <SectionHead title="Continue where you left" href="/batches" />
            <div className="no-scrollbar -mx-3 flex snap-x gap-3 overflow-x-auto px-3 pb-1">
              {featured.map((b) => (
                <Link
                  key={b.id}
                  href={`/batch/${b.id}`}
                  className="group relative w-64 shrink-0 snap-start overflow-hidden rounded-2xl border border-line bg-surface shadow-sm"
                >
                  <div className="relative aspect-[16/9]">
                    {/* eslint-disable-next-line @next/next/no-img-element */}
                    <img src={b.imageUrl} alt="" className="h-full w-full object-cover" />
                    <div className="absolute inset-0 bg-gradient-to-t from-black/70 via-black/10 to-transparent" />
                    <div className="absolute bottom-2 left-2 right-2">
                      <p className="line-clamp-2 text-xs font-semibold text-white">{b.batchName}</p>
                      <p className="text-[10px] text-white/70">{b.instructorName}</p>
                    </div>
                    <span className="absolute right-2 top-2 flex h-8 w-8 items-center justify-center rounded-full bg-white/90 text-brand">
                      <PlayIcon size={14} />
                    </span>
                  </div>
                </Link>
              ))}
            </div>
          </section>
        )}

        {/* recent searches */}
        {recent.length > 0 && tab !== "free" && (
          <section className="mb-4">
            <p className="mb-2 text-[11px] font-semibold uppercase tracking-wide text-muted">
              Recent searches
            </p>
            <div className="flex flex-wrap gap-1.5">
              {recent.map((r) => (
                <Link
                  key={r}
                  href={`/search?q=${encodeURIComponent(r)}`}
                  className="rounded-full border border-line bg-surface px-2.5 py-1 text-[11px] text-muted hover:text-brand"
                >
                  {r}
                </Link>
              ))}
            </div>
          </section>
        )}

        {/* tabs */}
        <div className="sticky top-14 z-20 -mx-3 mb-3 flex gap-1 border-b border-line bg-canvas/95 px-3 py-2 backdrop-blur">
          {TABS.map((t) => (
            <button
              key={t.id}
              onClick={() => setTab(t.id)}
              className={`rounded-full px-3 py-1.5 text-xs font-semibold transition ${
                tab === t.id ? "bg-brand text-white shadow-sm" : "text-muted hover:bg-surface"
              }`}
            >
              {t.label}
            </button>
          ))}
          <div className="ml-auto flex items-center text-[10px] text-muted">
            {batches.upstream ?? ""}
          </div>
        </div>

        {session.state === "blocked" && (
          <div className="mb-3">
            <Failure
              result={{ ok: false, status: 401, data: null, message: session.message, upstream: "live" }}
              title="Could not sign in automatically"
              onRetry={session.retry}
            />
            <p className="mt-2 text-[11px] text-muted">
              The content below needs your own account.{" "}
              <Link href="/login" className="font-semibold text-brand underline">
                Sign in manually
              </Link>{" "}
              and the batches will load.
            </p>
          </div>
        )}

        {(session.state === "unavailable" || (batches.error && !batches.loading)) && (
          <div className="mb-3">
            <Failure
              result={{
                ok: false,
                status: batches.status ?? 0,
                data: null,
                message: batches.error ?? "The API could not be reached. Check the connection test for the failing step.",
                upstream: batches.upstream ?? "live",
              }}
              title="Batches could not be loaded"
              onRetry={() => {
                session.retry();
                batches.reload();
              }}
            />
          </div>
        )}

        {tab !== "free" && (
          <div className="mb-3 flex items-center gap-2 rounded-xl border border-line bg-surface px-3 py-2">
            <SearchIcon size={16} className="text-muted" />
            <input
              value={q}
              onChange={(e) => setQ(e.target.value)}
              placeholder="Filter this list…"
              aria-label="Filter list"
              className="w-full bg-transparent text-xs outline-none"
            />
            {q && (
              <button onClick={() => setQ("")} aria-label="Clear filter">
                <CloseIcon size={14} />
              </button>
            )}
          </div>
        )}

        <div className="grid grid-cols-1 gap-3 sm:grid-cols-2 lg:grid-cols-3">
          {batches.loading || session.state === "checking"
            ? Array.from({ length: 6 }).map((_, i) => <BatchCardSkeleton key={i} />)
            : filtered.map((b) => <BatchCard key={b.id} batch={b} />)}
        </div>

        {session.state === "active" && !batches.loading && filtered.length === 0 && (
          <EmptyState
            icon={<BookIcon size={34} />}
            title="No batches found"
            hint={q ? `Nothing matches “${q}”. Try a different keyword or batch id.` : "Try the Free Batches tab."}
          />
        )}

        {/* continue watching */}
        {history.length > 0 && (
          <section className="mt-6">
            <SectionHead title="Recently watched" href="/history" />
            <ul className="space-y-2">
              {history.map((h) => (
                <li key={String(h.id)}>
                  <Link
                    href={`/watch/${h.id}?batchId=${h.batchId}&l=${encodeLecture(
                      h as unknown as Record<string, unknown>,
                    )}`}
                    className="flex items-center gap-3 rounded-xl border border-line bg-surface p-2"
                  >
                    <span className="flex h-10 w-14 items-center justify-center rounded-lg bg-brand/10 text-brand">
                      <PlayIcon size={14} />
                    </span>
                    <span className="min-w-0 flex-1">
                      <span className="block truncate text-xs font-semibold">
                        {String(h.lessonName ?? "Lecture")}
                      </span>
                      <span className="block truncate text-[10px] text-muted">
                        {h.batchName ?? h.batchId} · {new Date(h.watchedAt).toLocaleDateString()}
                      </span>
                    </span>
                    <ChevronRight size={16} className="text-muted" />
                  </Link>
                </li>
              ))}
            </ul>
          </section>
        )}
      </PageContainer>
    </>
  );
}

function SectionHead({ title, href }: { title: string; href: string }) {
  return (
    <div className="mb-2 flex items-center justify-between">
      <h2 className="text-sm font-bold">{title}</h2>
      <Link href={href} className="flex items-center gap-0.5 text-[11px] font-medium text-brand">
        See all <ChevronRight size={13} />
      </Link>
    </div>
  );
}
