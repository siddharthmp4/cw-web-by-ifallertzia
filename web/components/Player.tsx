"use client";

/**
 * Web port of `qgrapx.C0150` (Media3Helper / ExoPlayer) using dash.js + hls.js.
 *
 * What it reproduces from the APK:
 *  - DASH playback with ClearKey EME (`clearkeys` = "kid:key") or Widevine license URL
 *  - HLS playback (Brightcove live + vdocrypt HLS links)
 *  - speed control 0.25x – 4x (f714/f711 arrays in the APK)
 *  - quality/track selection, PiP, keyboard shortcuts, resume position
 *  - direct download of the media URL
 */

import { useCallback, useEffect, useRef, useState } from "react";
import { DownloadIcon, CloseIcon } from "./icons";
import { addDownload } from "@/lib/store";
import { mediaUrl } from "@/lib/media";

export interface PlayerProps {
  source: {
    kind: "dash" | "hls" | "youtube" | "file";
    url: string;
    clearKeys?: string;
    licenseUrl?: string;
    mimeType?: string;
    downloadUrl?: string;
    title: string;
    poster?: string;
  };
  startAt?: number;
  onProgress?: (seconds: number) => void;
}

const SPEEDS = [0.25, 0.5, 0.75, 1, 1.25, 1.5, 1.75, 2, 2.25, 2.5, 3, 3.5, 4];

function hexToB64url(hex: string) {
  const clean = hex.replace(/^0x/i, "").trim();
  const bytes = new Uint8Array(clean.match(/.{1,2}/g)?.map((b) => parseInt(b, 16)) ?? []);
  let bin = "";
  bytes.forEach((b) => (bin += String.fromCharCode(b)));
  return btoa(bin).replace(/\+/g, "-").replace(/\//g, "_").replace(/=+$/, "");
}

/** Build the EME ClearKey license from "kid:key" — mirrors m2334's LocalMediaDrmCallback JSON. */
function clearKeyLicense(clearKeys: string) {
  const [kid, key] = clearKeys.split(":").map((s) => s.trim());
  const body = {
    keys: [{ kty: "oct", k: hexToB64url(key), kid: hexToB64url(kid) }],
    type: "temporary",
  };
  return new TextEncoder().encode(JSON.stringify(body));
}

export function VideoPlayer({ source, startAt = 0, onProgress }: PlayerProps) {
  const videoRef = useRef<HTMLVideoElement | null>(null);
  const containerRef = useRef<HTMLDivElement | null>(null);
  const playerRef = useRef<any>(null);
  const hlsRef = useRef<any>(null);
  const [ready, setReady] = useState(false);
  const [error, setError] = useState<string>();
  const [speed, setSpeed] = useState(1);
  const [levels, setLevels] = useState<Array<{ id: string; label: string }>>([]);
  const [currentLevel, setCurrentLevel] = useState("auto");
  const [showSettings, setShowSettings] = useState(false);
  const [drm, setDrm] = useState<"clearkey" | "widevine" | "none">("none");

  const proxy = (u: string) => mediaUrl(u);

  /* ── attach a source ───────────────────────────────────────────────────── */
  useEffect(() => {
    const video = videoRef.current;
    if (!video || !source?.url) return;
    setReady(false);
    setError(undefined);
    setLevels([]);
    let cancelled = false;

    const destroy = () => {
      if (playerRef.current?.reset) {
        try {
          playerRef.current.reset();
        } catch {}
        playerRef.current = null;
      }
      if (hlsRef.current) {
        try {
          hlsRef.current.destroy();
        } catch {}
        hlsRef.current = null;
      }
    };

    const setup = async () => {
      destroy();
      const isClearKey = Boolean(source.clearKeys && source.clearKeys.includes(":"));
      if (isClearKey) setDrm("clearkey");
      else if (source.kind === "dash" && source.licenseUrl) setDrm("widevine");
      else setDrm("none");

      if (source.kind === "hls") {
        const Hls = (await import("hls.js")).default;
        if (cancelled) return;
        if (Hls.isSupported()) {
          const hls = new Hls({ lowLatencyMode: true, enableWorker: true, backBufferLength: 60 });
          hlsRef.current = hls;
          hls.loadSource(proxy(source.url));
          hls.attachMedia(video);
          hls.on(Hls.Events.MANIFEST_PARSED, () => {
            setReady(true);
            setLevels(hls.levels.map((l: any, i: number) => ({ id: String(i), label: `${l.height}p` })));
          });
          hls.on(Hls.Events.ERROR, (_e: any, data: any) => {
            if (data?.fatal) setError(`HLS error: ${data.details ?? data.type}`);
          });
        } else if (video.canPlayType("application/vnd.apple.mpegurl")) {
          video.src = proxy(source.url);
          setReady(true);
        } else {
          setError("HLS is not supported in this browser.");
        }
      } else if (source.kind === "dash") {
        const dashjs = (await import("dashjs")).default;
        if (cancelled) return;
        const player = dashjs.MediaPlayer().create();
        playerRef.current = player;

        const protData: Record<string, any> = {};
        if (isClearKey) {
          protData["org.w3.clearkey"] = {
            clearkeys: Object.fromEntries(
              (source.clearKeys ?? "")
                .split(",")
                .filter((p) => p.includes(":"))
                .map((pair) => {
                  const [kid, key] = pair.split(":").map((s) => s.trim());
                  return [hexToB64url(kid).toLowerCase(), hexToB64url(key)];
                }),
            ),
          };
        } else if (source.licenseUrl) {
          protData["com.widevine.alpha"] = {
            serverURL: proxy(source.licenseUrl),
            httpRequestHeaders: { "Content-Type": "application/octet-stream" },
          };
        }

        player.initialize(video, proxy(source.url), true, protData as any);
        player.updateSettings({
          streaming: {
            buffer: { fastSwitchEnabled: true },
            abr: { initialBitrate: { video: 1200 } },
          },
        });
        player.on("streamInitialized", () => setReady(true));
        player.on("error", (e: any) => {
          const msg = e?.error?.message ?? e?.error ?? "DASH playback error";
          setError(String(msg));
        });
        try {
          const bitrates = player.getBitrateInfoListFor("video") ?? [];
          setLevels(
            bitrates.map((b: any, i: number) => ({
              id: String(i),
              label: `${b.height}p`,
            })),
          );
        } catch {}
      } else {
        video.src = proxy(source.url);
        setReady(true);
      }

      if (startAt > 2) video.currentTime = startAt;
    };

    setup();
    return () => {
      cancelled = true;
      destroy();
    };
  }, [source?.url]); // eslint-disable-line react-hooks/exhaustive-deps

  /* ── progress reporting ────────────────────────────────────────────────── */
  useEffect(() => {
    const video = videoRef.current;
    if (!video || !onProgress) return;
    let last = 0;
    const onTime = () => {
      const t = video.currentTime;
      if (Math.abs(t - last) > 5) {
        last = t;
        onProgress(t);
      }
    };
    video.addEventListener("timeupdate", onTime);
    return () => video.removeEventListener("timeupdate", onTime);
  }, [onProgress]);

  const changeSpeed = (s: number) => {
    setSpeed(s);
    if (videoRef.current) videoRef.current.playbackRate = s;
  };

  const changeLevel = (id: string) => {
    setCurrentLevel(id);
    if (playerRef.current?.setAutoSwitchQualityFor) {
      if (id === "auto") {
        playerRef.current.setAutoSwitchQualityFor("video", true);
      } else {
        playerRef.current.setAutoSwitchQualityFor("video", false);
        playerRef.current.setQualityFor("video", Number(id), true);
      }
    }
    if (hlsRef.current) hlsRef.current.currentLevel = id === "auto" ? -1 : Number(id);
  };

  const pip = async () => {
    const v = videoRef.current;
    if (!v) return;
    try {
      if ((document as any).pictureInPictureElement) await (document as any).exitPictureInPicture();
      else await (v as any).requestPictureInPicture();
    } catch {}
  };

  const download = () => {
    const url = source.downloadUrl || source.url;
    addDownload({ id: url, title: source.title, url, kind: "video" });
    const a = document.createElement("a");
    a.href = proxy(url);
    a.download = `${source.title.replace(/[^\w.-]+/g, "_")}.mp4`;
    a.click();
  };

  // keyboard shortcuts that mirror ExoPlayer defaults
  const onKeyDown = useCallback((e: React.KeyboardEvent) => {
    const v = videoRef.current;
    if (!v) return;
    if (e.key === " " || e.key === "k") {
      e.preventDefault();
      v.paused ? v.play() : v.pause();
    } else if (e.key === "ArrowRight") v.currentTime = Math.min(v.duration || 0, v.currentTime + 10);
    else if (e.key === "ArrowLeft") v.currentTime = Math.max(0, v.currentTime - 10);
    else if (e.key === "m") v.muted = !v.muted;
    else if (e.key === "f") containerRef.current?.requestFullscreen?.();
  }, []);

  if (source.kind === "youtube") {
    return (
      <div className="relative aspect-video w-full overflow-hidden rounded-xl bg-black">
        <iframe
          src={source.url}
          title={source.title}
          allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
          allowFullScreen
          className="h-full w-full"
        />
      </div>
    );
  }

  return (
    <div ref={containerRef} tabIndex={0} onKeyDown={onKeyDown} className="relative">
      <div className="relative aspect-video w-full overflow-hidden rounded-xl bg-black">
        <video
          ref={videoRef}
          controls
          playsInline
          poster={source.poster || undefined}
          className="h-full w-full"
          crossOrigin="anonymous"
        />
        {!ready && !error && (
          <div className="pointer-events-none absolute inset-0 flex flex-col items-center justify-center gap-2 bg-black/70 text-white">
            <span className="h-8 w-8 animate-spin rounded-full border-2 border-white/30 border-t-white" />
            <p className="text-xs">Preparing stream…</p>
          </div>
        )}
        {error && (
          <div className="absolute inset-0 flex flex-col items-center justify-center gap-2 bg-black/80 px-6 text-center text-white">
            <p className="text-sm font-semibold">Playback problem</p>
            <p className="max-w-md text-[11px] text-white/70">{error}</p>
            <p className="max-w-md text-[10px] text-white/50">
              DRM content needs a browser with EME support (Chrome/Edge/Firefox) and an authorised
              auth key.
            </p>
          </div>
        )}

        {/* settings sheet */}
        {showSettings && (
          <div className="absolute inset-x-0 bottom-12 mx-auto w-[min(92%,420px)] rounded-xl bg-black/90 p-3 text-white shadow-lg">
            <div className="mb-2 flex items-center justify-between">
              <p className="text-xs font-semibold">Playback settings</p>
              <button onClick={() => setShowSettings(false)} aria-label="Close settings">
                <CloseIcon size={15} />
              </button>
            </div>
            <p className="mb-1 text-[10px] uppercase tracking-wide text-white/50">Speed</p>
            <div className="mb-2 flex flex-wrap gap-1">
              {SPEEDS.map((s) => (
                <button
                  key={s}
                  onClick={() => changeSpeed(s)}
                  className={`rounded px-1.5 py-0.5 text-[10px] ${
                    speed === s ? "bg-brand text-white" : "bg-white/10"
                  }`}
                >
                  {s}x
                </button>
              ))}
            </div>
            {levels.length > 1 && (
              <>
                <p className="mb-1 text-[10px] uppercase tracking-wide text-white/50">Quality</p>
                <div className="flex flex-wrap gap-1">
                  <button
                    onClick={() => changeLevel("auto")}
                    className={`rounded px-1.5 py-0.5 text-[10px] ${
                      currentLevel === "auto" ? "bg-brand text-white" : "bg-white/10"
                    }`}
                  >
                    Auto
                  </button>
                  {levels.map((l) => (
                    <button
                      key={l.id}
                      onClick={() => changeLevel(l.id)}
                      className={`rounded px-1.5 py-0.5 text-[10px] ${
                        currentLevel === l.id ? "bg-brand text-white" : "bg-white/10"
                      }`}
                    >
                      {l.label}
                    </button>
                  ))}
                </div>
              </>
            )}
          </div>
        )}
      </div>

      <div className="mt-2 flex flex-wrap items-center gap-1.5">
        <button
          onClick={() => setShowSettings((v) => !v)}
          className="rounded-full border border-line bg-surface px-2.5 py-1 text-[11px] font-semibold text-muted hover:text-brand"
        >
          {speed}x · {currentLevel === "auto" ? "Auto" : `${currentLevel}p`}
        </button>
        {drm !== "none" && (
          <span className="rounded-full bg-brand/10 px-2 py-1 text-[10px] font-bold uppercase text-brand">
            {drm}
          </span>
        )}
        <button onClick={pip} className="rounded-full border border-line bg-surface px-2.5 py-1 text-[11px] font-semibold text-muted hover:text-brand">
          PiP
        </button>
        <button
          onClick={download}
          className="ml-auto flex items-center gap-1 rounded-full bg-brand px-3 py-1 text-[11px] font-semibold text-white"
        >
          <DownloadIcon size={13} /> Download
        </button>
      </div>
    </div>
  );
}
