# Amirali Mob Info + AutoTotem

Fabric/Meteor addon project targeting Minecraft 1.21.11 and Java 21.

## Modules
- `Nearby Mob Info`: displays the nearest non-player mob's health and distance.
- `Auto Totem`: checks every client tick (20 checks per second at normal game tick rate). If the offhand does not contain a Totem of Undying, it searches the inventory and uses Meteor's inventory move helper to swap a totem into the offhand. There is zero configured delay and no cooldown, sleep, or timer: the module checks on the first client tick after the offhand is missing a totem. It skips the inventory action only while the cursor is holding an item, to avoid disrupting a manual drag operation. At the normal 20 TPS game tick rate, checks are approximately 50 ms apart; the actual inventory swap still depends on the client/server inventory transaction and network response.

## Build
Use Java 21 and Gradle, then run:

```bash
gradle build
```

The resulting mod JAR should be in `build/libs/`.

## Compatibility note
This source has not yet been compiled or tested against the exact installed Meteor build. The Meteor dependency is configured in `gradle.properties`; if the build reports an API or dependency mismatch, adjust it to the matching Meteor release/snapshot.
