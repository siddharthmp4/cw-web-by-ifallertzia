import { listBatches, resolvePlayback } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

/**
 * Resolves a lecture to a playback source. The lecture JSON is passed as base64
 * in `?l=` so the opaque upstream row (with fields the app needs verbatim) is
 * preserved without a second round-trip.
 */
export async function GET(req: Request, { params }: { params: Promise<{ lectureId: string }> }) {
  const { lectureId } = await params;
  const { searchParams } = new URL(req.url);
  const batchId = searchParams.get("batchId") ?? "";
  let lecture: Record<string, unknown> = { id: lectureId, lessonName: "Lecture" };
  const raw = searchParams.get("l");
  if (raw) {
    try {
      lecture = JSON.parse(Buffer.from(raw, "base64url").toString("utf8"));
    } catch {
      /* fall back to bare id */
    }
  }
  const ctx = await sessionCtx();
  if (!batchId) {
    const feed = await listBatches(1, 50, ctx);
    lecture.batchId = feed.data.items[0]?.id ?? "1001";
  }
  return json(await resolvePlayback(lecture as any, batchId, ctx));
}
