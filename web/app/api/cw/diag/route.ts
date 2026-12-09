/**
 * Sign-in diagnostic. Tries the login call against every plausible URL shape and
 * reports what the API answered for each, so a failing sign-in can be pinned to
 * the exact request instead of guessed at.
 *
 * The account is never returned in full: only the first and last two digits.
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

  const body = {
    email: account.number,
    number: account.number,
    userid: account.number,
    password: account.password,
    webLogin: true,
    deviceIMEI: "cwbyifallertzia",
    deviceType: "android",
    deviceModel: "web",
    deviceVersion: "1",
    deviceToken: "cwbyifallertzia",
  };

  const base = `${config.apiHost}${config.apiRoutes}`;
  const candidates = [
    { label: "app shape", url: `${base}/login-other` },
    { label: "versioned", url: `${config.apiHost}/api/${config.apiVersion}/login-other` },
  ];

  const results = [];
  for (const c of candidates) {
    try {
      const res = await signedFetch(c.url, { method: "POST", headers, body });
      let json: any = res.json;
      results.push({
        label: c.label,
        url: c.url,
        status: res.status,
        responseCode: json?.responseCode ?? null,
        message:
          json?.responseMessage ?? json?.message ?? json?.error ?? (json ? null : res.text.slice(0, 200)),
        gotToken: Boolean(json?.data?.token ?? json?.token),
      });
    } catch (e: any) {
      results.push({ label: c.label, url: c.url, status: 0, message: e?.message ?? "network error" });
    }
  }

  return json(
    {
      ok: results.some((r) => r.gotToken),
      account: `${account.number.slice(0, 2)}…${account.number.slice(-2)}`,
      apiHost: config.apiHost,
      apiRoutes: config.apiRoutes,
      apiVersion: config.apiVersion,
      configTrace: trace.map((t) => ({ step: t.step, ok: t.ok, status: t.status, message: t.message })),
      results,
      note:
        "A 200 with a token means the request shape is right. 'Authentication is required' with no token means the API wants a key it has not been given.",
    },
  );
}
