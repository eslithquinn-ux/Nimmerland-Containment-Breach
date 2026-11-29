# 0.2.2-alpha
Experimental local testing only. Original MIT assets and species restored. Both stones use the actual MegaStone class through reflection, with components and held-item remaps. Modern Mega Showdown object mappings replace legacy scripts. Original custom move scripts retained, but their Java registration, admin combat/stat overrides, commands, spawn toggle and bridge mixins are not ported. Natural spawning disabled pending toggle implementation. Admin stone omitted from creative tab; this is not an access-control mechanism. Do not deploy on public SMP. Build and runtime untested. Update build.gradle version to 0.2.2-alpha.

## 0.2.7-alpha
Moved both Mega Stone battle scripts to Cobblemon 1.8.4 native held_items registry. This registry is consulted before the Dex item cache. Retained existing Mega Showdown transformation definitions and Java remaps. Exact namespaced species names verified from PokemonSpecies bytecode. Runtime testing pending.
