/**
 * Credential storage status, shown under the sign-in form so the operator can see
 * exactly where credentials are kept.
 */
import { storageBackend, storagePath, readToken } from "@/lib/credentials";
import { getSession, json } from "@/lib/server-ctx";

export async function GET() {
  const s = await getSession();
  const backend = storageBackend();
  const persisted = await readToken(s.user ?? undefined);
  return json({
    ok: true,
    backend,
    path: backend === "file" ? storagePath() : null,
    hasStored: Boolean(persisted),
    signedIn: Boolean(s.token),
    user: s.user ?? null,
    note:
      backend === "supabase"
        ? "Credentials are stored in your Supabase table and survive redeploys."
        : process.env.VERCEL
          ? "Credentials are encrypted and written to /tmp on the serverless instance. They survive app restarts but not new deployments — set SUPABASE_URL + SUPABASE_SERVICE_KEY to persist them permanently."
          : "Credentials are encrypted and written to .data/credentials.json in the project.",
  });
}
