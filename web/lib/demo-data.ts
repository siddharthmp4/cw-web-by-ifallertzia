/**
 * Demo provider.
 *
 * The upstream host is not reachable from the build sandbox (Cloudflare + egress
 * allowlist) and paid routes additionally require a 16-char `X-Auth-Key`.
 * This dataset mirrors the *exact* response shapes of the APK so the whole UI
 * (search, pagination, batch tree, player, downloads) works end-to-end.
 * Flip `CW_LIVE=1` with a reachable upstream to go live.
 */
import type { Batch, Chapter, Lecture, NoteDoc, Subject, Topic } from "./types";

const IMG = (seed: string) => `https://picsum.photos/seed/${seed}/640/360`;

export const BATCHES: Batch[] = [
  { id: "1001", batchName: "SSC CGL 2026 Complete Foundation", instructorName: "Amit Singh", imageUrl: IMG("cgl26"), isPaid: "0", price: "Free", students: "182K" },
  { id: "1002", batchName: "RRB NTPC 2026 Selection Batch", instructorName: "Rohit Kumar", imageUrl: IMG("ntpc26"), isPaid: "0", price: "Free", students: "94K" },
  { id: "1003", batchName: "Bank PO Prelims + Mains 2026", instructorName: "Neha Verma", imageUrl: IMG("bankpo"), isPaid: "1", price: "₹1,499", students: "46K" },
  { id: "1004", batchName: "Class 10 Science — Board Booster", instructorName: "S. Sharma", imageUrl: IMG("class10"), isPaid: "0", price: "Free", students: "220K" },
  { id: "1005", batchName: "UPSC Prelims Foundation 2027", instructorName: "P. Nair", imageUrl: IMG("upsc27"), isPaid: "1", price: "₹3,999", students: "31K" },
  { id: "1006", batchName: "Bihar SI / Daroga Complete Batch", instructorName: "K. Yadav", imageUrl: IMG("biharsipo"), isPaid: "0", price: "Free", students: "76K" },
  { id: "1007", batchName: "SSC CHSL 2026 Target Batch", instructorName: "Anjali Rao", imageUrl: IMG("chsl26"), isPaid: "0", price: "Free", students: "88K" },
  { id: "1008", batchName: "JEE Main Physics Crash Course", instructorName: "R. Iyer", imageUrl: IMG("jeephy"), isPaid: "1", price: "₹999", students: "24K" },
  { id: "1009", batchName: "NDA 2026 Written + SSB", instructorName: "Vikram Chauhan", imageUrl: IMG("nda26"), isPaid: "0", price: "Free", students: "39K" },
  { id: "1010", batchName: "State Police Constable 2026", instructorName: "S. Mishra", imageUrl: IMG("police26"), isPaid: "0", price: "Free", students: "120K" },
  { id: "1011", batchName: "CTET Paper 1 & 2 2026", instructorName: "Meera Joshi", imageUrl: IMG("ctet26"), isPaid: "0", price: "Free", students: "65K" },
  { id: "1012", batchName: "GATE CS 2027 Rankers Batch", instructorName: "A. Kulkarni", imageUrl: IMG("gatecs"), isPaid: "1", price: "₹4,999", students: "12K" },
];

const SUBJECT_NAMES = ["Mathematics", "Reasoning", "General Studies", "English", "Current Affairs"];

export function subjectsFor(batch: Batch): Subject[] {
  return SUBJECT_NAMES.map((name, i) => ({
    id: `${batch.id}-s${i + 1}`,
    name,
    batchId: String(batch.id),
    batchName: batch.batchName,
    teacher: ["Amit Singh", "Rohit Kumar", "Neha Verma", "P. Nair", "S. Sharma"][i],
    totalChapters: 4,
  }));
}

export function chaptersFor(batchId: string, subjectId: string): Chapter[] {
  const subject = SUBJECT_NAMES[Number(subjectId.split("-s")[1]) - 1] ?? "Mathematics";
  return [1, 2, 3, 4].map((n) => ({
    id: `${subjectId}-c${n}`,
    name: `${subject} — Chapter ${n}`,
    batchId,
    subjectId,
    classes: 6,
    notes: 2,
  }));
}

export function topicsFor(kind: "class" | "notes" | "dpp", chapterId: string): Topic[] {
  const label = kind === "class" ? "Class" : kind === "notes" ? "Notes" : "DPP";
  const count = kind === "class" ? 6 : 2;
  return Array.from({ length: count }, (_, i) => ({
    id: `${chapterId}-${kind}-t${i + 1}`,
    topicName: `${chapterId.split("-c")[1] ? `Ch ${chapterId.split("-c")[1]} · ` : ""}${label} ${i + 1}`,
  }));
}

export function lecturesFor(chapterId: string, topicId: string): Lecture[] {
  const start = new Date("2026-11-02T09:30:00+05:30").getTime();
  return Array.from({ length: 6 }, (_, i) => {
    const d = new Date(start + i * 86400000);
    return {
      id: `${topicId}-v${i + 1}`,
      lessonName: `Lecture ${i + 1} — ${chapterId.replace(/.*c/, "Ch ")} concept + PYQ`,
      timeDuration: `${48 + i * 7}m`,
      startDateTime: d.toISOString().slice(0, 19).replace("T", " "),
      startDate: d.toISOString().slice(0, 10),
      clsStatus: "1",
      posterUrl: IMG(`lec-${topicId}-${i}`),
      lessonExt: "vdocrypt",
      isPaid: "0",
      views: `${12 + i * 3}K`,
    };
  });
}

export function notesFor(chapterId: string, topicId: string): NoteDoc[] {
  return [
    { id: `${topicId}-n1`, docTitle: "Class Handwritten Notes", docUrl: "/api/demo/pdf/notes", publishedAt: "2026-11-04", size: "1.2 MB" },
    { id: `${topicId}-n2`, docTitle: "Practice Sheet with Solutions", docUrl: "/api/demo/pdf/practice", publishedAt: "2026-11-06", size: "820 KB" },
  ];
}

/**
 * Public sample streams used by the demo player. They are CORS-enabled, so the
 * browser fetches them directly (see lib/media.ts). Real lectures stream through
 * the signed proxy with Widevine/ClearKey exactly as the APK does.
 */
export const DEMO_STREAMS = {
  hls: {
    url: "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8",
    title: "Sample HLS lecture",
  },
  dash: {
    url: "https://dash.akamaized.net/akamai/bbb_30fps/bbb_30fps.mpd",
    title: "Sample DASH lecture",
  },
  file: {
    url: "https://download.blender.org/peach/bigbuckbunny_movies/BigBuckBunny_320x180.mp4",
    title: "Sample downloadable file",
  },
};
