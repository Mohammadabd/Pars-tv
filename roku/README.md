# Pars TV for Roku

SceneGraph channel. Loads `backend/catalog.json` (the same backend feed as
web and Android) and plays HLS streams with the built-in Video node.

Must-haves from review research on the incumbent Persian Roku channel
(3.89 stars / 75 ratings, repeated "channel not working" reports):
- Auto-retry a failed stream 3x before showing any error.
- Never leave the user on a dead screen; offer the next channel in the group.
- Channel up/down surfing inside the player.
