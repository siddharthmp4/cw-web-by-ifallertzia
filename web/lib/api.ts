/**
 * Data layer. Live is the default; failures come back as `ok:false` with the real
 * message so the UI can show an error instead of fake data.
 */
import { createHash } from "node:crypto";
import { resolveConfig, demoEnabled } from "./config";
import {
  BATCHES,
  chaptersFor,
  lecturesFor,
  notesFor,
  subjectsFor,
  topicsFor,
  DEMO_STREAMS,
} from "./demo-data";
import { buildHeaders, signedFetch, cleanToken, BRIGHTCOVE_ACCOUNT } from "./api-client";
import type {
  ApiResult,
  Batch,
  Chapter,
  Lecture,
  NoteDoc,
  Paged,
  PlaybackSource,
  Subject,
  Topic,
} from "./types";

export interface CallContext {
  /** raw upstream fields, filled in when the API answers with a rejection */
  raw?: { responseCode?: string; message?: string };
  clientId?: string;
  token?: string;
  authKey?: string;
  /** signed-in user's email/username, kept for the session banner */
  user?: string;
}

/**
 * Find a list in an API answer without depending on its exact nesting.
 *
 * The service wraps payloads differently per route and has changed the shape
 * more than once, so: look for any of the known key names anywhere in the tree,
 * and if none is present fall back to the first array of objects that is not a
 * scalar list. This keeps a screen populated even when a key is renamed.
 */
export function pickList(json: any, keys: string[]): Record<string, unknown>[] {
  const seen = new Set<any>();
  const wanted = keys.map((k) => k.toLowerCase());

  const byKey = (node: any, depth = 0): Record<string, unknown>[] | null => {
    if (!node || typeof node !== "object" || depth > 6 || seen.has(node)) return null;
    seen.add(node);
    if (Array.isArray(node)) {
      for (const item of node) {
        const hit = byKey(item, depth + 1);
        if (hit) return hit;
      }
      return null;
    }
    for (const [k, v] of Object.entries(node)) {
      if (wanted.includes(k.toLowerCase()) && Array.isArray(v)) {
        return v.filter((x) => x && typeof x === "object") as Record<string, unknown>[];
      }
    }
    for (const v of Object.values(node)) {
      const hit = byKey(v, depth + 1);
      if (hit) return hit;
    }
    return null;
  };

  const hit = byKey(json);
  if (hit) return hit;

  // last resort: the first array of objects anywhere
  const first = (node: any, depth = 0): Record<string, unknown>[] | null => {
    if (!node || typeof node !== "object" || depth > 6) return null;
    if (Array.isArray(node)) {
      const objs = node.filter((x) => x && typeof x === "object" && !Array.isArray(x));
      if (objs.length) return objs as Record<string, unknown>[];
      return null;
    }
    for (const v of Object.values(node)) {
      const r = first(v, depth + 1);
      if (r) return r;
    }
    return null;
  };
  return first(json) ?? [];
}

/** Find a nested object by key name, wherever it sits. */
export function pickObject(json: any, keys: string[], depth = 0): Record<string, any> | null {
  if (!json || typeof json !== "object" || depth > 6) return null;
  if (Array.isArray(json)) {
    for (const item of json) {
      const r = pickObject(item, keys, depth + 1);
      if (r) return r;
    }
    return null;
  }
  for (const k of keys) {
    const v = (json as any)[k];
    if (v && typeof v === "object" && !Array.isArray(v)) return v as Record<string, any>;
  }
  for (const v of Object.values(json)) {
    const r = pickObject(v, keys, depth + 1);
    if (r) return r;
  }
  return null;
}

const ctxHeaders = async (ctx: CallContext) => {
  const { config } = await resolveConfig();
  return {
    config,
    headers: await buildHeaders({
      clientId: ctx.clientId ?? "cwbyifallertzia",
      token: ctx.token,
      appVer: config.appVer,
      cwkey: config.cwkey,
      authKey: ctx.authKey,
      secret: config.secret,
    }),
  };
};

/**
 * Content routes, exactly as the app builds them.
 *
 *   batch list / search   apiHost + apiRoutes + /batches[/search]
 *   signed content        apiHost + apiRoutes + /cw-batch-…        (free)
 *                         apiHost + apiRoutes + /api/{ver}/batch-… (paid)
 *
 * Only the per-batch routes carry the `cw-` (or versioned) prefix; the batch feed
 * and its search are served from the plain path.
 */
function contentUrl(
  config: { apiHost: string; apiRoutes: string; apiVersion: string },
  route: string,
  paid = false,
) {
  const base = `${config.apiHost}${config.apiRoutes}`;
  if (!paid) return `${base}${route}`;
  return `${base}/api/${config.apiVersion}${route}`;
}

/**
 * Ask for a route in the order the app would, and stop at the first answer that
 * actually carries data.
 *
 *   1. the plain path under apiRoutes            (what this deployment serves)
 *   2. the same route with a `cw-` prefix        (older free branch of the app)
 *   3. the versioned paid path                   (subscribed accounts)
 *
 * A 200 with an empty body or `success:false` is not a hit, so a miss on the
 * first shape falls through instead of rendering an empty list.
 */
async function tryContent<T>(
  config: { apiHost: string; apiRoutes: string; apiVersion: string },
  route: string,
  paidHint: boolean,
  send: (url: string) => Promise<{ status: number; json: any; text: string }>,
) {
  const base = `${config.apiHost}${config.apiRoutes}`;
  const plain = `${base}${route}`;
  const cw = `${base}/cw-${route.replace(/^\//, "")}`;
  const paid = `${base}/api/${config.apiVersion}${route}`;
  const order = paidHint ? [paid, plain, cw] : [plain, cw, paid];

  let last: { status: number; json: any; text: string } = { status: 0, json: null, text: "" };
  let lastUrl = "";
  for (const url of order) {
    const res = await send(url);
    last = res;
    lastUrl = url;
    const ok = res.status >= 200 && res.status < 400 && res.json && res.json?.success !== false;
    if (ok) return res;
  }
  return { ...last, tried: order, lastUrl } as typeof last & { tried: string[]; lastUrl: string };
}

/** Run an API call. `demo` is only used when demo mode is switched on. */
async function call<T>(
  fn: () => Promise<{ status: number; json: any }>,
  shape: (json: any) => T,
  demo: () => T,
): Promise<ApiResult<T>> {
  if (demoEnabled()) {
    return { ok: true, status: 200, data: demo(), message: "demo mode (CW_DEMO=1)", upstream: "demo" };
  }
  try {
    const res = await fn();
    const { status, json } = res;
    const tried: string[] = (res as any).tried ?? [];
    if (json && status >= 200 && status < 400) {
      return { ok: true, status, data: shape(json), upstream: "live" };
    }
    const said =
      json?.message ?? json?.responseMessage ?? json?.error ?? (status ? `HTTP ${status}` : "no answer from the service");
    return {
      ok: false,
      status,
      data: emptyOf(demo),
      message: said,
      upstream: "live",
      code: status === 401 ? "NOT_AUTHORISED" : status === 0 ? "NETWORK" : `HTTP_${status}`,
      raw: {
        responseCode: json?.responseCode != null ? String(json.responseCode) : undefined,
        message: json?.responseMessage ?? json?.message,
      },
      body: tried.length ? `asked: ${tried.join(" , ")}` : undefined,
    } as ApiResult<T>;
  } catch (e: any) {
    return {
      ok: false,
      status: 0,
      data: emptyOf(demo),
      message: e?.message ?? "network error",
      code: e?.code ?? "NETWORK",
      upstream: "live",
    };
  }
}

/**
 * Empty value of the same shape, so a failed call hands the UI nothing to show.
 * Arrays become [], paged objects lose their items, and a single object (a
 * stream, a lecture) becomes undefined — a failure must never put a placeholder
 * stream on screen.
 */
function emptyOf<T>(demo: () => T): T {
  try {
    const v = demo();
    if (Array.isArray(v)) return [] as unknown as T;
    if (v && typeof v === "object") {
      const obj = v as any;
      if (Array.isArray(obj.items)) return { ...obj, items: [], hasMore: false };
      return undefined as unknown as T;
    }
    return v;
  } catch {
    return undefined as unknown as T;
  }
}

/* ── 5. batches feed ─────────────────────────────────────────────────────── */
export async function listBatches(page = 1, limit = 20, ctx: CallContext = {}): Promise<ApiResult<Paged<Batch>>> {
  const { config, headers } = await ctxHeaders(ctx);
  const demo = (): Paged<Batch> => {
    const start = (page - 1) * limit;
    return {
      items: BATCHES.slice(start, start + limit),
      page,
      limit,
      hasMore: start + limit < BATCHES.length,
    };
  };
  return call(
    () => signedFetch(contentUrl(config, "/batches"), { headers, query: { page, limit } }),
    (json) => {
      const arr: Batch[] = json?.data ?? [];
      return { items: arr, page, limit, hasMore: arr.length >= limit };
    },
    demo,
  );
}

/* ── 6. search (min 3 chars, like C0270) ─────────────────────────────────── */
export async function searchBatches(q: string, ctx: CallContext = {}): Promise<ApiResult<Batch[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  const term = q.trim().toLowerCase();
  const demo = () =>
    term.length < 3
      ? []
      : BATCHES.filter(
          (b) =>
            b.batchName.toLowerCase().includes(term) ||
            String(b.instructorName ?? "").toLowerCase().includes(term) ||
            String(b.id).includes(term),
        );
  return call(
    () => signedFetch(contentUrl(config, "/batches/search"), { headers, query: { search: q.trim() } }),
    (json) => (json?.data ?? []) as Batch[],
    demo,
  );
}

export async function getBatch(id: string, ctx: CallContext = {}): Promise<ApiResult<Batch | null>> {
  const demo = () => BATCHES.find((b) => String(b.id) === id) ?? null;
  const list = await listBatches(1, 100, ctx);
  const found = list.data?.items?.find((b) => String(b.id) === id) ?? null;
  return { ...list, data: found ?? (demoEnabled() ? demo() : null) };
}

/* ── 7. subjects ─────────────────────────────────────────────────────────── */
export async function listSubjects(
  batchId: string,
  ctx: CallContext = {},
  paid = false,
): Promise<ApiResult<Subject[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  const batch = BATCHES.find((b) => String(b.id) === batchId) ?? BATCHES[0];
  return call(
    () =>
      tryContent(config, `/batch-subject/${batchId}`, paid, (url) =>
        signedFetch(url, { headers, query: { type: "class", tab: "class" } }),
      ),
    (json) => pickList(json, ["subjectList", "subjects", "subject_list"]) as unknown as Subject[],
    () => subjectsFor(batch),
  );
}

/* ── 8. chapters ─────────────────────────────────────────────────────────── */
export async function listChapters(
  batchId: string,
  subjectId: string,
  ctx: CallContext = {},
  paid = false,
): Promise<ApiResult<Chapter[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  return call(
    () =>
      tryContent(config, `/batch-chapter/${batchId}`, paid, (url) =>
        signedFetch(url, { headers, query: { type: "class", subjectId } }),
      ),
    (json) => pickList(json, ["chapterList", "chapters", "chapter_list"]) as unknown as Chapter[],
    () => chaptersFor(batchId, subjectId),
  );
}

/* ── 9 + 10. topics and the class list for a chapter ─────────────────────── */
export async function listTopics(
  batchId: string,
  kind: "class" | "notes" | "dpp",
  ctx: CallContext = {},
  paid = false,
  subjectId = "",
  chapterId = "",
): Promise<ApiResult<Topic[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  return call(
    () =>
      tryContent(config, `/batch-topic/${batchId}`, paid, (url) =>
        signedFetch(url, {
          headers,
          query: {
            type: kind,
            ...(subjectId ? { subjectId } : {}),
            ...(chapterId ? { chapterId } : {}),
          },
        }),
      ),
    (json) =>
      pickList(json, ["batch_topic", "batchTopic", "topics", "topicList", "topic_list"]).map(
        (t) => ({ ...t, id: String((t as any).id ?? (t as any).topicId ?? (t as any)._id ?? "") }),
      ) as unknown as Topic[],
    () => topicsFor(kind, batchId),
  );
}

/**
 * Classes for a subject / chapter.
 *
 * The service exposes a real class list per batch:
 *
 *   GET {apiHost}{apiRoutes}/class-list/{batchId}?subjectId=&chapterId=&pToken=
 *   → data.classList[]  { id, lessonName, lessonExt, posterUrl, timeDuration, isPaid, … }
 *
 * That is what the app's chapter screen shows. It is asked first, with the
 * chapter filter when a topic is selected; /batch-detail is only the fallback
 * for opening a single lesson.
 */
export async function listLectures(
  batchId: string,
  topicId: string,
  ctx: CallContext = {},
  paid = false,
  subjectId = "",
  chapterId = "",
): Promise<ApiResult<Lecture[]>> {
  const { config, headers } = await ctxHeaders(ctx);

  return call(
    async () => {
      const byChapter = await tryContent(config, `/class-list/${batchId}`, paid, (url) =>
        signedFetch(url, {
          headers,
          query: {
            ...(subjectId ? { subjectId } : {}),
            ...(chapterId ? { chapterId } : {}),
            pToken: "",
          },
        }),
      );
      let rows = pickList(byChapter.json, ["classList", "class_list", "classes"]) as any[];

      // no chapter filter: keep the rows of the selected topic when the rows
      // carry their own topic, otherwise show the whole subject
      if (rows.length) return { status: byChapter.status, json: { data: { classList: rows } } };

      // last resort — the single-lesson call with the topic in the query
      const detail = await tryContent(config, `/batch-detail/${batchId}`, paid, (url) =>
        signedFetch(url, {
          headers,
          query: {
            redirectBy: "mybatch",
            topicId,
            chapterId: chapterId || "0",
            ...(subjectId ? { subjectId } : {}),
            pToken: "",
          },
        }),
      );
      rows = pickList(detail.json, ["class_list", "classList", "classes"]) as any[];
      return { status: detail.status, json: { data: { classList: rows } } };
    },
    (json) => (json?.data?.classList ?? []) as Lecture[],
    () => lecturesFor(batchId, topicId),
  );
}

/* ── 13. notes ───────────────────────────────────────────────────────────── */
export async function listNotes(
  batchId: string,
  topicId: string,
  ctx: CallContext = {},
  paid = false,
  chapterId = "",
  kind: "notes" | "dpp" = "notes",
  subjectId = "",
): Promise<ApiResult<NoteDoc[]>> {
  const { config, headers } = await ctxHeaders(ctx);

  // The app has two shapes and both are still served:
  //   free  → {apiHost}{apiRoutes}/cw-batch-notes/{batchId}?topicId={topicId}
  //   paid  → {apiHost}{apiRoutes}/api/{ver}/batch-notes/{batchId}?topicId=…
  // Notes answer with `notesDetails`; DPP with `notesList` and
  // ?type=dpppdf&subjectId=&chapterId= (no topic).
  const fetchNotes = async (tid: string, chap: string) => {
    const base = `${config.apiHost}${config.apiRoutes}`;
    const variants: Array<{ url: string; query: Record<string, string> }> = [];
    if (kind === "dpp") {
      const q = {
        type: "dpppdf",
        ...(subjectId ? { subjectId } : {}),
        ...(chap ? { chapterId: chap } : {}),
      };
      variants.push({ url: `${base}/batch-notes/${batchId}`, query: q });
      variants.push({ url: `${base}/cw-batch-notes/${batchId}`, query: q });
    } else {
      // Notes are keyed by topic, but some builds keyed them by chapter and the
      // older ones asked the cw- route. Try what the app can send, in order.
      if (tid) {
        variants.push({ url: `${base}/cw-batch-notes/${batchId}`, query: { topicId: tid } });
        variants.push({ url: `${base}/batch-notes/${batchId}`, query: { topicId: tid } });
      }
      if (chap) {
        variants.push({
          url: `${base}/batch-notes/${batchId}`,
          query: { ...(subjectId ? { subjectId } : {}), chapterId: chap },
        });
        variants.push({
          url: `${base}/batch-notes/${batchId}`,
          query: {
            ...(tid ? { topicId: tid } : {}),
            ...(subjectId ? { subjectId } : {}),
            chapterId: chap,
            type: "png",
          },
        });
      }
    }

    // keep the best answer seen: rows beat an empty 200, and an empty 200 beats
    // an error from another shape
    let best: { status: number; json: any } | null = null;
    let last: { status: number; json: any } = { status: 0, json: null };
    for (const v of variants) {
      const res = await signedFetch(v.url, { headers, query: v.query });
      last = res;
      const ok = res.status >= 200 && res.status < 400 && res.json?.success !== false;
      if (!ok) continue;
      const rows = pickList(res.json, ["notesDetails", "notesList", "dppPdfList"]);
      if (rows.length) return res;
      if (!best) best = res;
    }
    return best ?? last;
  };

  return call(
    async () => {
      // the id this call needs is in hand
      if (kind === "notes" ? topicId : chapterId || topicId) {
        return fetchNotes(topicId, chapterId || topicId);
      }

      // no id yet: walk the level above, so the tab is populated instead of blank
      const merged: Record<string, unknown>[] = [];
      if (kind === "dpp" && subjectId) {
        const chapters = await listChapters(batchId, subjectId, ctx, paid);
        for (const ch of chapters.data ?? []) {
          const res = await fetchNotes("", String((ch as any).id ?? ""));
          merged.push(...(pickList(res.json, ["notesList", "notesDetails", "dppPdfList"]) as any[]));
        }
      } else {
        const topics = await listTopics(batchId, kind, ctx, paid, subjectId, chapterId);
        for (const t of topics.data ?? []) {
          const res = await fetchNotes(String((t as any).id ?? ""), chapterId);
          merged.push(...(pickList(res.json, ["notesDetails", "notesList", "dppPdfList"]) as any[]));
        }
      }
      return { status: 200, json: { data: { notesList: merged } } };
    },
    (json) =>
      pickList(json, [
        "notesDetails",
        "notesList",
        "dppPdfList",
        "notes",
        "documents",
        "pdfList",
      ]) as unknown as NoteDoc[],
    () => notesFor(batchId, topicId),
  );
}

/**
 * The class detail the app reads: `data.class_detail` from
 * `/class-detail/{classId}?batchId=`.
 *
 * The paid and plain prefixes do not always agree — one can answer 200 with an
 * empty body or an auth notice — so every shape is asked and the first one that
 * really carries the lesson wins. The player, the probe and the extraction
 * screen all go through this, so they can never disagree about a class again.
 */
export async function classDetail(
  classId: string,
  batchId: string,
  ctx: CallContext = {},
  paid = false,
): Promise<{
  node: Record<string, any>;
  status: number;
  message: string | null;
  tries: Array<{ url: string; status: number; ext: string | null; hasUrl: boolean }>;
}> {
  const { config, headers } = await ctxHeaders(ctx);
  const contentBase = `${config.apiHost}${config.apiRoutes}`;
  const urls = [
    `${contentBase}/class-detail/${classId}`,
    `${contentBase}/api/${config.apiVersion}/class-detail/${classId}`,
    `${contentBase}/cw-class-detail/${classId}`,
  ];
  const tries: Array<{ url: string; status: number; ext: string | null; hasUrl: boolean }> = [];
  let node: Record<string, any> = {};
  let status = 0;
  let message: string | null = null;

  for (const url of urls) {
    const r = await signedFetch(url, { headers, query: { batchId } }).catch(() => null as any);
    const found = pickObject(r?.json, ["class_detail", "classDetail", "classdetail"]) ?? {};
    tries.push({
      url,
      status: r?.status ?? 0,
      ext: found.lessonExt ?? null,
      hasUrl: Boolean(found.lessonUrl),
    });
    const hasSomething = Boolean(found.lessonUrl || found.lessonExt);
    if (hasSomething && (!node.lessonUrl && (found.lessonUrl || !node.lessonExt))) {
      node = found;
      status = r?.status ?? 0;
      message = r?.json?.responseMessage ?? r?.json?.message ?? null;
    }
    if (node.lessonUrl && node.lessonExt) break;
  }

  void paid;
  return { node, status, message, tries };
}

/* ── 14. class detail → playback ─────────────────────────────────────────── */
export async function resolvePlayback(
  lecture: Lecture,
  batchId: string,
  ctx: CallContext = {},
): Promise<ApiResult<PlaybackSource>> {
  const { config, headers } = await ctxHeaders(ctx);
  const title = String(lecture.lessonName ?? "Lecture");
  const poster = String(lecture.posterUrl ?? "");

  const videoId = String(lecture.id ?? "");
  const usesPaid = String(lecture.isPaid ?? "0") !== "0";

  const demoSource = (): PlaybackSource => ({
    kind: "hls",
    url: DEMO_STREAMS.hls.url,
    mimeType: "application/x-mpegURL",
    downloadUrl: DEMO_STREAMS.file.url,
    title: `${title} · demo`,
    poster,
  });

  return call(
    async () => {
      // step 1 — the class detail, through the one shared reader
      const lectureChapterId = String((lecture as any).chapterId ?? "");
      const resolved = await classDetail(videoId, batchId, ctx, usesPaid);
      let detail: { status: number; json: any } = { status: resolved.status, json: null };
      let detailNode: Record<string, any> = resolved.node;
      const detailTries = resolved.tries;

      // still nothing usable → /batch-detail with the video id
      if (!detailNode.lessonUrl && !detailNode.lessonExt) {
        const bd = await tryContent(config, `/batch-detail/${batchId}`, usesPaid, (url) =>
          signedFetch(url, {
            headers,
            query: { redirectBy: "mybatch", videoId, chapterId: lectureChapterId || "0", pToken: "" },
          }),
        );
        detail = bd;
        detailNode =
          pickObject(bd.json, ["class_detail", "classDetail", "classdetail"]) ??
          (pickList(bd.json, ["class_list", "classList", "classes"]) as any[]).find(
            (r) => String(r?.id ?? "") === videoId,
          ) ??
          detailNode;
      }

      // and only as a last resort the class-list row (it often ships lessonUrl=""
      // and only the format, which is not enough to play)
      if (!detailNode.lessonUrl) {
        const list = await tryContent(config, `/class-list/${batchId}`, usesPaid, (url) =>
          signedFetch(url, {
            headers,
            query: {
              ...((lecture as any).subjectId ? { subjectId: String((lecture as any).subjectId) } : {}),
              ...(lectureChapterId && lectureChapterId !== "0" ? { chapterId: lectureChapterId } : {}),
              pToken: "",
            },
          }),
        );
        const row = (pickList(list.json, ["classList", "classes"]) as any[]).find(
          (r) => String(r?.id ?? "") === videoId,
        );
        if (row && (row.lessonUrl || !detailNode.lessonExt)) detailNode = row;
      }

      const lessonExt: string = detailNode.lessonExt || String(lecture.lessonExt ?? "vdocrypt");
      // The app hands the DRM call `class_detail.lessonUrl` and nothing else — a
      // different field (an id, a url) makes the service answer 500.
      const lessonUrl: string = String(detailNode.lessonUrl || (lecture as any).lessonUrl || "");

      // YouTube-hosted lesson
      if (lessonExt === "youtube") {
        const id = String(lessonUrl).split("/").filter(Boolean).pop() ?? lessonUrl;
        return {
          status: 200,
          json: {
            data: {
              link: id ? `https://www.youtube.com/embed/${id}` : "",
              ext: "youtube",
              lessonExt,
              resolved: Boolean(id),
              detailStatus: detail.status,
              detailTries,
              detailMessage: detail.json?.responseMessage ?? detail.json?.message ?? null,
              message: id ? undefined : "No lesson id came back for this class.",
            },
          },
        };
      }

      // vdocrypt → POST /getVideoDetailsDrm { flag:"1", name: lessonUrl }
      // The service reports on this endpoint in the body as often as in the HTTP
      // status, so read data.link and treat a non-2xx / success:false as the
      // reason the link was not issued.
      const base = `${config.apiHost}${config.apiRoutes}`;
      const drmRoutes = [
        `${base}/getVideoDetailsDrm`,
        `${base}/cw-getVideoDetailsDrm`,
        `${base}/api/${config.apiVersion}/getVideoDetailsDrm`,
      ];
      let drm: { status: number; json: any } = { status: 0, json: null };
      const drmTries: Array<{ url: string; status: number; message: string | null }> = [];
      // some accounts are refused while an empty X-Auth-Key rides along, so a
      // retry without that header is tried too before giving up
      // the app sends its android_id as x-Client-Id; a fixed label is rejected by
      // some endpoints, so a stable 16-hex id derived from the token is tried too
      const deviceId = createHash("md5")
        .update(`cwsession:${videoId}`)
        .digest("hex")
        .slice(0, 16);
      const withDevice = { ...headers, "x-Client-Id": deviceId };
      const withoutKey = Object.fromEntries(
        Object.entries(headers).filter(([k]) => k.toLowerCase() !== "x-auth-key"),
      );
      const attempts: Array<{ url: string; headers: Record<string, string>; label: string }> = [];
      for (const u of drmRoutes) {
        attempts.push({ url: u, headers, label: "" });
        attempts.push({ url: u, headers: withoutKey, label: " (no auth key)" });
        attempts.push({ url: u, headers: withDevice, label: " (device id)" });
      }
      for (const a of attempts) {
        const r = await signedFetch(a.url, {
          method: "POST",
          headers: a.headers,
          body: { flag: "1", name: lessonUrl },
        });
        drmTries.push({
          url: a.url + a.label,
          status: r.status,
          message: r.json?.message ?? r.json?.responseMessage ?? null,
        });
        if (r.json?.data?.link || r.json?.data?.class_url) {
          drm = r;
          break;
        }
        drm = r;
      }
      const drmOk =
        drm.status >= 200 && drm.status < 400 && drm.json?.success !== false &&
        (drm.json?.status == null || Number(drm.json.status) < 400);
      const link: string = String((drmOk && (drm.json?.data?.link ?? drm.json?.data?.class_url)) || "");
      const clearkeys: string = drmOk ? String(drm.json?.data?.clearkeys ?? "") : "";
      const drmMessage = drmOk
        ? null
        : drm.json?.message ??
          drm.json?.responseMessage ??
          (drm.status && (drm.status < 200 || drm.status >= 400) ? `DRM call answered ${drm.status}` : null);
      return {
        status: 200,
        json: {
          data: {
            link,
            clearkeys,
            ext: link.includes(".m3u8") ? "hls" : "dash",
            message: drmMessage,
            drmStatus: drm.status,
            drmTries,
            lessonExt,
            lessonUrlSent: lessonUrl,
            resolved: Boolean(link),
          },
        },
      };
    },
    (json) => {
      const d = json?.data ?? {};
      const url = String(d.link ?? "");
      if (!url && d.ext !== "youtube") {
        // the service answered, it just has no stream for this class yet — that
        // is not a network failure and must not be labelled as one
        const err: any = new Error(
          `The service answered for this class but issued no stream link (format: ${
            d.lessonExt ?? "unknown"
          }${d.detailStatus ? `, detail ${d.detailStatus}` : ""}). ` +
            (d.message || d.detailMessage
              ? `It said: ${d.message || d.detailMessage}. `
              : "") +
            (d.lessonUrlSent ? `Sent: ${String(d.lessonUrlSent).slice(0, 60)}. ` : "") +
            "Nothing to play for this class yet.",
        );
        err.code = "NO_LINK";
        throw err;
      }
      const ext = d.ext ?? (url.includes(".m3u8") ? "hls" : "dash");
      const youtube = ext === "youtube";
      return {
        kind: youtube ? "youtube" : ext === "hls" ? "hls" : "dash",
        url,
        // an embed frame is not a stream and not a file — nothing to key or fetch
        clearKeys: youtube ? undefined : d.clearkeys || undefined,
        licenseUrl: youtube ? undefined : d.clearkeys ? undefined : url || undefined,
        mimeType: youtube
          ? "text/html"
          : ext === "hls"
            ? "application/x-mpegURL"
            : "application/dash+xml",
        downloadUrl: youtube ? undefined : url || undefined,
        title,
        poster,
      } satisfies PlaybackSource;
    },
    demoSource,
  );
}

/* ── auth ────────────────────────────────────────────────────────────────── */
export interface SessionResult {
  token: string;
  /** the mobile number / account the session belongs to */
  user?: string;
}

/** Strip spaces, dashes and a leading +91 to leave the bare 10-digit number. */
export function normaliseNumber(input: string) {
  const digits = String(input ?? "").replace(/\D/g, "");
  if (digits.length > 10 && digits.startsWith("91")) return digits.slice(-10);
  if (digits.length > 10) return digits.slice(-10);
  return digits;
}

/**
 * Number + password sign-in — the same call the mobile app makes, with the same
 * field names and the same signed headers.
 *
 *   POST {apiHost}{apiRoutes}/login-other
 *   { email, number, userid, password, webLogin: true,
 *     deviceIMEI, deviceType, deviceModel, deviceVersion, deviceToken }
 *
 * Upstream answers with `{ data: { token } }`; a rejection carries
 * `responseMessage` (or `message`), which is what the user is shown.
 */
export async function loginWithPassword(
  number: string,
  password: string,
  ctx: CallContext = {},
): Promise<ApiResult<SessionResult>> {
  const account = normaliseNumber(number);
  const { config, headers } = await ctxHeaders(ctx);

  if (account.length < 10) {
    return {
      ok: false,
      status: 400,
      data: { token: "", user: account },
      message: "Enter your number without +91 (10 digits).",
      upstream: "live",
    };
  }

  // Two shapes, exactly as the app picks between them:
  //   webLogin on  → apiHost + apiRoutes + "/login-other",  body {userid, password}
  //   webLogin off → apiHost + "/api/" + apiVersion + "/login-other",
  //                  body {email, password, deviceIMEI, …}
  // The remote config reports webLogin = true, so the first shape is the one the
  // service accepts.
  const payload = config.webLogin
    ? { userid: account, password }
    : {
        email: account,
        password,
        deviceIMEI: ctx.clientId ?? "cwbyifallertzia",
        deviceType: "android",
        deviceModel: "web",
        deviceVersion: "1",
        deviceToken: ctx.clientId ?? "cwbyifallertzia",
      };

  const url = config.webLogin
    ? `${config.apiHost}${config.apiRoutes}/login-other`
    : `${config.apiHost}/api/${config.apiVersion}/login-other`;

  try {
    const res = await signedFetch(url, { method: "POST", headers, body: payload });
    const json = res.json;
    const data = json?.data;
    // the service may hand back "<token><tag>"; requests need the bare token
    const token = cleanToken(data?.token ?? json?.token ?? "");
    const user = data?.number ?? data?.email ?? data?.userid ?? account;
    if (token) {
      return { ok: true, status: res.status, data: { token, user }, upstream: "live" };
    }
    return {
      ok: false,
      status: res.status >= 400 ? res.status : 401,
      data: { token: "", user: account },
      message:
        json?.responseMessage ||
        json?.message ||
        json?.error ||
        `Sign-in was rejected (${res.status}).`,
      upstream: "live",
      raw: {
        responseCode: json?.responseCode != null ? String(json.responseCode) : undefined,
        message: json?.responseMessage ?? json?.message,
      },
      body: res.text?.slice(0, 400),
    } as any;
  } catch (e: any) {
    return {
      ok: false,
      status: 0,
      data: { token: "", user: account },
      message: e?.message ?? "network error",
      upstream: "live",
    };
  }
}

/** Validate an existing token. */
export async function loginWithToken(token: string, ctx: CallContext = {}): Promise<ApiResult<SessionResult>> {
  const { config, headers } = await ctxHeaders({ ...ctx, token });
  return call(
    () => signedFetch(contentUrl(config, "/login-token"), { headers }),
    (json) => ({ token: json?.data?.token ?? token, user: json?.data?.number ?? json?.data?.email }),
    () => ({ token }),
  );
}

export async function verifyAuthKey(authKey: string, ctx: CallContext = {}): Promise<ApiResult<{ valid: boolean }>> {
  const { config, headers } = await ctxHeaders({ ...ctx, authKey });
  return call(
    () => signedFetch(`${config.apiHost}${config.genRoutes}/verify`, { headers }),
    (json) => ({ valid: Boolean(json?.success ?? true) }),
    () => ({ valid: authKey.trim().length === 16 }),
  );
}

export { resolveConfig };
