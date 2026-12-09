/**
 * Connection self-test. Visit /api/cw/status on the deployed site to see exactly
 * how far the upstream handshake gets. This is the fastest way to tell whether a
 * deployment can actually reach the CareerWill API.
 */
import { resolveConfig, demoEnabled } from "@/lib/config";
import { sessionCtx, json } from "@/lib/server-ctx";

export const maxDuration = 60;

export async function GET() {
  const started = Date.now();
  const ctx = await sessionCtx();
  const { config, live, trace } = await resolveConfig(true);

  return json({
    ok: trace.every((t) => t.ok),
    demoMode: demoEnabled(),
    signedIn: Boolean(ctx.token),
    user: ctx.user ?? null,
    hasAuthKey: Boolean(ctx.authKey),
    config: {
      homeApi: config.homeApi,
      apiHost: config.apiHost,
      apiRoutes: config.apiRoutes,
      apiVersion: config.apiVersion,
      appVer: config.appVer,
      cwkey: config.cwkey ? "set" : "missing",
      live,
    },
    trace,
    elapsedMs: Date.now() - started,
    hint: trace.every((t) => t.ok)
      ? "Handshake OK. Try /api/cw/batches?page=1 — if that fails, the API needs an auth key (paste a 16-char key on /login)."
      : "A hop failed. Check that the host has outbound access to abhiguru143.github.io and api.asmultiverse.org, and that CW_API_HOST is not overridden.",
  });
}
