import { cookies } from "next/headers";
import type { CallContext } from "./api";

/** Build the upstream call context from the httpOnly session cookie. */
export async function sessionCtx(): Promise<CallContext> {
  const jar = await cookies();
  const session = jar.get("cw_session")?.value;
  let token: string | undefined;
  let authKey: string | undefined;
  let clientId: string | undefined;
  if (session) {
    try {
      const parsed = JSON.parse(Buffer.from(session, "base64url").toString("utf8"));
      token = parsed.token;
      authKey = parsed.authKey;
      clientId = parsed.clientId;
    } catch {
      /* ignore malformed cookies */
    }
  }
  return { token, authKey, clientId, ...(authKey ? {} : { authKey: jar.get("cw_authkey")?.value }) };
}

export function json(body: unknown, status = 200) {
  return Response.json(body, {
    status,
    headers: { "Cache-Control": "no-store" },
  });
}
