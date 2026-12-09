# SixEightFive

Web app for browsing batches, watching lectures and downloading notes.

**made by ifallertzia**

## Pages

| Route | What it does |
|---|---|
| `/` | Home: search, quick actions, batches |
| `/search` | Search batches |
| `/batches` | All batches, infinite scroll |
| `/batch/[id]` | Batch and its subjects |
| `/batch/[id]/subject/[id]` | Chapters |
| `/chapter/[id]` | Classes / Notes / DPP |
| `/chapter/[id]/topic/[id]` | Lecture list and notes |
| `/watch/[id]` | Video player |
| `/batch/[id]/extract` | Collect every lecture link and PDF |
| `/history` | Watch history |
| `/favourites` | Saved batches |
| `/downloads` | Downloads |
| `/login` | Sign in — the landing page until a session exists |
| `/settings` | Theme and data |
| `/status` | Connection test |

## Setup

```bash
npm install
npm run dev      # http://localhost:3000
npm run build && npm start
```

## Signing in

The site signs itself in on first load with the account configured in
`lib/account.ts` (`CW_LOGIN_NUMBER` / `CW_LOGIN_PASSWORD`), so visitors land
straight on the batches list. The sign-in screen is only shown if that account is
not configured or the visitor opens `Sign in manually`.

If a request cannot reach the API the page says so — **FAILED**, with the reason —
and offers Retry. It never reports the account as wrong.

Saved logins are encrypted server-side; the values baked into `lib/account.ts`
are the defaults the automatic sign-in uses.

**Remember this login** saves the credentials server-side so a returning visit
can be restored with one tap. They are encrypted with AES-256-GCM before being
written — never stored as plain text, never sent to the browser.

Where they end up:

| Host | Location |
|---|---|
| Local / any Node server | `.data/credentials.json` (or `CW_DATA_DIR`) |
| Vercel | `/tmp/.cwbyifallertzia/credentials.json` |
| Supabase, when configured | table `cw_credentials` |

`/tmp` on Vercel survives a restart of the instance but not a new deployment.
For logins that must survive redeploys, connect Supabase (see below). The
sign-in screen shows the active location under the form.

## Configuration

`.env.local` is optional. Defaults work as-is.

```bash
CW_DEMO=0                         # 1 = load sample data (offline preview)
# CW_SECRET=long-random-string    # key for encrypting saved logins
# CW_DATA_DIR=/var/data           # where the encrypted store lives
# SUPABASE_URL=https://….supabase.co
# SUPABASE_SERVICE_KEY=…
# SUPABASE_CREDENTIALS_TABLE=cw_credentials
# CW_API_HOST=https://…           # override the API host
# CW_API_ROUTES=/api-prefix        # override the route prefix
# CW_API_VERSION=v1               # override the API version segment
# CW_MEDIA_HOSTS=cdn.example.com  # extra hosts the media proxy may fetch
```

## Deploying

`vercel.json` is included, so deploying from this folder needs no extra setup:

```bash
npx vercel deploy --prod
```

If you connect the Git repo instead, set the Root Directory to `web`.

## Media proxy

`/api/cw/file?u=<url>` forwards media and PDF requests so protected hosts work
same-origin. Only allow-listed hosts are fetched; anything else is rejected.
