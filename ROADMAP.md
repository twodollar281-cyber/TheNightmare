# The Nightmare — Development Roadmap

Target platform: Minecraft 1.20.1, Minecraft Forge 47.4.x, Java 17.

## Design goals
- Survival horror with psychological and environmental horror elements.
- Singleplayer and multiplayer support; gameplay decisions are server-authoritative.
- Client-only presentation (rendering, overlays and camera effects) stays isolated from dedicated-server code.

## Milestones
1. Project foundation and automated build.
2. Night ambience and first stalking creature.
3. Sound-reactive creature AI and escalating night events.
4. Haunted structures, loot progression and survival mechanics.
5. Multiplayer testing, balancing and release packaging.

## Current implementation
- Forge mod entry point and metadata.
- Rare distant cave ambience during nighttime, processed on the server.
- GitHub Actions build workflow.
