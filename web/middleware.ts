/**
 * Already signed in? Nothing to do. Not signed in? Every API route answers with
 * the sign-in gate (`/login` signs itself in and then comes back), so the same
 * open gate shows up no matter which URL the visitor lands on first.
 *
 * The content pages themselves are not blocked: they render, and any request
 * they make carries the gate's answer, which the app shows as a connection
 * failure with a Retry — never as "wrong credentials".
 */

const PUBLIC_API = [
  "/api/cw/login",
  "/api/cw/authkey",
  "/api/cw/status",
  "/api/cw/config",
  "/api/cw/storage",
  "/api/cw/users",
  "/api/cw/diag",
  "/api/cw/probe",
  "/api/health",
];

function isPublicApi(pathname: string) {
  return PUBLIC_API.some((p) => pathname === p || pathname.startsWith(`${p}/`));
}

export function middleware(req: Request) {
  const { pathname } = new URL(req.url);
  const hasSession = /(?:^|;\s*)cw_session=[^;]/.test(req.headers.get("cookie") ?? "");

  if (pathname.startsWith("/api/") && !isPublicApi(pathname) && !hasSession) {
    return new Response(
      JSON.stringify({
        ok: false,
        code: "NOT_SIGNED_IN",
        message: "The session is still being set up.",
        status: 401,
        data: null,
        upstream: "live",
      }),
      { status: 401, headers: { "Content-Type": "application/json", "Cache-Control": "no-store" } },
    );
  }

  // no session → the visitor belongs on the sign-in page, whatever they opened
  const isPublicPage =
    pathname === "/login" || pathname.startsWith("/_next") || pathname === "/favicon.ico";
  if (!hasSession && !isPublicPage && !pathname.startsWith("/api/")) {
    const next = new URL("/login", req.url);
    return Response.redirect(next, 307);
  }

  if (pathname === "/login" && hasSession) {
    return Response.redirect(new URL("/", req.url), 307);
  }

  return undefined;
}

export const config = {
  matcher: ["/((?!_next/static|_next/image|favicon.ico).*)"],
};
