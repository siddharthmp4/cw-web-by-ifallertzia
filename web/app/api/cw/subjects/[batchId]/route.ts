import { listSubjects } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const paid = new URL(req.url).searchParams.get("paid") === "1";
  return json(await listSubjects(batchId, await sessionCtx(), paid));
}
