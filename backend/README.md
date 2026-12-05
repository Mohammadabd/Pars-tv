# Pars TV backend catalog

`catalog.json` is the single source of truth for every Pars TV front end
(web, Android/Android TV, Roku, Samsung Tizen, LG webOS).

## Format

```json
{
  "items":    [ ... on-demand titles (movies, series, kids, dubbed) ... ],
  "channels": [ ... live TV channels ... ]
}
```

- Each channel carries its name, group (e.g. Persian / Afghan / Turkish /
  Arabic / International / US), category, language, logo/artwork URL and the
  HLS stream URL.
- Each item carries its title (with Persian title where applicable), section,
  year, description, artwork and playback URL. Items whose stream is a
  placeholder test stream are labelled as such in the web client.

## Rules

- Open sources only: public playlists (iptv-org) and openly hosted films
  (Internet Archive). Never add links taken from a paid service.
- When a stream dies, fix the URL here once; every client picks it up.
- Multi-language fields (fa / fa-Dari / en / tr / ar) belong on each record so
  clients can render the viewer's language without their own copies.
