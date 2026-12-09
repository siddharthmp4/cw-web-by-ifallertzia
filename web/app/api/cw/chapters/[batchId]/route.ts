import { listChapters } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const subjectId = new URL(req.url).searchParams.get("subjectId") ?? "";
  return json(await listChapters(batchId, subjectId, await sessionCtx()));
}
