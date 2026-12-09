"use client";

import Link from "next/link";
import { useEffect, useState } from "react";
import type { Batch } from "@/lib/types";
import { HeartIcon, PlayIcon } from "./icons";
import { getFavourites, subscribe, toggleFavourite } from "@/lib/store";

export function BatchCard({ batch, priority }: { batch: Batch; priority?: boolean }) {
  const [fav, setFav] = useState(false);

  useEffect(() => {
    const sync = () =>
      setFav(getFavourites().some((b) => String(b.id) === String(batch.id)));
    sync();
    return subscribe(sync);
  }, [batch.id]);

  const paid = String(batch.isPaid ?? "0") !== "0";

  return (
    <div className="group relative overflow-hidden rounded-2xl border border-line bg-surface shadow-sm transition hover:shadow-md">
      <Link href={`/batch/${batch.id}`} className="block">
        <div className="relative aspect-video w-full overflow-hidden bg-brand/10">
          {/* eslint-disable-next-line @next/next/no-img-element */}
          <img
            src={batch.imageUrl || "/placeholder.svg"}
            alt=""
            loading={priority ? "eager" : "lazy"}
            className="h-full w-full object-cover transition duration-300 group-hover:scale-[1.03]"
          />
          <span className="absolute left-2 top-2 rounded-md bg-black/60 px-1.5 py-0.5 text-[11px] font-medium text-white backdrop-blur">
            #{batch.id}
          </span>
          {paid ? (
            <span className="absolute right-2 top-2 rounded-md bg-amber-400 px-1.5 py-0.5 text-[11px] font-bold text-black">
              PAID
            </span>
          ) : (
            <span className="absolute right-2 top-2 rounded-md bg-brand px-1.5 py-0.5 text-[11px] font-bold text-white">
              FREE
            </span>
          )}
          <span className="absolute inset-0 m-auto flex h-11 w-11 items-center justify-center rounded-full bg-white/85 text-brand opacity-0 shadow transition group-hover:opacity-100">
            <PlayIcon size={18} />
          </span>
        </div>
        <div className="space-y-1 p-3">
          <h3 className="line-clamp-2 text-sm font-semibold leading-snug">{batch.batchName}</h3>
          <div className="flex items-center justify-between text-xs text-muted">
            <span className="truncate">{batch.instructorName ?? "CareerWill Faculty"}</span>
            {typeof batch.students === "string" && <span>{batch.students} learners</span>}
          </div>
        </div>
      </Link>
      <button
        type="button"
        aria-label={fav ? "Remove from favourites" : "Add to favourites"}
        aria-pressed={fav}
        onClick={() => setFav(toggleFavourite(batch))}
        className={`absolute bottom-3 right-3 rounded-full p-2 transition ${
          fav ? "bg-rose-50 text-rose-500 dark:bg-rose-500/15" : "bg-canvas text-muted hover:text-rose-500"
        }`}
      >
        <HeartIcon size={16} filled={fav} />
      </button>
    </div>
  );
}

export function BatchCardSkeleton() {
  return (
    <div className="overflow-hidden rounded-2xl border border-line bg-surface">
      <div className="skeleton aspect-video w-full" />
      <div className="space-y-2 p-3">
        <div className="skeleton h-3.5 w-4/5 rounded" />
        <div className="skeleton h-3 w-2/5 rounded" />
      </div>
    </div>
  );
}
