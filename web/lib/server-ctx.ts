import { cookies } from "next/headers";
import type { CallContext } from "./api";
import { cleanToken } from "./api-client";

export interface Session {
  token?: string;
  user?: string;
  authKey?: string;
  clientId?: string;
  at?: number;
}

export const COOKIE = "Path=/; HttpOnly; SameSite=Lax; Secure";
export const SESSION_MAX_AGE = 60 * 60 * 24 * 30;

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

/** Everything we know about the current visitor. */
export async function getSession(): Promise<Session> {
  const jar = await cookies();
  const session = decodeSession(jar.get("cw_session")?.value);
  return { ...session, authKey: session.authKey ?? jar.get("cw_authkey")?.value };
}

export async function isSignedIn(): Promise<boolean> {
  const s = await getSession();
  return Boolean(s.token);
}

/** Build the upstream call context from the httpOnly session cookie. */
export async function sessionCtx(): Promise<CallContext> {
  const s = await getSession();
  return {
    // older sessions may still hold a tagged token — normalise on every read
    token: cleanToken(s.token),
    user: s.user,
    clientId: s.clientId,
    authKey: s.authKey,
  };
}

export function json(body: unknown, status = 200) {
  return Response.json(body, { status, headers: { "Cache-Control": "no-store" } });
}

export function sessionCookie(session: Session) {
  return `cw_session=${encodeSession(session)}; ${COOKIE}; Max-Age=${SESSION_MAX_AGE}`;
}
