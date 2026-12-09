"use client";

import Link from "next/link";
import { usePathname, useRouter } from "next/navigation";
import { useEffect, useState } from "react";
import {
  BatchIcon,
  ChevronLeft,
  DownloadIcon,
  HeartIcon,
  InfoIcon,
  HistoryIcon,
  HomeIcon,
  KeyIcon,
  MenuIcon,
  MoonIcon,
  SearchIcon,
  SettingsIcon,
  SunIcon,
  UserIcon,
  CloseIcon,
} from "./icons";
import { applyTheme, getTheme, setTheme, type Theme } from "@/lib/store";

const NAV = [
  { href: "/", label: "Home", icon: HomeIcon },
  { href: "/batches", label: "Batches", icon: BatchIcon },
  { href: "/history", label: "History", icon: HistoryIcon },
  { href: "/favourites", label: "Favourites", icon: HeartIcon },
];

export function ThemeToggle({ compact }: { compact?: boolean }) {
  const [theme, setLocal] = useState<Theme>("system");

  useEffect(() => {
    setLocal(getTheme());
    const mq = window.matchMedia("(prefers-color-scheme: dark)");
    const onChange = () => {
      if (getTheme() === "system") applyTheme("system");
    };
    mq.addEventListener("change", onChange);
    return () => mq.removeEventListener("change", onChange);
  }, []);

  const cycle = () => {
    const next: Theme = theme === "light" ? "dark" : theme === "dark" ? "system" : "light";
    setLocal(next);
    setTheme(next);
  };
  const Icon = theme === "dark" ? MoonIcon : theme === "light" ? SunIcon : SunIcon;

  return (
    <button
      type="button"
      onClick={cycle}
      aria-label={`Theme: ${theme}. Click to change`}
      className="flex items-center gap-1.5 rounded-full border border-line bg-surface px-2.5 py-1.5 text-xs font-medium text-muted hover:text-ink"
    >
      <Icon size={15} />
      {!compact && <span className="capitalize">{theme}</span>}
    </button>
  );
}

export function Header({ title, back }: { title?: string; back?: boolean }) {
  const router = useRouter();
  const [open, setOpen] = useState(false);
  const pathname = usePathname();

  useEffect(() => setOpen(false), [pathname]);

  return (
    <>
      <header className="sticky top-0 z-40 border-b border-line bg-brand text-white shadow-sm">
        <div className="mx-auto flex h-14 max-w-6xl items-center gap-2 px-3">
          {back ? (
            <button
              type="button"
              onClick={() => router.back()}
              aria-label="Go back"
              className="rounded-full p-1.5 hover:bg-white/15"
            >
              <ChevronLeft size={22} />
            </button>
          ) : (
            <button
              type="button"
              onClick={() => setOpen(true)}
              aria-label="Open menu"
              className="rounded-full p-1.5 hover:bg-white/15"
            >
              <MenuIcon size={22} />
            </button>
          )}

          {title ? (
            <h1 className="min-w-0 flex-1 truncate text-[15px] font-semibold">{title}</h1>
          ) : (
            <Link href="/" className="flex min-w-0 flex-1 items-center gap-2">
              <Logo />
              <span className="truncate text-[15px] font-bold tracking-tight">Career Will</span>
            </Link>
          )}

          <Link
            href="/search"
            aria-label="Search batches"
            className="rounded-full p-1.5 hover:bg-white/15"
          >
            <SearchIcon size={20} />
          </Link>
          <Link href="/downloads" aria-label="Downloads" className="hidden rounded-full p-1.5 hover:bg-white/15 sm:block">
            <DownloadIcon size={20} />
          </Link>
          <Link href="/settings" aria-label="Settings" className="rounded-full p-1.5 hover:bg-white/15">
            <SettingsIcon size={20} />
          </Link>
        </div>
      </header>

      {open && (
        <div className="fixed inset-0 z-50 flex">
          <div
            className="absolute inset-0 bg-black/50"
            onClick={() => setOpen(false)}
            aria-hidden
          />
          <aside className="relative z-10 flex h-full w-72 flex-col bg-surface shadow-xl">
            <div className="flex items-center justify-between border-b border-line bg-brand p-4 text-white">
              <div className="flex items-center gap-2">
                <Logo />
                <div>
                  <p className="text-sm font-bold leading-tight">Career Will</p>
                  <p className="text-[11px] text-white/75">web · TheMadXABhi port</p>
                </div>
              </div>
              <button onClick={() => setOpen(false)} aria-label="Close menu" className="rounded-full p-1 hover:bg-white/15">
                <CloseIcon size={18} />
              </button>
            </div>
            <nav className="flex-1 overflow-y-auto p-2">
              {NAV.map((n) => (
                <Link
                  key={n.href}
                  href={n.href}
                  className={`flex items-center gap-3 rounded-xl px-3 py-2.5 text-sm font-medium hover:bg-canvas ${
                    pathname === n.href ? "bg-brand/10 text-brand" : ""
                  }`}
                >
                  <n.icon size={18} /> {n.label}
                </Link>
              ))}
              <div className="my-2 h-px bg-line" />
              {[
                { href: "/search", label: "Search", icon: SearchIcon },
                { href: "/downloads", label: "Downloads", icon: DownloadIcon },
                { href: "/login", label: "Sign in / Auth key", icon: KeyIcon },
                { href: "/status", label: "Connection test", icon: InfoIcon },
                { href: "/settings", label: "Settings", icon: SettingsIcon },
              ].map((n) => (
                <Link
                  key={n.href}
                  href={n.href}
                  className="flex items-center gap-3 rounded-xl px-3 py-2.5 text-sm font-medium hover:bg-canvas"
                >
                  <n.icon size={18} /> {n.label}
                </Link>
              ))}
            </nav>
            <div className="border-t border-line p-3">
              <ThemeToggle />
            </div>
          </aside>
        </div>
      )}
    </>
  );
}

function Logo() {
  return (
    <span className="flex h-8 w-8 items-center justify-center rounded-full bg-white text-brand ring-2 ring-brand-light">
      <svg viewBox="0 0 24 24" width="17" height="17" aria-hidden>
        <path d="M5 20V4l6 4 3-4 5 3v9l-4 3-4-3-6 4Z" fill="currentColor" opacity="0.92" />
        <circle cx="16.6" cy="7.2" r="2.2" fill="#e94b3c" />
      </svg>
    </span>
  );
}

export function BottomNav() {
  const pathname = usePathname();
  const items = [
    { href: "/", label: "Home", icon: HomeIcon },
    { href: "/batches", label: "Batches", icon: BatchIcon },
    { href: "/search", label: "Search", icon: SearchIcon },
    { href: "/history", label: "History", icon: HistoryIcon },
    { href: "/favourites", label: "Saved", icon: HeartIcon },
  ];
  return (
    <nav className="fixed inset-x-0 bottom-0 z-40 border-t border-line bg-surface/95 backdrop-blur md:hidden">
      <ul className="mx-auto flex max-w-lg">
        {items.map((i) => {
          const active = pathname === i.href;
          return (
            <li key={i.href} className="flex-1">
              <Link
                href={i.href}
                className={`flex flex-col items-center gap-0.5 py-2 text-[10px] font-medium ${
                  active ? "text-brand" : "text-muted"
                }`}
              >
                <i.icon size={20} />
                {i.label}
              </Link>
            </li>
          );
        })}
      </ul>
    </nav>
  );
}

export function Footer() {
  return (
    <footer className="mx-auto mt-10 max-w-6xl px-3 pb-24 pt-6 text-center text-[11px] text-muted md:pb-10">
      <p>
        Web port of the CareerWill Android app protocol · original app, API and content © CareerWill /
        TheMadXABhi.
      </p>
      <p className="mt-1">
        UI rebuilt from the decompiled APK for interoperability.{" "}
        <Link href="/settings" className="underline">
          About this build
        </Link>
      </p>
    </footer>
  );
}

export function PageContainer({ children }: { children: React.ReactNode }) {
  return <main className="mx-auto w-full max-w-6xl flex-1 px-3 pb-24 pt-3 md:pb-8">{children}</main>;
}

export function EmptyState({
  title,
  hint,
  icon,
  action,
}: {
  title: string;
  hint?: string;
  icon?: React.ReactNode;
  action?: React.ReactNode;
}) {
  return (
    <div className="flex flex-col items-center justify-center gap-2 rounded-2xl border border-dashed border-line bg-surface/60 px-6 py-14 text-center">
      <div className="text-brand/60">{icon ?? <UserIcon size={34} />}</div>
      <p className="text-sm font-semibold">{title}</p>
      {hint && <p className="max-w-xs text-xs text-muted">{hint}</p>}
      {action && <div className="mt-2">{action}</div>}
    </div>
  );
}
