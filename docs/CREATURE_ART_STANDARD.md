# Creature Art Standard

Every creature in The Nightmare must have its own identity. Reusing one generic humanoid model or sharing another creature's skin is not acceptable.

For every creature, the implementation must include:
- A dedicated 3D model with a distinct silhouette, proportions, anatomy and animation.
- Its own original texture atlas in `assets/thenightmare/textures/entity/<creature>.png`.
- A dedicated renderer and model layer.
- Creature-specific movement, sounds, behavior and attack patterns.
- A multiplayer-safe entity implementation: authoritative AI and gameplay on the server; rendering and visual effects on the client.

## The Watcher

The Watcher is the first creature and establishes the visual standard:
- Very tall, unnaturally thin body.
- Long arms and narrow neck.
- Asymmetric, distorted head with small amber eyes.
- Charcoal, cracked skin with dried-maroon details.
- Slow stalking behavior and a short-range vanish when directly spotted at close range.

Future creatures must not copy the Watcher's body plan, face, colors, texture layout or animations. Each one needs a separately designed visual identity.

## Watcher survival encounter

- Rarely spawns naturally as a hostile mob in ordinary biomes, subject to vanilla monster spawn-light checks.
- Appears at night and stalks eligible survival players from a distance.
- If a player spots it nearby, it teleports behind the player and vanishes briefly.
- After being spotted twice in one encounter, it enters a short aggressive hunt and can deal melee damage.
- Its spawn egg is available in the vanilla Spawn Eggs creative tab for testing.
- All targeting, teleportation, and damage logic runs on the logical server for multiplayer consistency.
