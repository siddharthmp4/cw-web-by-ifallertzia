import { listChapters } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const sp = new URL(req.url).searchParams;
  const subjectId = sp.get("subjectId") ?? "";
  const paid = sp.get("paid") === "1";
  return json(await listChapters(batchId, subjectId, await sessionCtx(), paid));
}
