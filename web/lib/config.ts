/**
 * Runtime configuration — port of MainActivity.m445() + C0161/C0156.
 *
 *   GET https://abhiguru143.github.io/asmultiverse/app.json
 *        -> { success, data: { api: "<homeApi>" } }
 *   GET {homeApi}/madxabhi/{START_API}/details
 *        -> { success, data: { cwData: {...}, imageSlider: {...} } }
 *
 * `cwData` holds apiHost / apiRoutes / apiVersion / cwkey, each passed through the
 * APK's alphabet substitution (qgrapx.C0342.m2528).
 *
 * There is NO silent demo fallback here: if a hop fails we record it so the UI
 * and /api/cw/status can show the operator exactly what broke.
 */
import { CONFIG_URL, START_API, DEFAULT_SECRET } from "./upstream";

export interface CwConfig {
  apiHost: string;
  apiRoutes: string;
  apiVersion: string;
  homeApi: string;
  genRoutes: string;
  downloadApi: string;
  cwkey: string;
  appVer: string;
  secret: string;
  webLogin: boolean;
  status: boolean;
  announcement?: {
    visible: boolean;
    title: string;
    description: string;
    image: string;
    button: string;
  };
}

export interface ConfigTrace {
  step: string;
  url: string;
  ok: boolean;
  status?: number;
  message?: string;
}

const SUB_FROM = "fghIJKlmnoptuvwxyzUVWXYZDEijkOPQRSqrsTabcABCdeFGHLMN";
const SUB_TO = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

/** qgrapx.C0342.m2528 — alphabet substitution applied to config strings */
export function decodeAlphabet(value: unknown): string {
  if (typeof value !== "string" || !value) return "";
  let out = "";
  for (const ch of value) {
    const idx = SUB_FROM.indexOf(ch);
    out += idx >= 0 ? SUB_TO[idx] : ch;
  }
  return out;
}

/** Values baked in from the APK, used when the remote config can't be read. */
export const APK_DEFAULTS: CwConfig = {
  apiHost: process.env.CW_API_HOST || "https://api.asmultiverse.org",
  apiRoutes: process.env.CW_API_ROUTES || "/madxabhi",
  apiVersion: "v1",
  homeApi: process.env.CW_API_HOST || "https://api.asmultiverse.org",
  genRoutes: "/madxabhi/gen",
  downloadApi: "https://api.asmultiverse.org",
  cwkey: "",
  appVer: "21.06",
  secret: DEFAULT_SECRET,
  webLogin: false,
  status: true,
};

let cache: { at: number; config: CwConfig; live: boolean; trace: ConfigTrace[] } | null = null;
const TTL = 5 * 60 * 1000;

async function getJson(url: string, trace: ConfigTrace[], step: string) {
  const ac = new AbortController();
  const t = setTimeout(() => ac.abort(), 8000);
  try {
    const res = await fetch(url, {
      signal: ac.signal,
      cache: "no-store",
      headers: { Accept: "application/json", "User-Agent": "okhttp/4.9.2" },
    });
    const text = await res.text();
    let json: any = null;
    try {
      json = JSON.parse(text);
    } catch {
      /* non-JSON */
    }
    trace.push({
      step,
      url,
      ok: res.ok && !!json,
      status: res.status,
      message: json ? undefined : text.slice(0, 160),
    });
    return json;
  } catch (e: any) {
    trace.push({ step, url, ok: false, message: e?.message ?? "network error" });
    return null;
  } finally {
    clearTimeout(t);
  }
}

export async function resolveConfig(force = false): Promise<{
  config: CwConfig;
  live: boolean;
  trace: ConfigTrace[];
}> {
  if (!force && cache && Date.now() - cache.at < TTL) {
    return { config: cache.config, live: cache.live, trace: cache.trace };
  }

  const trace: ConfigTrace[] = [];
  const merged: CwConfig = { ...APK_DEFAULTS };
  let live = false;

  const appJson = await getJson(CONFIG_URL, trace, "app.json");
  const homeApi = appJson?.data?.api;
  if (typeof homeApi === "string" && homeApi.startsWith("http")) {
    merged.homeApi = homeApi;
    live = true;
  }

  const details = await getJson(
    `${merged.homeApi}/madxabhi/${START_API}/details`,
    trace,
    "details",
  );
  if (details?.data && typeof details.data === "object") {
    const src = details.data as Record<string, unknown>;
    const cw = (src.cwData ?? {}) as Record<string, unknown>;
    const pick = (k: string) => {
      const v = cw[k] ?? src[k];
      return typeof v === "string" ? decodeAlphabet(v) : "";
    };
    const keys: Array<keyof CwConfig> = [
      "apiHost",
      "apiRoutes",
      "apiVersion",
      "genRoutes",
      "downloadApi",
      "cwkey",
      "appVer",
    ];
    for (const key of keys) {
      const v = pick(key);
      if (v) (merged as any)[key] = v;
    }
    if (pick("secret")) merged.secret = pick("secret");
    merged.status = pick("status") === "true" || merged.status;
    merged.webLogin = pick("webLogin") === "true";

    const slider = (src.imageSlider ?? src) as Record<string, unknown>;
    const annTitle = decodeAlphabet(slider.announcementTitle);
    if (annTitle) {
      merged.announcement = {
        visible: decodeAlphabet(slider.announcementVisible) === "true",
        title: annTitle,
        description: decodeAlphabet(slider.announcementDescription),
        image: decodeAlphabet(slider.announcementImage),
        button: decodeAlphabet(slider.announcementButton) || "OK",
      };
    }
    live = true;
  }

  // Env overrides win over remote config (useful for self-hosting / debugging).
  if (process.env.CW_API_HOST) {
    merged.apiHost = process.env.CW_API_HOST;
    merged.homeApi = process.env.CW_API_HOST;
  }
  if (process.env.CW_API_ROUTES) merged.apiRoutes = process.env.CW_API_ROUTES;
  if (process.env.CW_API_VERSION) merged.apiVersion = process.env.CW_API_VERSION;

  cache = { at: Date.now(), config: merged, live, trace };
  return { config: merged, live, trace };
}

/**
 * Demo mode is now opt-in only (CW_DEMO=1). Live is the default behaviour; if the
 * upstream is unreachable the UI shows a real error instead of fake batches.
 */
export function demoEnabled() {
  return process.env.CW_DEMO === "1" || process.env.CW_DEMO === "true";
}
