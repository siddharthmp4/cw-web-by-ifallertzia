# Career Will — Web

Web port of the **CareerWill** Android app (the decompiled APK lives in the repo
root under `sources/`, `smali/`, `resources/`).

> **The app is in this `web/` folder** — the repo root is the APK dump.
> ⚠️ If you deploy this repo to Vercel / Netlify / Cloudflare, you must set the
> **project root directory to `web`** (see [Deploy](#deploy)). Otherwise the host
> sees no `package.json` at the root and serves an empty site → `404 NOT_FOUND`.

Full protocol writeup: [`../docs/APP-REVERSE-ENGINEERING.md`](../docs/APP-REVERSE-ENGINEERING.md).

## Features

| Feature | Original screen | Web route |
|---|---|---|
| Live batch search (≥3 chars) | `SearchActivity` | `/search` |
| Batch feed + infinite scroll | `FreeBatchesFragmentActivity` | `/batches` |
| Batch → subject → chapter → classes / notes / DPP | `PhysicsActivity`, `BatchChaptersActivity`, `GetchapterActivity` | `/batch/[id]` → `/chapter/[id]` |
| Video (DASH ClearKey/Widevine, HLS, YouTube) | `PlayerActivity` + `Media3Helper` | `/watch/[id]` |
| Speed 0.25–4x, quality, PiP, resume | `Media3Helper` | player controls |
| PDF notes view/download | `NotesActivity` | topic page + `/downloads` |
| Video download | `dl_url_idm` | watch page + `/downloads` |
| Watch history | `history.historyListView` | `/history` |
| Favourites | `fav.paidFavListView` | `/favourites` |
| Bulk batch extraction | `ExtractBatchesActivity` | `/batch/[id]/extract` |
| Token login + 16-char auth key | `SigninActivity` | `/login` |
| Theme light/dark/system | `SettingsActivity` | `/settings` |

## Architecture

```
browser ──► Next.js route handlers ──► signed upstream (api.asmultiverse.org)
             │  lib/upstream.ts  — HeaderUtil + HMAC-SHA256 signing (server only)
             │  lib/config.ts    — app.json → /madxabhi/{startapi}/details bootstrap
             │  lib/api.ts       — one function per endpoint, demo fallback
             │  lib/demo-data.ts — shaped fixtures mirroring the real payloads
             └─ app/api/cw/*    — thin JSON endpoints consumed by the UI
```

The upstream needs `x-Client-Id`, `token`, `appver`, `MadX-Auth-Key` (base64 ts)
and `MadX-Auth-Signature` (HMAC-SHA256 with a fixed secret). That secret must never
reach the browser, and the upstream sends no CORS headers — so **all signing and
fetching happens in Next.js route handlers**.

Default mode is **demo** (shaped fixtures + public sample streams) so every screen
works out of the box. Set `CW_LIVE=1` to hit the real upstream; failed calls fall
back to demo automatically.

## Run locally

```bash
cd web
npm install
npm run dev      # http://localhost:3000
npm run build && npm start
```

## Deploy

### Vercel (current setup)

`web/vercel.json` is committed, so an **upload** from this folder needs no clicks:

```bash
cd web
npx vercel deploy --prod
```

If you connect the **Git repo** instead, set the *Root Directory* to `web`
(Project → Settings → General → Root Directory). The committed root
`.vercelignore` keeps the ~300 MB APK dump out of the upload.

### Anywhere else

Any Node host works — it's a standard Next.js app:

```bash
cd web && npm ci && npm run build && npm start   # PORT=3000
```

## Media proxy & SSRF guard

`/api/cw/file?u=<url>` proxies media/PDFs so DRM requests, `Range` headers and
`X-Auth-Key` stay server-side. Only an allow-list is proxied
(`*.asmultiverse.org`, `*.careerwill.com`, `*.brightcove.com`, `*.amazonaws.com`
plus public demo CDNs); everything else — including link-local/metadata addresses —
is rejected.

## Limitations

- **DRM**: ClearKey via EME (`kid:key` → the same JWK license body the app builds);
  Widevine wired through dash.js. Both need a real upstream that issues licenses.
- Browsers can't write to a fixed folder, so `/downloads` keeps re-downloadable links
  instead of the APK's `AS-MULTIVERSE` directory.
- Firebase push, mobile PiP and the mod's crash reporter are not ported.
- Content licensing: the API serves CareerWill's course content — running this against
  the live upstream is the operator's responsibility.
