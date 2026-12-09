import { listBatches } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request) {
  const { searchParams } = new URL(req.url);
  const page = Number(searchParams.get("page") ?? "1") || 1;
  const limit = Math.min(Number(searchParams.get("limit") ?? "20") || 20, 200);
  const res = await listBatches(page, limit, await sessionCtx());
  return json(res);
}
