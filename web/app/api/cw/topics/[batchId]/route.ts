import { listTopics } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const kind = (new URL(req.url).searchParams.get("kind") ?? "class") as "class" | "notes" | "dpp";
  return json(await listTopics(batchId, kind, await sessionCtx()));
}
