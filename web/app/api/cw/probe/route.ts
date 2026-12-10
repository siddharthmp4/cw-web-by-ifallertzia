/**
 * Shows what the service actually answers for a batch, so a screen that comes
 * back empty can be diagnosed from the deployment instead of guessed at.
 *
 *   /api/cw/probe?batchId=…&subjectId=…&chapterId=…&topicId=…
 *
 * For every request it reports the URL, status, whether it parsed, the keys it
 * found, and how many rows the list-picker recovered. Truncated responses are
 * cut to keep the answer readable.
 */
import { resolveConfig } from "@/lib/config";
import { buildHeaders, signedFetch, cleanToken, tokenLooksTagged } from "@/lib/api-client";
import { pickList, classDetail } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export const maxDuration = 60;

const trim = (v: any, depth = 0): any => {
  if (depth > 3) return "…";
  if (Array.isArray(v)) return v.slice(0, 2).map((x) => trim(x, depth + 1));
  if (v && typeof v === "object") {
    const out: any = {};
    for (const [k, val] of Object.entries(v).slice(0, 25)) out[k] = trim(val, depth + 1);
    return out;
  }
  if (typeof v === "string" && v.length > 120) return `${v.slice(0, 120)}…`;
  return v;
};

export async function GET(req: Request) {
  const sp = new URL(req.url).searchParams;
  const batchId = sp.get("batchId") ?? "";
  if (!batchId) return json({ ok: false, message: "batchId is required" }, 400);

  let chapterId = sp.get("chapterId") ?? "";
  let subjectId = sp.get("subjectId") ?? "";
  let topicId = sp.get("topicId") ?? "";

  const ctx = await sessionCtx();
  const { config } = await resolveConfig();
  const headers = await buildHeaders({
    clientId: ctx.clientId || "cwbyifallertzia",
    token: ctx.token,
    appVer: config.appVer,
    cwkey: config.cwkey,
    authKey: ctx.authKey,
    secret: config.secret,
  });

  const base = `${config.apiHost}${config.apiRoutes}`;
  const clientLikeDeviceId = "a1b2c3d4e5f60718";

  // Walk the chain automatically so the probe works from a batch id alone:
  // first subject → first chapter → first topic.
  const call = (url: string, query?: Record<string, string>) =>
    signedFetch(url, { headers, query }).catch(() => ({ status: 0, json: null, text: "" }));

  if (!subjectId) {
    const r = await call(`${base}/batch-subject/${batchId}`, { type: "class", tab: "class" });
    const first: any = pickList(r.json, ["subjectList", "subjects"])[0];
    if (first?.id != null) subjectId = String(first.id);
  }
  if (!chapterId && subjectId) {
    const r = await call(`${base}/batch-chapter/${batchId}`, { type: "class", subjectId });
    const first: any = pickList(r.json, ["chapterList", "chapters"])[0];
    if (first?.id != null) chapterId = String(first.id);
  }
  if (!topicId && subjectId && chapterId) {
    const r = await call(`${base}/batch-topic/${batchId}`, { type: "class", subjectId, chapterId } as any);
    const first: any = pickList(r.json, ["batch_topic", "topics"])[0];
    if (first?.id != null) topicId = String(first.id);
  }
  const calls: Array<{ label: string; url: string; query?: Record<string, string>; keys: string[] }> = [
    { label: "subjects", url: `${base}/batch-subject/${batchId}`, query: { type: "class", tab: "class" }, keys: ["subjectList", "subjects"] },
    { label: "chapters", url: `${base}/batch-chapter/${batchId}`, query: { type: "class", subjectId }, keys: ["chapterList", "chapters"] },
    {
      label: "topics(class)",
      url: `${base}/batch-topic/${batchId}`,
      query: { type: "class", ...(subjectId ? { subjectId } : {}), ...(chapterId ? { chapterId } : {}) },
      keys: ["batch_topic", "topics"],
    },
    { label: "classes(topic)", url: `${base}/batch-detail/${batchId}`, query: { redirectBy: "mybatch", topicId, chapterId: chapterId || "0", pToken: "" }, keys: ["class_list", "classes"] },
    { label: "class-list", url: `${base}/class-list/${batchId}`, query: { subjectId, chapterId, pToken: "" }, keys: ["classList", "classes"] },
    { label: "notes(cw)", url: `${base}/cw-batch-notes/${batchId}`, query: topicId ? { topicId } : { chapterId }, keys: ["notesDetails", "notesList"] },
    {
      label: "notes(plain,topic)",
      url: `${base}/batch-notes/${batchId}`,
      query: topicId ? { topicId } : { chapterId },
      keys: ["notesDetails", "notesList"],
    },
    {
      label: "notes(plain,subject+chapter)",
      url: `${base}/batch-notes/${batchId}`,
      query: { ...(subjectId ? { subjectId } : {}), ...(chapterId ? { chapterId } : {}) },
      keys: ["notesDetails", "notesList"],
    },
    {
      label: "notes(plain,png)",
      url: `${base}/batch-notes/${batchId}`,
      query: { ...(topicId ? { topicId } : {}), ...(subjectId ? { subjectId } : {}), ...(chapterId ? { chapterId } : {}), type: "png" },
      keys: ["notesDetails", "notesList"],
    },
    { label: "dpp", url: `${base}/batch-notes/${batchId}`, query: { type: "dpppdf", subjectId, chapterId }, keys: ["notesList", "dppPdfList"] },
  ];

  const results = [];
  for (const c of calls) {
    const res = await signedFetch(c.url, { headers, query: c.query }).catch((e: any) => ({
      status: 0,
      json: null,
      text: String(e?.message ?? e),
    }));
    const json2 = res.json;
    results.push({
      label: c.label,
      url: c.url,
      query: c.query,
      status: res.status,
      success: (json2 as any)?.success ?? null,
      responseCode: (json2 as any)?.responseCode ?? null,
      message: (json2 as any)?.responseMessage ?? (json2 as any)?.message ?? null,
      dataKeys: json2 && typeof json2 === "object" && json2.data && typeof json2.data === "object"
        ? Object.keys(json2.data)
        : null,
      rows: json2 ? pickList(json2, c.keys).length : 0,
      sample: json2 ? trim(json2.data ?? json2) : String((res as any).text ?? "").slice(0, 200),
    });
  }

  // one class through the same reader the player uses
  const firstClass = pickList(
    (results.find((r) => r.label === "class-list") as any)?.sample ?? {},
    ["classList", "classes"],
  )[0] as any;
  let playback: Record<string, unknown> | null = null;
  if (firstClass?.id) {
    const resolved = await classDetail(String(firstClass.id), batchId, ctx);
    const node = resolved.node;
    playback = {
      url: resolved.tries[0]?.url ?? null,
      status: resolved.status,
      lessonExt: node.lessonExt ?? null,
      lessonUrl: node.lessonUrl ? String(node.lessonUrl).slice(0, 200) : null,
      playable: Boolean(node.lessonUrl),
      message: resolved.message,
      tries: resolved.tries.map((t) => ({ url: t.url.replace(config.apiHost, ""), status: t.status, ext: t.ext, hasUrl: t.hasUrl })),
    };

    // vdocrypt lessons only become playable after the DRM step. Report it here
    // so "no video" can be told apart from "the stream link was not issued".
    if (node?.lessonExt === "vdocrypt" && node?.lessonUrl) {
      const drm = await signedFetch(`${config.apiHost}${config.apiRoutes}/getVideoDetailsDrm`, {
        method: "POST",
        headers,
        body: { flag: "1", name: node.lessonUrl },
      }).catch(() => null as any);
      const d = drm?.json?.data ?? {};
      (playback as any).drm = {
        sent: String(node.lessonUrl).slice(0, 80),
        variants: (await Promise.all(
          [
            { route: "(plain)", url: `${config.apiHost}${config.apiRoutes}/getVideoDetailsDrm`, headers },
            {
              route: "/api/" + config.apiVersion,
              url: `${config.apiHost}${config.apiRoutes}/api/${config.apiVersion}/getVideoDetailsDrm`,
              headers,
            },
            {
              route: "no-x-auth-key",
              url: `${config.apiHost}${config.apiRoutes}/getVideoDetailsDrm`,
              headers: Object.fromEntries(
                Object.entries(headers).filter(([k]) => k.toLowerCase() !== "x-auth-key"),
              ),
            },
            {
              route: "device-id",
              url: `${config.apiHost}${config.apiRoutes}/getVideoDetailsDrm`,
              headers: {
                ...Object.fromEntries(
                  Object.entries(headers).filter(([k]) => k.toLowerCase() !== "x-auth-key"),
                ),
                "x-Client-Id": clientLikeDeviceId,
              },
            },
            {
              route: "cw-",
              url: `${config.apiHost}${config.apiRoutes}/cw-getVideoDetailsDrm`,
              headers,
            },
          ].map(async (v) => {
            const r = await signedFetch(v.url, {
              method: "POST",
              headers: v.headers,
              body: { flag: "1", name: node.lessonUrl },
            }).catch(() => null as any);
            return {
              route: v.route,
              status: r?.status ?? 0,
              success: r?.json?.success ?? null,
              hasLink: Boolean(r?.json?.data?.link),
              message: r?.json?.message ?? r?.json?.responseMessage ?? null,
            };
          }),
        )),
        status: drm?.status ?? 0,
        success: drm?.json?.success ?? null,
        bodyStatus: drm?.json?.status ?? null,
        link: d.link ? String(d.link).slice(0, 160) : null,
        hasClearKeys: Boolean(d.clearkeys),
        message: drm?.json?.message ?? drm?.json?.responseMessage ?? null,
        keys: drm?.json ? Object.keys(drm.json).slice(0, 8) : null,
      };
    }
  }

  return json({
    ok: results.some((r) => r.rows > 0),
    playback,
    signedIn: Boolean(ctx.token),
    token: ctx.token
      ? {
          length: cleanToken(ctx.token).length,
          wasTagged: tokenLooksTagged(ctx.token),
          looksLikeJwt: cleanToken(ctx.token).split(".").length === 3,
          head: `${cleanToken(ctx.token).slice(0, 8)}…`,
        }
      : null,
    apiRoutes: config.apiRoutes,
    apiVersion: config.apiVersion,
    params: { batchId, subjectId, chapterId, topicId },
    results,
    note: "rows = how many items the list-picker recovered. If a row shows status 200 with rows 0, open its sample to see the payload the service sent.",
  });
}
