import { resolveConfig, liveEnabled } from "@/lib/config";
import { json } from "@/lib/server-ctx";

export async function GET() {
  const { config, live } = await resolveConfig();
  return json({
    ok: true,
    upstream: live ? "live" : "demo",
    liveEnabled: liveEnabled(),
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
