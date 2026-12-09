import { listTopics } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const sp = new URL(req.url).searchParams;
  const kind = (sp.get("kind") ?? "class") as "class" | "notes" | "dpp";
  return json(
    await listTopics(
      batchId,
      kind,
      await sessionCtx(),
      sp.get("paid") === "1",
      sp.get("subjectId") ?? "",
      sp.get("chapterId") ?? "",
    ),
  );
}
