# cw-web — CareerWill web port

This repository contains two things:

| Path | What it is |
|---|---|
| `web/` | **The web app** — Next.js port of the CareerWill Android client. **This is what you deploy.** |
| `sources/` `smali/` `resources/` `jadx-report.json` | Decompiled APK dump (~300 MB) used for reverse engineering only |
| `docs/APP-REVERSE-ENGINEERING.md` | The API/protocol writeup |
| `annotated/` `tools/` | De-obfuscated sources + StringFog decoder scripts |

## Running / deploying

```bash
cd web
npm install
npm run dev
```

> **Deploying to Vercel?** Set the project **Root Directory to `web`**, or run
> `npx vercel deploy --prod` from inside `web/`. If the root directory is left at
> the repo root, there is no `package.json` there, so hosts serve an empty site and
> you get `404 NOT_FOUND`.

See [`web/README.md`](web/README.md) for the feature list and architecture.
