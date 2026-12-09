import { cookies } from "next/headers";
import type { CallContext } from "./api";

export interface Session {
  token?: string;
  user?: string;
  authKey?: string;
  clientId?: string;
}

export function encodeSession(s: Session) {
  return Buffer.from(JSON.stringify(s), "utf8").toString("base64url");
}

export function decodeSession(raw?: string): Session {
  if (!raw) return {};
  try {
    return JSON.parse(Buffer.from(raw, "base64url").toString("utf8"));
  } catch {
    return {};
  }
}

/** Build the upstream call context from the httpOnly session cookie. */
export async function sessionCtx(): Promise<CallContext> {
  const jar = await cookies();
  const session = decodeSession(jar.get("cw_session")?.value);
  return {
    token: session.token,
    user: session.user,
    clientId: session.clientId,
    authKey: session.authKey ?? jar.get("cw_authkey")?.value,
  } as CallContext;
}

export function json(body: unknown, status = 200) {
  return Response.json(body, { status, headers: { "Cache-Control": "no-store" } });
}

/** shared cookie attributes */
export const COOKIE = "Path=/; HttpOnly; SameSite=Lax; Secure";
