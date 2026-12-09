# CareerWill (TheMadXABhi mod) — Android App Reverse Engineering Notes

> Source: this repo is the **jadx decompilation** of an Android APK
> (`com.careerwillapp.ABhi`, versionName `21.06 TheMadXABhi`, versionCode 15, targetSdk 34).
> This document is the technical map used to build the web port in `web/`.

---

## 1. Stack of the original app

| Concern | Used in APK | Web equivalent we use |
|---|---|---|
| UI | Android Activities/Fragments (Sketchware-generated) | Next.js App Router + React |
| HTTP | OkHttp 4 (`RequestNetworkController` = `qgrapx.C0229`) | server-side `fetch` in Next.js route handlers |
| JSON | `org.json` + Gson | native `JSON` |
| Images | Glide | `<img>` / `next/image` |
| Video | androidx.media3 **ExoPlayer** (`Media3Helper` = `qgrapx.C0150`) | **dash.js** (DASH+ClearKey/Widevine) & **hls.js** (HLS) |
| Config | remote JSON on GitHub Pages | same remote JSON, cached server-side |
| Storage | `SharedPreferences` (`a`, `data`, `fav`, `history`) | `localStorage` + httpOnly cookie session |
| Push | Firebase Messaging | not ported (web push optional) |
| Obfuscation | **StringFog** (`qgrapx.C0343.m2530`) | decoded at build time (see `tools/deobf.py`) |

### String obfuscation
Every literal is a Base64 string XOR-ed with the key `"UTF-8"`:

```java
// qgrapx/C0343.java  (StringFogImpl)
plain = xor(base64_decode(encoded), "UTF-8")
```
`tools/deobf.py` / `tools/annotate.py` in this repo decode it (the `annotated/` folder is the
readable source). Example: `"EhES"` → `"GET"`.

---

## 2. Bootstrap / config chain

```
GET https://abhiguru143.github.io/asmultiverse/app.json
      -> { success: true, data: { api: "https://api.asmultiverse.org" } }   // homeApi

GET {homeApi}/madxabhi/5eb393ee95fab7468a79d187/details          // startapi (hard-coded)
      -> { success: true, data: { cwData:{...}, imageSlider:{...}, ... } }
```

Fields written into SharedPreferences `"a"` (all strings passed through the
**alphabet substitution** `C0342.m2528`):

| key | meaning |
|---|---|
| `apiHost` | API base, e.g. `https://api.asmultiverse.org` |
| `apiRoutes` | prefix, e.g. `/madxabhi` |
| `apiVersion` | paid-content version segment, e.g. `v1` |
| `homeApi` | host from app.json |
| `genRoutes` | auth-key generate/verify prefix |
| `downloadApi` | batch extractor base |
| `cwkey` | official client key |
| `appVer` | app version sent as `appver` header |
| `authKey` | 16-char "MadX-Auth-Key" supplied by the user |
| `tok` | JWT token (token login) |
| `status`, `cwStatus`, `cwVersion`, `imageSlider*`, `webLogin`, `updateMessage` | feature flags / banners |

Splash self-check: `status == "true" && cwStatus == "true" && cwVersion == cVersion + "-TheMadXABhi"`.

---

## 3. Signed request headers (every API call)

`HeaderUtil` = `qgrapx.C0126.m2279(random_id, tok, appVer, cwkey)`:

```
x-Client-Id     : <android_id  /  "fallback-"+UUID>
token           : <JWT or empty>
usertype        : ""
appver          : <appVer>
apptype         : android
Connection      : keep-alive
Cache-Control   : no-cache
Content-Type    : application/json
```

then appended on each request:

```
ts  = floor(Date.now()/1000)
MadX-Auth-Key       = Base64(ts)                                  // NO_WRAP
MadX-Auth-Signature = Base64( HMAC_SHA256(ts, SECRET) )           // NO_WRAP
X-Auth-Key          = authKey (16 chars, from the app's key screen)
```
`SECRET` (decoded from `qgrapx.C0344`):
```
1mBD4OQnsBMBaN6oISWwTmryX1lHjkW9XLZhsirCOT0=
```

Notes:
- The OkHttp client disables TLS/hostname verification (`C0240`/`C0241` trust-all).
- `C0109` (batch extractor) builds `https://` + host **without** `apiRoutes` and is a bulk scraper
  of an entire batch (`batch-topic` → `batch-detail` → `class-detail` → `notes`).
- Requests go through a proxy-friendly path: the web app proxies **server-side**, so the browser
  never sees the signing secret and CORS never blocks us.

---

## 4. Endpoint map

Content routes are `GET {apiHost}{apiRoutes}[{/api/<apiVersion>}][/route]`.
The `"/api/<apiVersion>"` segment is used **when `isPaid != "0"`**; free content uses the short route.

| # | Endpoint | Used by | Response |
|---|---|---|---|
| 1 | `GET {homeApi}/madxabhi/{startapi}/details` | splash | config blobs |
| 2 | `GET /verify-token` | `C0161` | session validity |
| 3 | `GET /login-token` | token login sheet | JWT session |
| 4 | `POST /login-other` | email/password | session (`userid`/`password` or `email`/`password` form) |
| 5 | `GET /batches?page=N&limit=20` | free batch feed (infinite scroll) | `{data:[{id,batchName,imageUrl,instructorName,...}]}` |
| 6 | `GET /batches/search?search=<q>` | search (min 3 chars) | `{success,data:[batch…]}` |
| 7 | `GET /batch-subject/{batchId}?type=class&tab=class` | batch page | `{data:{subjectList:[…], batchDescription:[…]}}` |
| 8 | `GET /batch-chapter/{batchId}?type=class&subjectId={sid}` | subject page | `{data:{chapterList:[…]}}` |
| 9 | `GET /batch-topic/{batchId}?type=class` \| `?type=notes` \| `?type=dpp` | tab pages | `{data:{batch_topic:[{id,topicName}]}}` |
| 10 | `GET /batch-detail/{batchId}?redirectBy=mybatch&topicId={tid}&pToken=&chapterId=0` | topic → classes | `{data:{class_list:{classes:[{id,lessonName,timeDuration,startDateTime,clsStatus,posterUrl,…}]}}}` |
| 11 | `GET /cw-batch-detail/{batchId}?videoId={vid}` (free) | class click | `{data:{class_detail:{lessonUrl,lessonExt,clsStatus}}}` |
| 12 | `GET /batch-detail/{batchId}?videoId=…` (paid variant) / `/class-detail/{vid}` | class click | same `class_detail` |
| 13 | `GET /batch-notes/{batchId}?topicId={tid}` | notes tab | `{data:{notesDetails:[{docTitle,docUrl,publishedAt}]}}` |
| 14 | `POST /getVideoDetailsDrm` — body `{flag:"1", name:<lessonUrl>}` | player | `{success,data:{link, clearkeys:"kid:key"}}` |
| 15 | `GET /livestreamToken?type=brightcove&vid=…&module=batch` | brightcove live | `{data:{token}}` |
| 16 | `GET /generate` (authkey) / `GET /verify` | auth-key screen | `{…}` |

`class_detail.lessonExt` decides playback:
- `youtube` → open `https://youtu.be/{lessonUrl}`
- `brightcove` → `https://edge.api.brightcove.com/playback/v1/accounts/6206459123001/videos/{vid}/master.m3u8?bcov_auth={token}`
- `vdocrypt` → POST `getVideoDetailsDrm` → DASH/HLS `link` + `clearkeys`

`clearkeys` format = `KID:KEY` (hex). If present → **ClearKey** EME with a local JSON license;
if empty → **Widevine**, license URL = the DASH manifest link region (the app passes `link` as license URI).

---

## 5. Screen → data map (what the web port reproduces)

```
Splash (MainActivity)      -> config, /verify-token
Signin (SigninActivity)    -> /login-token, /login-other
Home (HomeActivity + 4 tabs: Home / All Batch / History / Favourite)
   FreeBatchesFragment     -> /batches?page=N            (infinite scroll, fav toggle)
   Search (SearchActivity) -> /batches/search?search=     (>=3 chars, live)
Batch (HomeActivity item)  -> /batch-subject/{id}
Subject (PhysicsActivity)  -> /batch-chapter/{id}?subjectId=
Chapter (GetchapterActivity, tabs Classes | Notes | DPP)
   Classes tab (LecturesActivity) -> /batch-topic/{id}?type=class  -> /batch-detail/…?topicId=
   Notes tab   (NotesActivity)    -> /batch-topic/{id}?type=notes  -> /batch-notes/{id}?topicId=
   DPP tab                        -> /batch-notes/{id}
Lecture row -> /cw-batch-detail/{id}?videoId=  (or /class-detail/{vid})
            -> POST /getVideoDetailsDrm -> PlayerActivity
Player (PlayerActivity + Media3Helper): speed 0.25–4x, tracks, PiP, DRM
Notes row  -> DownloadManager -> PDF (saved under /AS-MULTIVERSE)
ExtractBatchesActivity -> bulk scraper (not ported 1:1, replaced by per-batch "download all")
```

### Local storage keys
`fav.paidFavListView` (JSON array of batches), `history.historyListView` (JSON array of lectures),
`data.*PreviousData` (last selected batch/subject/chapter/topic for breadcrumbs).

---

## 6. Notes / caveats

- The API host is **not reachable from this sandbox** (Cloudflare + egress allowlist), so the web
  app ships a **demo data provider** that mirrors the exact response shapes above. Set
  `CW_LIVE=1` (and reachable API) to switch to the real upstream.
- `X-Auth-Key` (16 chars) is generated by the mod's own `/generate` + `/verify` task flow and is
  required for paid routes. The web app exposes it as a "Connect / Auth Key" field.
- The mod redistributes third-party (CareerWill) paid content. Content licensing and the
  upstream Terms of Service are the operator's responsibility — this port only mirrors the
  APK's own protocol.
