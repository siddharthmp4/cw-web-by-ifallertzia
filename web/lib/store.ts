"use client";

/**
 * Browser-side persistence — the web equivalent of the APK's SharedPreferences
 * buckets: `fav` (paidFavListView), `history` (historyListView), `a` (theme).
 */
import type { Batch, Lecture } from "./types";

const listeners = new Set<() => void>();
export function subscribe(fn: () => void): () => void {
  listeners.add(fn);
  return () => {
    listeners.delete(fn);
  };
}
function emit() {
  for (const fn of listeners) fn();
}

function read<T>(key: string, fallback: T): T {
  if (typeof window === "undefined") return fallback;
  try {
    const raw = window.localStorage.getItem(key);
    return raw ? (JSON.parse(raw) as T) : fallback;
  } catch {
    return fallback;
  }
}
function write(key: string, value: unknown) {
  if (typeof window === "undefined") return;
  try {
    window.localStorage.setItem(key, JSON.stringify(value));
    emit();
  } catch {
    /* quota */
  }
}

/* ── favourites: `fav.paidFavListView` ───────────────────────────────────── */
const FAV_KEY = "cw.fav.v1";
export const getFavourites = () => read<Batch[]>(FAV_KEY, []);
export function isFavourite(id: string | number) {
  return getFavourites().some((b) => String(b.id) === String(id));
}
export function toggleFavourite(batch: Batch) {
  const list = getFavourites();
  const exists = list.some((b) => String(b.id) === String(batch.id));
  const next = exists ? list.filter((b) => String(b.id) !== String(batch.id)) : [batch, ...list];
  write(FAV_KEY, next);
  return !exists;
}

/* ── watch history: `history.historyListView` ────────────────────────────── */
export interface HistoryEntry extends Lecture {
  batchId: string;
  topicId: string;
  batchName?: string;
  watchedAt: number;
  position?: number;
}
const HIST_KEY = "cw.history.v1";
export const getHistory = () => read<HistoryEntry[]>(HIST_KEY, []);
export function addHistory(entry: Omit<HistoryEntry, "watchedAt">) {
  const list = getHistory().filter((h) => String(h.id) !== String(entry.id));
  write(HIST_KEY, [{ ...entry, watchedAt: Date.now() }, ...list].slice(0, 100));
}
export function savePosition(id: string, position: number) {
  const list = getHistory();
  const idx = list.findIndex((h) => String(h.id) === String(id));
  if (idx >= 0) {
    list[idx] = { ...list[idx], position };
    write(HIST_KEY, list);
  }
}
export function clearHistory() {
  write(HIST_KEY, []);
}
export function removeHistory(id: string) {
  write(
    HIST_KEY,
    getHistory().filter((h) => String(h.id) !== String(id)),
  );
}

/* ── downloads ledger ────────────────────────────────────────────────────── */
export interface DownloadEntry {
  id: string;
  title: string;
  url: string;
  kind: "video" | "pdf";
  size?: string;
  at: number;
}
const DL_KEY = "cw.downloads.v1";
export const getDownloads = () => read<DownloadEntry[]>(DL_KEY, []);
export function addDownload(entry: Omit<DownloadEntry, "at">) {
  const list = getDownloads().filter((d) => d.id !== entry.id);
  write(DL_KEY, [{ ...entry, at: Date.now() }, ...list]);
}
export function removeDownload(id: string) {
  write(
    DL_KEY,
    getDownloads().filter((d) => d.id !== id),
  );
}

/* ── recent searches ─────────────────────────────────────────────────────── */
const RECENT_KEY = "cw.recent.v1";
export const getRecentSearches = () => read<string[]>(RECENT_KEY, []);
export function pushRecentSearch(q: string) {
  const term = q.trim();
  if (!term) return;
  const list = getRecentSearches().filter((s) => s.toLowerCase() !== term.toLowerCase());
  write(RECENT_KEY, [term, ...list].slice(0, 8));
}
export function clearRecentSearches() {
  write(RECENT_KEY, []);
}

/* ── theme ───────────────────────────────────────────────────────────────── */
export type Theme = "light" | "dark" | "system";
const THEME_KEY = "cw.theme";
export function getTheme(): Theme {
  if (typeof window === "undefined") return "system";
  return (window.localStorage.getItem(THEME_KEY) as Theme) || "system";
}
export function setTheme(theme: Theme) {
  if (typeof window === "undefined") return;
  window.localStorage.setItem(THEME_KEY, theme);
  applyTheme(theme);
  emit();
}
export function applyTheme(theme: Theme) {
  if (typeof document === "undefined") return;
  const dark =
    theme === "dark" ||
    (theme === "system" && window.matchMedia("(prefers-color-scheme: dark)").matches);
  document.documentElement.classList.toggle("dark", dark);
}
