import { listNotes } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const topicId = new URL(req.url).searchParams.get("topicId") ?? "";
  return json(await listNotes(batchId, topicId, await sessionCtx()));
}
