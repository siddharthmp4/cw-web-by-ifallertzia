/**
 * Sign-in diagnostic. Sends the login call in every shape the service might
 * expect and reports what came back for each, so a failing sign-in can be pinned
 * to one exact request from the deployment itself instead of guessed at.
 *
 * The account is masked (first two + last two digits); the password is never
 * echoed back.
 */
import { resolveConfig } from "@/lib/config";
import { buildHeaders, signedFetch } from "@/lib/api-client";
import { defaultAccount } from "@/lib/account";
import { json } from "@/lib/server-ctx";

export const maxDuration = 60;

export async function GET() {
  const account = defaultAccount();
  if (!account) return json({ ok: false, message: "No account configured." }, 500);

  const { config, trace } = await resolveConfig(true);
  const headers = await buildHeaders({
    clientId: "cwbyifallertzia",
    appVer: config.appVer,
    cwkey: config.cwkey,
    secret: config.secret,
  });

  const device = {
    deviceIMEI: "cwbyifallertzia",
    deviceType: "android",
    deviceModel: "web",
    deviceVersion: "1",
    deviceToken: "cwbyifallertzia",
  };

  const shapes = [
    {
      label: "webLogin (app default)",
      url: `${config.apiHost}${config.apiRoutes}/login-other`,
      body: { userid: account.number, password: account.password },
    },
    {
      label: "webLogin + email alias",
      url: `${config.apiHost}${config.apiRoutes}/login-other`,
      body: { userid: account.number, email: account.number, password: account.password, webLogin: true },
    },
    {
      label: "versioned + device fields",
      url: `${config.apiHost}/api/${config.apiVersion}/login-other`,
      body: { email: account.number, password: account.password, ...device },
    },
  ];

  const results = [];
  for (const shape of shapes) {
    try {
      const res = await signedFetch(shape.url, { method: "POST", headers, body: shape.body });
      const j: any = res.json;
      results.push({
        label: shape.label,
        url: shape.url,
        fields: Object.keys(shape.body),
        status: res.status,
        responseCode: j?.responseCode ?? null,
        message:
          j?.responseMessage ?? j?.message ?? j?.error ?? (j ? null : res.text.slice(0, 200)),
        gotToken: Boolean(j?.data?.token ?? j?.token),
      });
    } catch (e: any) {
      results.push({
        label: shape.label,
        url: shape.url,
        fields: Object.keys(shape.body),
        status: 0,
        message: e?.message ?? "network error",
        gotToken: false,
      });
    }
  }

  return json({
    ok: results.some((r) => r.gotToken),
    account: `${account.number.slice(0, 2)}…${account.number.slice(-2)}`,
    config: {
      apiHost: config.apiHost,
      apiRoutes: config.apiRoutes,
      apiVersion: config.apiVersion,
      appVer: config.appVer,
      webLogin: config.webLogin,
    },
    configTrace: trace.map((t) => ({ step: t.step, ok: t.ok, status: t.status, message: t.message })),
    results,
    note:
      "A row with gotToken true is the shape this account signs in with; the site already uses it. If every row has gotToken false, the message column is the API's own reason.",
  });
}
