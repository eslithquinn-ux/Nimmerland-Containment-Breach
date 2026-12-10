# 0.2.2-alpha
Experimental local testing only. Original MIT assets and species restored. Both stones use the actual MegaStone class through reflection, with components and held-item remaps. Modern Mega Showdown object mappings replace legacy scripts. Original custom move scripts retained, but their Java registration, admin combat/stat overrides, commands, spawn toggle and bridge mixins are not ported. Natural spawning disabled pending toggle implementation. Admin stone omitted from creative tab; this is not an access-control mechanism. Do not deploy on public SMP. Build and runtime untested. Update build.gradle version to 0.2.2-alpha.

## 0.2.7-alpha
Moved both Mega Stone battle scripts to Cobblemon 1.8.4 native held_items registry. This registry is consulted before the Dex item cache. Retained existing Mega Showdown transformation definitions and Java remaps. Exact namespaced species names verified from PokemonSpecies bytecode. Runtime testing pending.

## 0.2.8-alpha: Mega Showdown 1.4 compatibility

- Updated the required Mega Showdown version range from `[1.3.3,1.3.4)` to `[1.4,1.5)`, matching the Nimmerland server and Project Nimmermore target (Minecraft 1.21.1, NeoForge 21.1.265, Cobblemon 1.8.4).
- Audited the **actual NeoForge Mega Showdown 1.4 / Cobblemon 1.8.4 JARs**: `com.github.yajatkaul.mega_showdown.item.custom.mega.MegaStone(Item.Properties)`, `mega_showdown:registry_type_component`, `mega_showdown:registry_location_component`, and `CobblemonHeldItemManager.registerRemap(Item,String)` still exist. The two stone item registrations, native Cobblemon held-item definitions, Showdown remaps, and per-species Mega definitions are therefore retained.
- Added CI checks for packaging both stones, Mega mappings, species and models. This is a **build/integrity** check, not an in-game Mega Evolution test.
- Kept the standalone mod ID `missingno`; there is deliberately **no hard dependency** on `nimmermore`, allowing both mods to coexist without creating a circular dependency.

### Install / test
Install the `0.2.8-alpha` JAR on both client and server alongside Mega Showdown **1.4+1.8.4+1.21.1-release**, Cobblemon **1.8.4**, NeoForge **21.1.265**, and Nimmermore. Remove the older Containment Breach JAR first; never load two versions at once. Test giving both MissingNo variants and their respective stones, opening a battle, Mega Evolving, then reverting. Verify visuals and held-item retention on both client and server. Report any battle errors with `latest.log`.

**Known limitations retained from earlier alpha ports:** original custom moves, admin combat overrides, commands and configurable wild-spawn toggles were not yet fully ported. Compilation alone does not establish that these mechanics work.
