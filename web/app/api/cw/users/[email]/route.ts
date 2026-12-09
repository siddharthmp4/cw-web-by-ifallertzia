/** Delete a stored credential record (used by "Forget saved login"). */
import { forget } from "@/lib/credentials";
import { json } from "@/lib/server-ctx";

export async function DELETE(_req: Request, { params }: { params: Promise<{ email: string }> }) {
  const { email } = await params;
  await forget(decodeURIComponent(email));
  return json({ ok: true });
}
