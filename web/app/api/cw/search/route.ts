import { searchBatches } from "@/lib/api";
import { sessionCtx, json } from "@/lib/server-ctx";

export async function GET(req: Request) {
  const { searchParams } = new URL(req.url);
  const q = (searchParams.get("q") ?? "").trim();
  if (q.length < 3) return json({ ok: true, status: 200, data: [], upstream: "demo", message: "min 3 chars" });
  return json(await searchBatches(q, await sessionCtx()));
}
