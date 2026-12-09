import { listLectures } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const sp = new URL(req.url).searchParams;
  const topicId = sp.get("topicId") ?? "";
  return json(
    await listLectures(
      batchId,
      topicId,
      await sessionCtx(),
      sp.get("paid") === "1",
      sp.get("subjectId") ?? "",
      sp.get("chapterId") ?? sp.get("topicId") ?? "",
    ),
  );
}
