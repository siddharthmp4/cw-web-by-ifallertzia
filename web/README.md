# cwbyifallertzia

Web app for browsing batches, watching lectures and downloading notes.

**by ifallertzia**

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
| `/login` | Sign in |
| `/settings` | Theme and data |
| `/status` | Connection test |

## Setup

```bash
npm install
npm run dev      # http://localhost:3000
npm run build && npm start
```

## Configuration

`.env.local` is optional. Defaults work as-is.

```bash
CW_DEMO=0                         # 1 = load sample data (offline preview)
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
