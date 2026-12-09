/**
 * Data layer: one function per upstream endpoint of
 * docs/APP-REVERSE-ENGINEERING.md §4. Each falls back to the demo provider when
 * the upstream is unreachable or CW_LIVE is off, so the UI never breaks.
 */
import { resolveConfig, liveEnabled } from "./config";
import {
  BATCHES,
  chaptersFor,
  lecturesFor,
  notesFor,
  subjectsFor,
  topicsFor,
  DEMO_STREAMS,
} from "./demo-data";
import { buildHeaders, signedFetch, BRIGHTCOVE_ACCOUNT } from "./upstream";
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
  clientId?: string;
  token?: string;
  authKey?: string;
}

const ctxHeaders = async (ctx: CallContext) => {
  const { config } = await resolveConfig();
  return {
    config,
    headers: await buildHeaders({
      clientId: ctx.clientId ?? "cw-web",
      token: ctx.token,
      appVer: config.appVer,
      cwkey: config.cwkey,
      authKey: ctx.authKey,
      secret: config.secret,
    }),
  };
};

/** content route: free uses short form, paid adds `/api/{apiVersion}` (see §4) */
function contentUrl(config: { apiHost: string; apiRoutes: string; apiVersion: string }, route: string, paid = false) {
  const base = `${config.apiHost}${config.apiRoutes}`;
  return paid ? `${base}/api/${config.apiVersion}${route}` : `${base}${route}`;
}

async function call<T>(
  fn: () => Promise<{ status: number; json: any }>,
  shape: (json: any) => T,
  demo: () => T,
): Promise<ApiResult<T>> {
  if (!liveEnabled()) {
    return { ok: true, status: 200, data: demo(), message: "demo", upstream: "demo" };
  }
  try {
    const { status, json } = await fn();
    if (json && status >= 200 && status < 400) {
      return { ok: true, status, data: shape(json), upstream: "live" };
    }
    // upstream answered but not usable → demo, but surface the message
    return {
      ok: false,
      status,
      data: demo(),
      message: json?.message ?? `upstream ${status}`,
      upstream: "demo",
    };
  } catch (e: any) {
    return { ok: false, status: 0, data: demo(), message: e?.message ?? "network", upstream: "demo" };
  }
}

/* ── 5. batches feed ─────────────────────────────────────────────────────── */
export async function listBatches(page = 1, limit = 20, ctx: CallContext = {}): Promise<ApiResult<Paged<Batch>>> {
  const { config, headers } = await ctxHeaders(ctx);
  const demo = (): Paged<Batch> => {
    const start = (page - 1) * limit;
    const items = BATCHES.slice(start, start + limit);
    return { items, page, limit, hasMore: start + limit < BATCHES.length };
  };
  return call(
    () =>
      signedFetch(contentUrl(config, "/batches"), {
        headers,
        query: { page, limit },
      }),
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
    () =>
      signedFetch(contentUrl(config, "/batches/search"), {
        headers,
        query: { search: q.trim() },
      }),
    (json) => (json?.data ?? []) as Batch[],
    demo,
  );
}

export async function getBatch(id: string, ctx: CallContext = {}): Promise<ApiResult<Batch | null>> {
  const demo = () => BATCHES.find((b) => String(b.id) === id) ?? null;
  const list = await listBatches(1, 100, ctx);
  return { ...list, data: demo() ?? (list.data.items.find((b) => String(b.id) === id) ?? null) };
}

/* ── 7. subjects ─────────────────────────────────────────────────────────── */
export async function listSubjects(batchId: string, ctx: CallContext = {}): Promise<ApiResult<Subject[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  const batch = BATCHES.find((b) => String(b.id) === batchId) ?? BATCHES[0];
  const paid = String(batch.isPaid) !== "0";
  return call(
    () =>
      signedFetch(contentUrl(config, `/batch-subject/${batchId}`, paid), {
        headers,
        query: { type: "class", tab: "class" },
      }),
    (json) => (json?.data?.subjectList ?? []) as Subject[],
    () => subjectsFor(batch),
  );
}

/* ── 8. chapters ─────────────────────────────────────────────────────────── */
export async function listChapters(batchId: string, subjectId: string, ctx: CallContext = {}): Promise<ApiResult<Chapter[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  const batch = BATCHES.find((b) => String(b.id) === batchId) ?? BATCHES[0];
  const paid = String(batch.isPaid) !== "0";
  return call(
    () =>
      signedFetch(contentUrl(config, `/batch-chapter/${batchId}`, paid), {
        headers,
        query: { type: "class", subjectId },
      }),
    (json) => (json?.data?.chapterList ?? []) as Chapter[],
    () => chaptersFor(batchId, subjectId),
  );
}

/* ── 9 + 10. topics → classes ────────────────────────────────────────────── */
export async function listTopics(
  batchId: string,
  kind: "class" | "notes" | "dpp",
  ctx: CallContext = {},
): Promise<ApiResult<Topic[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  return call(
    () => signedFetch(contentUrl(config, `/batch-topic/${batchId}`), { headers, query: { type: kind } }),
    (json) => (json?.data?.batch_topic ?? []) as Topic[],
    () => topicsFor(kind, batchId),
  );
}

export async function listLectures(
  batchId: string,
  topicId: string,
  ctx: CallContext = {},
): Promise<ApiResult<Lecture[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  const batch = BATCHES.find((b) => String(b.id) === batchId) ?? BATCHES[0];
  const paid = String(batch.isPaid) !== "0";
  return call(
    () =>
      signedFetch(contentUrl(config, `/batch-detail/${batchId}`, paid), {
        headers,
        query: { redirectBy: "mybatch", topicId, pToken: "", chapterId: "0" },
      }),
    (json) => (json?.data?.class_list?.classes ?? []) as Lecture[],
    () => lecturesFor(batchId, topicId),
  );
}

/* ── 13. notes ───────────────────────────────────────────────────────────── */
export async function listNotes(
  batchId: string,
  topicId: string,
  ctx: CallContext = {},
): Promise<ApiResult<NoteDoc[]>> {
  const { config, headers } = await ctxHeaders(ctx);
  const batch = BATCHES.find((b) => String(b.id) === batchId) ?? BATCHES[0];
  const paid = String(batch.isPaid) !== "0";
  return call(
    () => signedFetch(contentUrl(config, `/batch-notes/${batchId}`, paid), { headers, query: { topicId } }),
    (json) => (json?.data?.notesDetails ?? []) as NoteDoc[],
    () => notesFor(batchId, topicId),
  );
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

  const demoSource = (): PlaybackSource => {
    const hls = DEMO_STREAMS.hls;
    return {
      kind: "hls",
      url: hls.url,
      mimeType: "application/x-mpegURL",
      downloadUrl: DEMO_STREAMS.file.url,
      title: `${title} · demo`,
      poster,
    };
  };

  const res = await call(
    async () => {
      // step 1: class-detail (APK: /cw-batch-detail/{batch}?videoId= or /class-detail/{vid})
      const paidBatch = false;
      const detail = await signedFetch(
        contentUrl(config, `/class-detail/${lecture.id}`, paidBatch),
        { headers, query: { videoId: String(lecture.id) } },
      );
      const ext = detail.json?.data?.class_detail?.lessonExt ?? lecture.lessonExt ?? "vdocrypt";
      const lessonUrl = detail.json?.data?.class_detail?.lessonUrl ?? "";
      // step 2: youtube
      if (ext === "youtube") {
        const id = String(lessonUrl).split("/").pop() ?? "";
        return {
          status: 200,
          json: { data: { link: `https://www.youtube.com/embed/${id}`, ext: "youtube" } },
        };
      }
      // step 2b: brightcove
      if (ext === "brightcove") {
        const tok = await signedFetch(contentUrl(config, "/livestreamToken"), {
          headers,
          query: { type: "brightcove", vid: String(lecture.id), module: "batch" },
        });
        const token = tok.json?.data?.token ?? "";
        return {
          status: 200,
          json: {
            data: {
              link: `https://edge.api.brightcove.com/playback/v1/accounts/${BRIGHTCOVE_ACCOUNT}/videos/${lecture.id}/master.m3u8?bcov_auth=${token}`,
              ext: "hls",
            },
          },
        };
      }
      // step 2c: vdocrypt → POST /getVideoDetailsDrm  { flag:"1", name: lessonUrl }
      const drm = await signedFetch(contentUrl(config, "/getVideoDetailsDrm"), {
        method: "POST",
        headers,
        body: { flag: "1", name: lessonUrl },
      });
      return {
        status: 200,
        json: {
          data: {
            link: drm.json?.data?.link ?? "",
            clearkeys: drm.json?.data?.clearkeys ?? "",
            ext: String(drm.json?.data?.link ?? "").includes(".m3u8") ? "hls" : "dash",
          },
        },
      };
    },
    (json) => {
      const d = json?.data ?? {};
      const url = String(d.link ?? "");
      const ext = d.ext ?? (url.includes(".m3u8") ? "hls" : "dash");
      return {
        kind: ext === "youtube" ? "youtube" : ext === "hls" ? "hls" : "dash",
        url,
        clearKeys: d.clearkeys || undefined,
        licenseUrl: d.clearkeys ? undefined : url,
        mimeType: ext === "hls" ? "application/x-mpegURL" : "application/dash+xml",
        downloadUrl: url || undefined,
        title,
        poster,
      } satisfies PlaybackSource;
    },
    demoSource,
  );
  if (!res.data.url) return { ...res, data: demoSource(), ok: false };
  return res;
}

/* ── auth ────────────────────────────────────────────────────────────────── */
export async function loginWithToken(token: string, ctx: CallContext = {}): Promise<ApiResult<{ token: string }>> {
  const { config, headers } = await ctxHeaders({ ...ctx, token });
  return call(
    () => signedFetch(contentUrl(config, "/login-token"), { headers }),
    (json) => ({ token: json?.data?.token ?? token }),
    () => ({ token }),
  );
}

export async function verifyAuthKey(authKey: string, ctx: CallContext = {}): Promise<ApiResult<{ valid: boolean }>> {
  const { config, headers } = await ctxHeaders({ ...ctx, authKey });
  const validShape = (key: string) => ({ valid: key.trim().length === 16 });
  return call(
    () => signedFetch(`${config.apiHost}${config.genRoutes}/verify`, { headers }),
    (json) => ({ valid: Boolean(json?.success ?? true) }),
    () => validShape(authKey),
  );
}

export { resolveConfig };
