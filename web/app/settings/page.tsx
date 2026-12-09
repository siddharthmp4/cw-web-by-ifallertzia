"use client";

import Link from "next/link";
import { useEffect, useState } from "react";
import { Header, PageContainer, ThemeToggle } from "@/components/Shell";
import { DownloadIcon, HeartIcon, HistoryIcon, KeyIcon, TrashIcon } from "@/components/icons";
import { useApi } from "@/components/useApi";
import {
  clearHistory,
  getFavourites,
  getHistory,
  getDownloads,
  subscribe,
  type Theme,
  getTheme,
} from "@/lib/store";

/** SettingsActivity — theme, storage, session, about. */
export default function SettingsPage() {
  const config = useApi<any>(`/api/cw/config`);
  const [counts, setCounts] = useState({ fav: 0, hist: 0, dl: 0 });
  const [theme, setLocalTheme] = useState<Theme>("system");

  useEffect(() => {
    const sync = () =>
      setCounts({
        fav: getFavourites().length,
        hist: getHistory().length,
        dl: getDownloads().length,
      });
    sync();
    setLocalTheme(getTheme());
    return subscribe(sync);
  }, []);

  const wipe = (fn: () => void) => {
    fn();
    setCounts({
      fav: getFavourites().length,
      hist: getHistory().length,
      dl: getDownloads().length,
    });
  };

  const signOut = async () => {
    await fetch("/api/cw/login", { method: "DELETE" });
    location.reload();
  };

  return (
    <>
      <Header title="Settings" back />
      <PageContainer>
        <div className="mx-auto max-w-2xl space-y-4">
          <Section title="Appearance">
            <Row label="Theme" hint="System follows your OS preference">
              <ThemeToggle />
            </Row>
          </Section>

          <Section title="Your data (this device)">
            <Row label="Favourites" hint={`${counts.fav} batches`} icon={<HeartIcon size={16} />}>
              <Link href="/favourites" className="text-[11px] font-semibold text-brand">
                Open
              </Link>
            </Row>
            <Row label="Watch history" hint={`${counts.hist} lectures`} icon={<HistoryIcon size={16} />}>
              <button
                onClick={() => wipe(clearHistory)}
                className="flex items-center gap-1 text-[11px] font-semibold text-warn"
              >
                <TrashIcon size={12} /> Clear
              </button>
            </Row>
            <Row label="Downloads" hint={`${counts.dl} items`} icon={<DownloadIcon size={16} />}>
              <Link href="/downloads" className="text-[11px] font-semibold text-brand">
                Open
              </Link>
            </Row>
          </Section>

          <Section title="Session">
            <Row label="Sign in" hint="Token or 16-char auth key" icon={<KeyIcon size={16} />}>
              <Link href="/login" className="text-[11px] font-semibold text-brand">
                Manage
              </Link>
            </Row>
            <Row label="Sign out" hint="Clears the httpOnly session cookie">
              <button
                onClick={signOut}
                className="rounded-full border border-line px-2.5 py-1 text-[11px] font-semibold text-warn"
              >
                Sign out
              </button>
            </Row>
          </Section>

          <Section title="Connection">
            <Row label="Connection test" hint="See the exact upstream handshake result">
              <Link href="/status" className="text-[11px] font-semibold text-brand">
                Run
              </Link>
            </Row>
            <Row label="Upstream" hint="The web app proxies the app’s signed API server-side">
              <span className="rounded-full bg-brand/10 px-2 py-0.5 text-[10px] font-bold uppercase text-brand">
                {config.data?.upstream ?? "…"}
              </span>
            </Row>
            <Row label="API host" hint={config.data?.config?.apiHost ?? "—"}>
              <span className="text-[11px] text-muted">{config.data?.config?.apiVersion ?? ""}</span>
            </Row>
            <p className="px-3 pb-3 text-[10px] leading-relaxed text-muted">
              Live API is the default. Demo fixtures load only if <code>CW_DEMO=1</code> is set.
              If the feed is empty, open the connection test to see which hop failed.
            </p>
          </Section>

          <Section title="About">
            <Row label="Version" hint="web build · ported from 21.06 TheMadXABhi">
              <span className="text-[11px] text-muted">1.0.0</span>
            </Row>
            <div className="px-3 pb-3 text-[10px] leading-relaxed text-muted">
              <p>
                This is an independent web re-implementation of the CareerWill Android client
                interface and its documented API protocol. All course content, branding and
                trademarks belong to their respective owners. See{" "}
                <code>docs/APP-REVERSE-ENGINEERING.md</code> for the full protocol writeup.
              </p>
            </div>
          </Section>
        </div>
      </PageContainer>
    </>
  );
}

function Section({ title, children }: { title: string; children: React.ReactNode }) {
  return (
    <section className="overflow-hidden rounded-2xl border border-line bg-surface">
      <h2 className="border-b border-line bg-canvas/60 px-3 py-2 text-[11px] font-bold uppercase tracking-wide text-muted">
        {title}
      </h2>
      <div className="divide-y divide-line">{children}</div>
    </section>
  );
}

function Row({
  label,
  hint,
  icon,
  children,
}: {
  label: string;
  hint?: string;
  icon?: React.ReactNode;
  children?: React.ReactNode;
}) {
  return (
    <div className="flex items-center gap-3 px-3 py-2.5">
      {icon && <span className="text-brand">{icon}</span>}
      <div className="min-w-0 flex-1">
        <p className="text-xs font-semibold">{label}</p>
        {hint && <p className="truncate text-[10px] text-muted">{hint}</p>}
      </div>
      {children}
    </div>
  );
}
