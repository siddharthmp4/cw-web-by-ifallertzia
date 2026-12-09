/**
 * Shared types mirroring the reverse-engineered CareerWill API payloads.
 * See docs/APP-REVERSE-ENGINEERING.md §4 for the endpoint map.
 */

export interface Batch {
  id: string | number;
  batchName: string;
  imageUrl?: string;
  instructorName?: string;
  isPaid?: string | number;
  [key: string]: unknown;
}

export interface Subject {
  id: string | number;
  name: string;
  batchId?: string;
  batchName?: string;
  [key: string]: unknown;
}

export interface Chapter {
  id: string | number;
  name: string;
  batchId?: string;
  subjectId?: string;
  [key: string]: unknown;
}

export interface Topic {
  id: string | number;
  topicName: string;
  [key: string]: unknown;
}

export interface Lecture {
  id: string | number;
  lessonName: string;
  timeDuration?: string;
  startDateTime?: string;
  clsStatus?: string;
  posterUrl?: string;
  lessonExt?: string;
  isPaid?: string | number;
  [key: string]: unknown;
}

export interface NoteDoc {
  id: string | number;
  docTitle: string;
  docUrl: string;
  publishedAt?: string;
  [key: string]: unknown;
}

export interface PlaybackSource {
  kind: "dash" | "hls" | "youtube" | "file";
  url: string;
  /** clearkeys in `kid:key` form when present */
  clearKeys?: string;
  /** widevine license url when the asset is not clearkey */
  licenseUrl?: string;
  mimeType?: string;
  /** direct download url */
  downloadUrl?: string;
  title: string;
  poster?: string;
}

export interface ApiResult<T> {
  ok: boolean;
  status: number;
  data: T;
  message?: string;
  upstream: "live" | "demo";
}

export interface Paged<T> {
  items: T[];
  page: number;
  limit: number;
  hasMore: boolean;
}

/** Watch-history row stored on the device (`history.historyListView`). */
export interface HistoryEntry extends Lecture {
  batchId: string;
  topicId: string;
  batchName?: string;
  watchedAt: number;
  position?: number;
}
