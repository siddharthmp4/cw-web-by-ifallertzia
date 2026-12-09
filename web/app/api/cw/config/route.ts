import { resolveConfig, demoEnabled } from "@/lib/config";
import { json } from "@/lib/server-ctx";

export async function GET() {
  const { config, live, trace } = await resolveConfig();
  return json({
    ok: live,
    upstream: live ? "live" : "offline",
    demoMode: demoEnabled(),
    trace,
    config: {
      apiHost: config.apiHost,
      apiRoutes: config.apiRoutes,
      apiVersion: config.apiVersion,
      appVer: config.appVer,
      webLogin: config.webLogin,
      status: config.status,
      announcement: config.announcement ?? null,
    },
  });
}
