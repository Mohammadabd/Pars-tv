# Pars TV

A streaming app for Persian speakers everywhere — Iranians, Afghans, Tajiks, Uzbeks and the wider diaspora — with live TV and on-demand movies and series from openly available sources only.

## Architecture: one backend, many front ends

```
                 ┌─────────────────────────────┐
                 │  backend/  (single catalog) │
                 │  catalog.json: channels,    │
                 │  movies, series, images,    │
                 │  categories, multi-language │
                 │  titles & descriptions      │
                 └──────────────┬──────────────┘
        ┌───────────────┬───────┴────────┬───────────────┬──────────────┐
        ▼               ▼                ▼               ▼              ▼
   web/ (done)    Android /        Roku client    Samsung Tizen   LG webOS
   browser demo   Android TV       (BrightScript)  (web shell)     (web shell)
                  (Kotlin)
```

Every front end reads the same catalog from `backend/`, so a fixed channel
link or a new title is updated in one place and reaches every TV.

## Content sources

- Live channels: the public iptv-org playlists (Persian, Afghan, Turkish,
  Arabic, international and US groups). All 174 channels in the catalog were
  playback-tested when the catalog was built.
- Movies: public-domain / openly hosted Iranian classics from the Internet
  Archive (e.g. *The Cow* 1969, *The Runner* 1984, *Bashu, the Little
  Stranger* 1989, *The Lizard* 2004).
- No content is copied from any paid service. Titles without an open source
  use clearly labelled test streams as placeholders.

## Repository layout

- `backend/catalog.json` — the shared catalog (channels + on-demand items).
- `backend/README.md` — the catalog format every client consumes.
- `web/` — the working web front end (the demo).
- `clients/` — platform client notes and roadmap (Android/Android TV, Roku,
  Samsung Tizen, LG webOS).

## Status

- Web front end: working demo with Live TV (174 channels), movies, series,
  Persian-dubbed series, kids & youth, search, My List, Continue Watching.
- Backend split: catalog extracted to `backend/catalog.json` (this commit).
- Android / Android TV client: next.
- Roku, Samsung Tizen, LG webOS clients: after Android.
