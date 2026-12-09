import { listNotes } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const sp = new URL(req.url).searchParams;
  const topicId = sp.get("topicId") ?? "";
  return json(
    await listNotes(
      batchId,
      topicId,
      await sessionCtx(),
      sp.get("paid") === "1",
      sp.get("chapterId") ?? "",
      sp.get("kind") === "dpp" ? "dpp" : "notes",
      sp.get("subjectId") ?? "",
    ),
  );
}
