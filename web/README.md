# Career Will — Web

A web port of the **CareerWill** Android app (the `com.careerwillapp.ABhi` APK whose jadx dump
lives in the repo root). Same protocol, same content model, same features — rebuilt as a
responsive Next.js app that runs in a browser.

> The reverse-engineered protocol is documented in
> [`../docs/APP-REVERSE-ENGINEERING.md`](../docs/APP-REVERSE-ENGINEERING.md).

## What it does

| Feature | App screen | Web route |
|---|---|---|
| Search batches (live, ≥3 chars) | `SearchActivity` | `/search` |
| Batch feed + infinite scroll | `FreeBatchesFragmentActivity` | `/batches` |
| Batch → subjects → chapters → classes/notes/DPP | `PhysicsActivity`, `BatchChaptersActivity`, `GetchapterActivity` | `/batch/[id]` → `/chapter/[id]` |
| Video playback (DASH/ClearKey/Widevine, HLS, YouTube) | `PlayerActivity` + `Media3Helper` | `/watch/[id]` |
| Speed 0.25–4x, quality picker, PiP, resume | `Media3Helper` (f714/f711) | player controls |
| Notes (PDF) view/download | `NotesActivity` + DownloadManager | topic page + `/downloads` |
| Video download | `dl_url_idm` intent | watch page + `/downloads` |
| Watch history | `history.historyListView` | `/history` |
| Favourites | `fav.paidFavListView` | `/favourites` |
| Bulk batch extraction | `ExtractBatchesActivity` / `FetchBatch` | `/batch/[id]/extract` |
| Token login + 16-char auth key | `SigninActivity` | `/login` |
| Theme (light/dark/system) | `SettingsActivity` | `/settings` |

## Architecture

```
browser ──► Next.js route handlers ──► signed upstream (api.asmultiverse.org)
             │  lib/upstream.ts  — HeaderUtil + HMAC-SHA256 signing (server only)
             │  lib/config.ts    — app.json → /madxabhi/{startapi}/details bootstrap
             │  lib/api.ts       — one function per endpoint, demo fallback
             │  lib/demo-data.ts — shaped fixtures mirroring the real payloads
             └─ app/api/cw/*    — thin JSON endpoints consumed by the UI
```

**Why a server proxy?** The upstream requires `x-Client-Id`, `token`, `appver`,
`MadX-Auth-Key` (base64 ts) and `MadX-Auth-Signature` (HMAC-SHA256 of the timestamp with a
fixed secret). That secret must never ship to the browser, and the upstream sends no CORS
headers — so all signing and fetching happen in Next.js route handlers.

### Demo vs live

The upstream is Cloudflare-fronted and paid routes additionally need a 16-char `X-Auth-Key`.
Out of the box the app serves **demo data with the exact response shapes**, so every screen,
the search, the player (public HLS/DASH samples) and downloads work immediately.

To go live:

```bash
cp .env.example .env.local   # then set CW_LIVE=1
```

`true`/`1` enables real upstream calls; anything else keeps demo mode. Individual calls fall
back to demo automatically when the upstream errors out, and the UI shows a `demo data` badge.

## Run

```bash
cd web
npm install
npm run dev      # http://localhost:3000 (binds 0.0.0.0 for previews)
npm run build && npm start
```

## Media proxy & SSRF guard

`/api/cw/file?u=<url>` proxies media and PDFs so DRM requests, `Range` headers and
`X-Auth-Key` stay server-side. It only proxies an allow-list of hosts
(`*.asmultiverse.org`, `*.careerwill.com`, `*.brightcove.com`, `*.amazonaws.com` + a few public
demo CDNs) and rejects everything else, including link-local/metadata addresses.

Client sampling (`lib/media.ts`) keeps public CORS-enabled demo CDNs direct so previews don't
depend on server egress.

## Notes / limitations

- **DRM**: ClearKey is handled via EME (`clearKeys` = `kid:key`, converted to the same JWK
  license body the app builds in `m2334`). Widevine is wired through dash.js with the manifest
  URL used as the license endpoint; it needs a real upstream that issues licenses.
- Browsers can't write to a fixed folder, so `/downloads` stores re-downloadable links instead
  of the APK's `AS-MULTIVERSE` directory.
- Firebase push, PiP-on-mobile and the mod's crash reporter are intentionally not ported.
- Content licensing: the API serves CareerWill's course content; running this against the live
  upstream is the operator's responsibility.
