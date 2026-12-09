import { listSubjects } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(_req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  return json(await listSubjects(batchId, await sessionCtx()));
}
