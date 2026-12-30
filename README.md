# Flame Sweeping (UNOFFICIAL)

Bring Fire Aspect V to your Fabric 1.21.1 server. A fully charged sweeping sword attack can ignite both the main target and nearby enemies for four seconds per level, up to 20 seconds at level V.

Minecraft 1.21.1 already ignites nearby targets with Fire Aspect II. This port raises the vanilla limit from II to V and retains the original mod's broader ignition behavior.

## How to play

Hold a sword and use `/enchant @s minecraft:fire_aspect 5` with command permissions. Stand on the ground, let your attack cooldown fill and strike without sprinting.

The original damage hook checks the attacker's main hand when player-attributed damage reaches a living target. This can ignite targets outside a sword sweep, including indirect hits. Keep that in mind on PvP servers.

## Installation

Use Fabric Loader 0.16.14 or later with Java 21. No separate Fabric API installation is required. Tested on a dedicated server with the default enchantment definitions. Packs that change the Fire Aspect translation key may interfere with the level increase.

## Credits

Unofficial port of [Flame Sweeping by HO-Artisan and Chemiofitor](https://modrinth.com/mod/flame-sweeping). Based on [upstream 2.1 under MIT](https://github.com/HO-Artisan/FlameSweeping/tree/4027cec9b5f0517cd9487ecd8c28b2227e79ac96). [Port source and issues](https://github.com/JustHari01/Flame-Sweeping-1.21.1-Fabric-Port).

AI tools assisted with porting, testing, icon design and documentation.

## Build

Use Java 21 and Gradle 8.14.3. Run `gradle build` to produce the remapped server JAR in build/libs.
