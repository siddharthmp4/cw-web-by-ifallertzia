import { NextResponse } from "next/server";
import type { NextRequest } from "next/server";

/**
 * The gate. Until a session token exists, every page redirects to /login — so the
 * login screen is the first thing a visitor sees and no batch request is made.
 *
 * Public: /login, /status, /_next, /api/health, the login + status endpoints and
 * static files. Everything else requires the session cookie.
 */

const PUBLIC_PAGES = ["/login", "/status"];

const PUBLIC_API = [
  "/api/cw/login",
  "/api/cw/authkey",
  "/api/cw/status",
  "/api/cw/config",
  "/api/cw/storage",
  "/api/cw/users",
  "/api/health",
];

function isPublic(pathname: string) {
  if (PUBLIC_PAGES.some((p) => pathname === p || pathname.startsWith(`${p}/`))) return true;
  if (PUBLIC_API.some((p) => pathname === p || pathname.startsWith(`${p}/`))) return true;
  return false;
}

export function middleware(req: NextRequest) {
  const { pathname, search } = req.nextUrl;
  const hasSession = Boolean(req.cookies.get("cw_session")?.value);

  if (pathname.startsWith("/_next") || pathname.startsWith("/favicon") || pathname.includes(".")) {
    return NextResponse.next();
  }

  // Signed-in visitors skip the login screen
  if (pathname === "/login" && hasSession) {
    return NextResponse.redirect(new URL("/", req.url));
  }

  if (isPublic(pathname)) return NextResponse.next();

  if (!hasSession) {
    if (pathname.startsWith("/api/")) {
      return NextResponse.json(
        {
          ok: false,
          code: "NOT_SIGNED_IN",
          message: "Sign in to load this content.",
          status: 401,
          data: null,
          upstream: "live",
        },
        { status: 401 },
      );
    }
    const url = new URL("/login", req.url);
    if (pathname !== "/") url.searchParams.set("next", pathname + search);
    return NextResponse.redirect(url);
  }

  return NextResponse.next();
}

export const config = {
  matcher: ["/((?!_next/static|_next/image|favicon.ico).*)"],
};
