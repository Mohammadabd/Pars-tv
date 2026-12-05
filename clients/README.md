# Pars TV clients

All clients are thin front ends over `../backend/catalog.json`.

| Client | Stack | Status |
| --- | --- | --- |
| Web | HTML/CSS/JS (`../web/`) | Working demo |
| Android phone + Android TV | Kotlin, Leanback for TV | Next |
| Roku | BrightScript / SceneGraph | Planned |
| Samsung TV | Tizen web shell around the web client | Planned |
| LG TV | webOS web shell around the web client | Planned |

Notes:
- Roku cannot reuse the web code; it gets its own small SceneGraph client
  that reads the same catalog feed.
- Samsung and LG TVs run web apps, so the web client adapts to them with
  remote-control focus navigation (already how the web demo is built).
