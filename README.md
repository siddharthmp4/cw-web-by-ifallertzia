# SixEightFive

A web app for browsing batches, watching lectures and downloading notes.

**made by ifallertzia**

## Features

- Search batches
- Batch → subject → chapter → classes / notes / DPP
- Video player: DASH, HLS, speed control, quality, picture-in-picture, resume
- PDF notes and lecture downloads
- Watch history and favourites
- Sign in with a mobile number and password, or an access key
- Light / dark theme

## Run locally

```bash
cd web
npm install
npm run dev      # http://localhost:3000
```

## Deploy

The app lives in the `web/` folder.

On Vercel, set the project **Root Directory** to `web`, or deploy straight from
that folder:

```bash
cd web
npx vercel deploy --prod
```

## Structure

```
web/                  the app
web/app/              pages and API routes
web/components/       UI components
web/lib/              data layer and helpers
```

See [`web/README.md`](web/README.md) for details.
