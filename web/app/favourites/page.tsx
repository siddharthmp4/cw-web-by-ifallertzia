"use client";

import { useEffect, useState } from "react";
import Link from "next/link";
import { BatchCard } from "@/components/BatchCard";
import { Header, PageContainer, EmptyState } from "@/components/Shell";
import { HeartIcon } from "@/components/icons";
import { getFavourites, subscribe } from "@/lib/store";
import type { Batch } from "@/lib/types";

/** `fav.paidFavListView` — the app's Favourite tab. */
export default function FavouritesPage() {
  const [items, setItems] = useState<Batch[]>([]);
  useEffect(() => {
    const sync = () => setItems(getFavourites());
    sync();
    return subscribe(sync);
  }, []);

  return (
    <>
      <Header title="Favourites" back />
      <PageContainer>
        {items.length === 0 ? (
          <EmptyState
            icon={<HeartIcon size={34} />}
            title="No favourites yet"
            hint="Tap the heart on any batch card to pin it here."
            action={
              <Link href="/batches" className="rounded-full bg-brand px-4 py-1.5 text-xs font-semibold text-white">
                Browse batches
              </Link>
            }
          />
        ) : (
          <div className="grid grid-cols-1 gap-3 sm:grid-cols-2 lg:grid-cols-3">
            {items.map((b) => (
              <BatchCard key={b.id} batch={b} />
            ))}
          </div>
        )}
      </PageContainer>
    </>
  );
}
