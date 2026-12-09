/**
 * Runtime configuration resolution — port of MainActivity.m445() +
 * C0161/C0156 (splash config handlers).
 *
 *   app.json  ->  { data: { api: homeApi } }
 *   {homeApi}/madxabhi/{START_API}/details  ->  { data: { cwData, imageSlider, ... } }
 *
 * All values from the second hop pass through the APK's alphabet substitution
 * (qgrapx.C0342.m2528) before use.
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
  /** feature flags the app shows in HomeActivity */
  announcement?: {
    visible: boolean;
    title: string;
    description: string;
    image: string;
    button: string;
  };
}

const SUB_FROM = "fghIJKlmnoptuvwxyzUVWXYZDEijkOPQRSqrsTabcABCdeFGHLMN";
const SUB_TO = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

/** qgrapx.C0342.m2528 — alphabet substitution used on config strings */
export function decodeAlphabet(value: unknown): string {
  if (typeof value !== "string" || !value) return "";
  let out = "";
  for (const ch of value) {
    const idx = SUB_FROM.indexOf(ch);
    out += idx >= 0 ? SUB_TO[idx] : ch;
  }
  return out;
}

export const FALLBACK_CONFIG: CwConfig = {
  apiHost: "https://api.asmultiverse.org",
  apiRoutes: "/madxabhi",
  apiVersion: "v1",
  homeApi: "https://api.asmultiverse.org",
  genRoutes: "/madxabhi/gen",
  downloadApi: "https://api.asmultiverse.org",
  cwkey: "cw-android",
  appVer: "21.06",
  secret: DEFAULT_SECRET,
  webLogin: false,
  status: true,
};

let cache: { at: number; config: CwConfig; live: boolean } | null = null;
const TTL = 10 * 60 * 1000;

async function getJson(url: string) {
  const ac = new AbortController();
  const t = setTimeout(() => ac.abort(), 6000);
  try {
    const res = await fetch(url, { signal: ac.signal, cache: "no-store" });
    if (!res.ok) return null;
    return await res.json();
  } catch {
    return null;
  } finally {
    clearTimeout(t);
  }
}

export async function resolveConfig(): Promise<{ config: CwConfig; live: boolean }> {
  if (cache && Date.now() - cache.at < TTL) {
    return { config: cache.config, live: cache.live };
  }
  const merged: CwConfig = { ...FALLBACK_CONFIG };
  let live = false;

  const appJson = await getJson(CONFIG_URL);
  const homeApi = appJson?.data?.api;
  if (typeof homeApi === "string" && homeApi.startsWith("http")) {
    merged.homeApi = homeApi;
    live = true;
  }

  const details = await getJson(`${merged.homeApi}/madxabhi/${START_API}/details`);
  if (details?.data && typeof details.data === "object") {
    const src = details.data as Record<string, unknown>;
    const cw = (src.cwData ?? {}) as Record<string, unknown>;
    const pick = (k: string) => {
      const v = cw[k] ?? src[k];
      return typeof v === "string" ? decodeAlphabet(v) : "";
    };
    const strings: Array<keyof CwConfig> = [
      "apiHost",
      "apiRoutes",
      "apiVersion",
      "genRoutes",
      "downloadApi",
      "cwkey",
      "appVer",
    ];
    for (const key of strings) {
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

  cache = { at: Date.now(), config: merged, live };
  return { config: merged, live };
}

/** Should we call the real upstream or serve the shaped demo dataset? */
export function liveEnabled() {
  return process.env.CW_LIVE === "1" || process.env.CW_LIVE === "true";
}
