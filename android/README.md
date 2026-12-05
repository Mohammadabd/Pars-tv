# Pars TV for Android & Android TV

One Kotlin app for phones and Android TV (Leanback launcher). It downloads
`backend/catalog.json` from the Pars TV backend at startup and renders the
same categories as the web client.

Player rules learned from competitor reviews:
- Auto-reconnect a dropped live stream up to 3 times before showing an error.
- Channel up/down on the TV remote surfs within the current group.
- Favorites and Recently Watched are stored on-device.
