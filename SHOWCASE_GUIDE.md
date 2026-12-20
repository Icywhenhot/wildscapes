# Wildscapes Showcase: Recording Guide

Work top to bottom. Each chapter has: **what to say**, **shots to grab**, and **setup** (commands, items). Tick the boxes as you film.

Everything here was checked against the repo (branch `26.3-neo`). Anything I couldn't confirm from the code is marked **(verify)**.

---

## Suggested video structure

| # | Chapter | Why here |
|---|---|---|
| 0 | Cold open | Hook with the best 10 seconds |
| 1 | The swamp biome | Sets the mood and the world everything lives in |
| 2 | Cypress trees and the wood set | The first "new thing" you touch |
| 3 | Pav shrooms | Glow and healing, easy visual win |
| 4 | Swamp ambience (duckweed, rushes, moss, fog) | The quiet details |
| 5 | Swamp mobs | Danger arrives |
| 6 | Swamp villages (live and derelict) | Civilization on stilts |
| 7 | Frogs, frog legs, frog stew | Short and charming, a breather |
| 8 | Cauldron, soups, bonfires | First real mechanic |
| 9 | Witches, the ritual and the Abomination | The tone turns dark |
| 10 | Witch camp | The big structure |
| 11 | Soul Harvest | Your showpiece, the climax |
| 12 | Loot and gear (Mirelash, necklace, enchants, potions) | The payoff for the climax |
| 13 | Cosmetics (mud bricks, trims, banners, paintings) | Cooldown / builder section |
| 14 | Outro | Config, advancements, credits |

You can swap 12 and 13 if you'd rather end on gear than on builds.

---

## 0. Before you record (setup checklist)

- [ ] Fresh world on a seed with a **big vanilla swamp** nearby (the mod's content targets `minecraft:swamp`; it does **not** touch mangrove swamp)
- [ ] Creative flyover for establishing shots, then switch to survival-style for the mechanics
- [ ] **Fog**: on by default, `visuals.swampFog` and `visuals.swampFogStrength` (0..1) in `config/wildscapes.json`. Film the fog at full strength, and in rain (fog thickens with rain)
- [ ] **Mob models**: `visuals.mobModels` is `AUTO` / `REDESIGNED` / `VANILLA`. Pick `REDESIGNED` for filming so you show the new witch, bogged, illusioner and slimes. Consider a quick A/B at the end (**verify** what AUTO does in your pack)
- [ ] Shader + resource pack in the pack: do a test of the **Pav shroom glow** and the **Abomination glow** under your shaders before the real shoot
- [ ] Set time with `/time set` for each scene (listed below)
- [ ] Gamerule `doDaylightCycle false` while shooting so lighting stays consistent between takes
- [ ] Useful config for filming: `swamp.drownedRarity`, `swamp.daylightSlimeRarity` (lower number = more common, **verify** direction), `swamp.witchRituals`, `soul_harvest.*`, `abomination.pounceDamage`
- [ ] Creative tab **"Wildscapes"** exists. Take one clean shot of the whole tab scrolled through, it makes a nice "everything in the mod" montage

**Useful commands**
```
/locate structure wildscapes:swamp_village
/locate structure wildscapes:witch_camp
/place structure wildscapes:swamp_village
/place structure wildscapes:witch_camp
/wildscapes ritual          (op only: forces a witch ritual near you)
/give @s wildscapes:merchants_guide
/summon wildscapes:abomination
```

---

## 0. Cold open (15 to 30 seconds)

Quick-cut montage, no talking, music only. Grab one beat from each of: fog rolling over cypress roots, glowing pav shrooms at night, stilted village at dusk, the Abomination mid-pounce, the Cauldron of Souls erupting, a Mirelash swing across water.

Then a title card, then chapter 1.

---

## 1. The swamp biome

**What to say:** This mod is a swamp overhaul. It reworks the vanilla swamp from the ground up: new trees, new plants, new mobs, new structures. Everything else in the video lives here.

**Shots**
- [ ] Wide drone/elytra flyover at golden hour, vanilla swamp edge to modded swamp so the contrast is visible (the vanilla swamp oaks are removed or heavily reduced, replaced by cypress)
- [ ] Low angle at water level, boat drifting between cypress trunks
- [ ] Rain + fog shot
- [ ] Night shot with pav shrooms glowing along the banks

**Setup:** Daytime for flyover, `/time set 13000` for the dusk and night shots.

---

## 2. Cypress trees and the wood set

**What to say:** Imported hand-built tree templates replace the old swamp oaks. They come in several flavours, and they are not just decoration, they change how the landscape feels.

**Shots**
- [ ] **Land trees**: 11 hand-built variants. Walk through a group and let the camera look up through the canopy
- [ ] **Water trees**: 8 variants rooted in the water. Boat shot passing between them
- [ ] **Root clusters** ("on water roots", 3 variants) breaking the water surface
- [ ] **Fallen logs** (3 variants) in the shallows and on land
- [ ] **Saplings**: plant a cypress sapling on **mud or clay, even underwater**, and show it still grows (this is a mod rule, it's in the guide book too). Use bone meal for a time-lapse
- [ ] **Hand-placed build with the wood set**: log, stripped log, wood, stripped wood, planks, leaves, stairs, slab, fence, fence gate, door, trapdoor, button, pressure plate, shelf, sign, hanging sign. One slow pan across a small cypress cabin that uses all of them
- [ ] **Boat and chest boat**: craft one and sail through the trees (cypress boat has its own boat type)

**Heads up:** The sign, hanging sign and boat **item models** are still vanilla oak placeholders, and the shelf texture is a recolour. Avoid inventory close-ups of those, or show them only on the placed block / on the water.

**Setup:** `/give @s wildscapes:cypress_sapling`, mud blocks, a boat.

---

## 3. Pav shrooms (the glowing mushrooms)

**What to say:** Glowing mushrooms that grow along banks and up tree trunks. They aren't only pretty. Stand near them while hurt and they slowly heal you.

**Facts to hit**
- Two forms: ground mushroom and **shelf mushroom** that clings to trunks
- Heal **0.5 health every 2.5 seconds** while you're within about 3 blocks and below max health (and not already regenerating)
- They're an ingredient in **frog leg stew** (see chapter 7)

**Shots**
- [ ] Night, all lights off, camera moving slowly past a shroom-covered trunk
- [ ] Hurt yourself (`/damage @s 8`) and walk up to a patch, show the hearts refilling in the HUD
- [ ] Close-up macro of a single shroom
- [ ] Shelf shrooms on a cypress trunk with the glow reflected in the water

**Setup:** `/time set 14000`, drop to 4 hearts, turn off shaders for one take and on for another.

---

## 4. Swamp ambience: duckweed, rushes, moss carpet, fog

**What to say:** A bunch of small systems that make the swamp feel alive.

### Duckweed
- Floats on water, **slows you when you wade through it** (a gentle drag, not cobweb-style), drops only with shears
- [ ] Shot: boat or swimming through a thick mat, ripple trailing behind
- [ ] Shot: sprinting on shore vs. wading through weed, side by side

### Rushes and short rushes
- Grow **both in the water and along the shore**, thicker toward the waterline
- [ ] Shot: reeds swaying at the water edge, golden hour

### Draping moss carpet
- Place a normal moss carpet on a ledge or wall and it **slowly grows draping strands over the open edges** (about 9 minutes total, short stage then long). It retracts if you build against that side
- [ ] Shot: **time-lapse**. Place the carpet, then `/time add` or `/gamerule randomTickSpeed 100` to show it growing short then long
- [ ] Shot: a mossy ruin or porch covered in drapes, light shafts through it
- **Note:** only player-placed carpet drapes. Natural moss stays vanilla

### Marsh fog
- Client-side fog that fades with altitude and thickens in rain
- [ ] Shot: climb a hill or fly up and show the fog **thinning out with height**
- [ ] Shot: walking into the biome edge to show the fog easing in rather than popping

**Setup:** Shears, a stack of moss carpet, `/gamerule randomTickSpeed 200` (reset after).

---

## 5. Swamp mobs (ambient)

**What to say:** The swamp is no longer a safe place after dark, and even daytime has surprises.

- **Drowned in the swamp**: they spawn in shallow swamp water (vanilla's depth requirement was dropped), and the guide says they climb out at night. Tridents are worth fighting for
  - [ ] Shot: drowned silhouettes emerging at dusk, fog behind them
- **Daylight slimes**: small slimes spawn in the swamp **in broad daylight**
  - [ ] Shot: a slime hopping through sunny reeds
- **Slime merging**: tiny slimes find each other and **merge back into bigger ones** (configurable, `swamp.slimeMerging`)
  - [ ] Shot: split a big slime with a sword, then **stand back and film the bits crawling back together**. Time-lapse friendly
- **Bogged**: skeleton variant (redesigned model if enabled)
  - [ ] Shot: bogged shooting poison arrows from a bank
- **Swamp-born pillagers and vindicators**: illagers spawned in swamp biomes use a **swamp skin**
  - [ ] Shot: side by side, a normal vindicator and a swamp one **(verify)** where they appear naturally (patrols, witch camp)
- **Redesigned witch, illusioner, slime** models
  - [ ] Shot: turntable-style close-ups on each with the config set to `REDESIGNED`, then a quick cut to vanilla for comparison

**Setup:** Spawn eggs or `/summon`. `/time set 13000` for drowned. Use a sword for the slime merge test.

---

## 6. Swamp villages (live and derelict)

**What to say:** Villages built on stilts over the water, with their own boardwalks, houses and workstations. And about one in 25 is abandoned.

**Facts to hit**
- **Jigsaw-built**, generated over open water (not just on land)
- **Cypress stilts** run down to the lakebed under every house and lamp
- Boardwalk streets, lamps, town square, workhouses and **corrals on the water** for animals
- **Villagers** live in the houses with profession blocks built in
- **Derelict variant**: roughly **1 in 25** villages is abandoned (24:1 weight). Same layout, but sunken, overgrown with vines and moss carpet, with **zombie villagers** inside. Cure them and the town comes back to life (job sites and beds survive on purpose)
- The village bubble blocks hostile spawns around it (even derelict ones)
- Chest loot inside: armorer, cartographer, fisher, fletcher, house, mason, tannery and temple loot tables

**Shots**
- [ ] **Aerial** flyover of a live village at dawn
- [ ] **Walking the boardwalk** at eye level, villagers going about their day
- [ ] **Under the water**: dive and film the stilts running down to the lakebed
- [ ] **Interior shots** of a few houses and workstations
- [ ] **Derelict village** in the fog: sunken boardwalks, vines, drooping moss, a zombie villager at a window
- [ ] **Cure a zombie villager** (golden apple + weakness) and show the village waking up
- [ ] **Merchant's Guide**: see below

**Setup:** `/locate structure wildscapes:swamp_village` several times (about 1 in 25 is derelict. `/place structure wildscapes:swamp_village_derelict` should force one, **verify**). Bring golden apples and a splash of weakness for curing.

### Merchant's Guide (book item)
- Buyable from a villager for 8 emeralds, and in the wandering trader's pool
- In-world book with notes on biomes, structures, mobs and items in the mod's own voice
- [ ] Shot: open the book, flip through the **Cauldron**, **Cypress**, **Pav Shroom** and **Abomination** pages. It doubles as a great visual summary of the mod

---

## 7. Frogs: legs and stew

**What to say:** Frogs now drop **frog legs**, which finally gives them a purpose. Cook and craft with them.

- **Frog legs** drop 1 or 2 per frog (toggle `swamp.frogLegDrops`)
- **Frog leg stew** (shapeless): pav shroom + frog legs + carrot + potato + bowl
  - Gives **Jump Boost II for 20 seconds** on eating (400 ticks)
  - Stack size 1, returns the bowl
- Guide note: *"Fry the legs with a pinch of salt."* **(verify)** whether there is a smelting/campfire recipe for legs. I found no cooked-leg item, so don't claim one
- Vanilla stews (mushroom, rabbit, beetroot, suspicious) now **eat faster** and **stack to 8**. Potions stack to 8 too. Mention it as a quality-of-life tweak

**Shots**
- [ ] Frog on a lily pad / mud bank, hopping and eating a slime (vanilla behavior, nice B-roll)
- [ ] Kill a frog (off-camera cutaway is fine), legs pop out
- [ ] **Crafting table** recipe shot, ingredients laid out
- [ ] Eat the stew, show **Jump Boost** icon, then jump up a cliff
- [ ] Comparison: normal jump vs. stew jump

**Setup:** Spawn frogs or find them in the swamp. Have carrots, potatoes, bowls ready.

---

## 8. Cauldron, magic soup and bonfires

**What to say:** Cauldrons actually cook now. Put a fire under one and it boils.

### How it works
1. Use the **normal vanilla cauldron**. Place a **lit campfire, soul campfire or a Wildscapes bonfire** under it. When it's heated and filled, it swaps to the boiling look
2. Add **nether wart** to start a brew (required base)
3. Toss in ingredients. Each maps to a soup effect:
   - Sugar = Speed, Rabbit's Foot = Jump Boost, Blaze Powder = Strength, Glistering Melon = Instant Health, Spider Eye = Poison, Ghast Tear = Regeneration, Magma Cream = Fire Resistance, Pufferfish = Water Breathing, Golden Carrot = Night Vision, Phantom Membrane = Slow Falling, Fermented Spider Eye = Weakness, Slime Ball = Slowness, Glowstone Dust = Glowing
4. Up to **3 effects**. **Repeat an ingredient to deepen it** (to level II for speed/jump/strength/healing/poison/regen/slowness)
5. **Stir with the Ladle** (recipe: copper ingot + stick + plank), it takes about 30 seconds of mixing
6. Scoop with a **bowl** to get **Magic Soup**: eats fast, stacks to 8, returns the bowl. Eating a second bowl of the same effect **deepens it**
- If the fire goes out, the brew **cools permanently** (it keeps its effects but takes no more ingredients)

### Other cauldron uses (from the guide book)
- **Dye the water**, **dip leather**, **pour in potions to wet arrows** (swamp-folk trick)

### Bonfire and Soul Bonfire
- Decorative, always lit (iron-campfire look). Count as a cauldron heat source. Soul sand version burns **blue**

**Shots**
- [ ] Cauldron placed on a campfire, **water bubbling** with the custom bubble particles
- [ ] **Nether wart goes in**, then ingredient splash particles, one shot per ingredient
- [ ] **Ladle stirring** with the spoon motion (close-up)
- [ ] Scoop soup with a bowl, the **animated soup bowl item** in the inventory
- [ ] Eat a three-effect soup and show the effect icons
- [ ] **Boil sound** matters, record clean audio near the pot with ambient low
- [ ] Bonfire vs soul bonfire side by side at night
- [ ] Dye the water, dip leather armor
- [ ] Take the advancement **"Cooking is my passion"** (cook and collect a bowl)

**Setup:** Cauldron, campfire, water bucket, nether wart, sugar, rabbit's foot, blaze powder, ladle, bowls.

---

## 9. Witches, the ritual and the Abomination

**What to say:** Witches in the swamp are more than potion-throwers. Now and then, they gather for a ritual, and what they summon is the mod's signature mob.

### The ritual
- Witches occasionally gather around a **frog**, chant for about 10 seconds with spell particles, and then the frog is replaced by an **Abomination of the Witches**
- Up to 8 witches join. A ritual won't start if an abomination is already nearby
- Toggle: `swamp.witchRituals`
- **Force it**: `/wildscapes ritual` (op only)
- [ ] Shot: witches circling a frog, particles building, **flash and residue splat at the climax**, the abomination standing where the frog was

### The Abomination (boss-like mob)
- **Pounce** is its main attack, from up to **16 blocks**. It winds up, turns to face you, then leaps. Direct hit = **12 damage (6 hearts)**
- Leaves **residue clouds** along the jump arc and at the landing point, each with a random potion effect, glowing in the colour of that potion
- **Tongue** is the repositioning tool, used when you're in water, over 12 blocks away, or outside its residue. It **pathfinds around cover** and **grasps and drags you** toward its mouth (2 chip damage ticks while held)
- Melee still works up close
- **Anchored** to where it spawned (about 10 block leash), but chases you freely
- **Drops the Abomination Tongue** (used to repair the Mirelash)

**Shots**
- [ ] **Hero turntable** of the model in daylight (glowing skin cycle is animated, 10 frames)
- [ ] **Pounce slow-mo**: wind-up, leap, landing, residue
- [ ] **Tongue grasp** around a tree trunk or corner, show it bending around cover
- [ ] **Hiding in a boat or water**, the tongue snapping out
- [ ] Residue clouds, close-up on the particle colours and the glow in the dark
- [ ] The **Abomination spawn egg** in the creative tab
- [ ] Fight sequence with a **shield and a bow**

**Setup:** `/wildscapes ritual` near some witches (spawn them or use a witch hut). Diamond gear, shield, golden apples. `/summon wildscapes:abomination` for the solo mob shots.

---

## 10. The Witch Camp

**What to say:** Deep in the swamp, on dry land, witches have built a camp around a huge cauldron. It's a proper multi-room structure, and it has a dungeon under it.

**Facts to hit**
- Spawns on **swamp land**, common-ish (spacing 34 chunks apart-ish in the structure set)
- **Layout**: central plaza with a cauldron, inner and outer squares, cabins, hideouts (trapdoor huts), shooting ranges, cookpot, pens with **captured villagers and zombie villagers**, pumpkin patch yards, lamp posts
- **Guards**: exactly **1 abomination, 2 vindicators, 2 witches** at the centre. Squares have random witches, vindicators and pillagers
- **Dungeon underneath**: shaft behind a trapdoor hut leads to cells and a **loot room**. A villager and a zombie villager are locked in the cells
- **Loot**: standard chests in cabins. Dungeon chests/barrels and the decorated pots give **rarer loot**, including Magic Soup, Incendiary Bottles, ominous bottles, a skull banner pattern, Wild trim templates and more
- **Cartographer trade**: 14 emeralds + a compass for a **Witch Camp Map**
- The Merchant's Guide lists the camp ("Huts round a big cauldron, deep in the marsh. Keep your distance.")

**Shots**
- [ ] **Aerial establishing**, then drop in at the plaza
- [ ] **Walk-through** a cabin, the shooting range, the cooking pot
- [ ] **The pens** with captive villagers
- [ ] **Trapdoor hut to dungeon descent** (ladders, cells, loot room), headlamp-style dark lighting
- [ ] **Pillagers/witches reacting** as you approach
- [ ] **Cartographer map**: buy it, open the map, and follow it to the camp
- [ ] **Merchant's Guide** page for the camp

**Setup:** `/locate structure wildscapes:witch_camp`. Strong gear, because the guards are real.

---

## 11. Soul Harvest (the raid)

**What to say:** This is the mod's big encounter, a raid-style event in the witch camp. It starts at the **Cauldron of Souls**, and the bonfires around it are the spawn points.

### How it works
- **Trigger**: be within **16 blocks** of an idle Cauldron of Souls **with Bad Omen** (from an Ominous Bottle I to V). **Omen level = difficulty**
- **Wind-up**: a **15-second** build with the bar filling and all bonfires lighting
- **Raid**: **1-2 Bonfires of Summoning** light at a time and rotate about every 15-21 seconds, spawning mobs. A **boss bar** with the Soul Harvest icon shows progress
- **Empowered mobs**: about **15% chance** (with pity after 3 misses) that a spawn is empowered, with **double health and double damage** and glowing visuals
- **Abomination** appears as part of higher omens (exactly one at levels I to III, one with a 50% shot at a second at IV to V)
- Mob cap of **15 alive** at once
- **Your kills fill the bar**. Mob and environment kills are lost souls
- **Win**: the cauldron opens its lid (to the highest angle), **rewards** every nearby player. **Repeatable** with another omen
- **Loot**: Elasticity and Slime Snare books, Illusionist Necklace, skull banner pattern, Wild trim template, emeralds, diamonds, golden apples and more

**Shots**
- [ ] **Cauldron of Souls**, dark swirl, closed grate. Then wake-up: **lid opens**, souls rise
- [ ] **Ominous bottle drink** next to the cauldron (the trigger)
- [ ] **Bonfires of Summoning** igniting one by one
- [ ] **Boss bar** filling with the raid icon next to it
- [ ] **Wide shot of the horde** emerging, empowered mobs glowing
- [ ] **Abomination entering the fight**
- [ ] **Soul trail particles** flying to the cauldron on each kill
- [ ] **Victory**: lid opens wide, **loot fountain**, the "Soul Harvest - Victory" toast
- [ ] The **advancement** "It's time to harvest"
- [ ] Tier comparison: quick cut of **Omen I** vs **Omen V** wave size

**Setup:** Ominous bottles (`/give @s minecraft:ominous_bottle[minecraft:ominous_bottle_amplifier=4]` for V, **verify** syntax on 26.x), best gear, a defended arena. Consider recording this one **twice** and cutting the best fight.

---

## 12. Loot and gear

### Mirelash (grapple-whip)
- Craftable: iron ingot, 2 slime balls, abomination tongue, copper ingot (shaped). Durability 64, repaired with an **Abomination Tongue**
- Right click throws a hook you can **swing from** across water. Melee attack has about **10 block reach**
- Enchantments: **Elasticity** (reach x2 at I, x3 at II), **Slime Snare** (sticks the target in place for a few seconds)
- [ ] Shots: swing across a lake, pull a mob off a ledge, a snared mob stuck in place, the hook landing sound

### Jump enchantments (boots/leggings)
- **Multi Jump** (boots, up to II): extra jumps in midair, **two** at level II
- **Empowered Jump** (leggings): **crouch to charge**, release to launch, longer charge = higher (up to about 2 blocks of extra height, full charge at about 9 seconds)
- [ ] Shots: air-jump up a cliff with particle puffs, crouch-charge and launch with the charge sound

### Illusionist Necklace and the Illusioner
- **Illusioner** has a new mirage ability: it **clones an ally mob** with the Mirage effect, so half the crowd isn't real
- **Necklace** drops from illusioners (default 100%), or from Soul Harvest. **Hold it and crouch** and mobs lose track of you, damage is blocked, and you can slip through walls. It drains durability and **mobs see through it after about 30 seconds** (config). Works on the **Warden** too (unless set otherwise)
- [ ] Shots: sneaking past a zombie crowd, crouching next to a Warden, phasing through a wall with the screen effect
- Advancement: **"Now you see me, now you don't"**

### Potions
- **Mirage** (brew: awkward potion + ender pearl), **Resistance** (awkward potion + turtle egg), **Gnashing** (spawns evoker fangs under whoever drinks it, faster at higher levels). Gnashing has no brew-from-scratch recipe, only upgrades (redstone, glowstone, gunpowder), so you get the base potion from loot
- All three have **normal, long, strong, splash and lingering** versions plus **tipped arrows** for Gnashing, Mirage, Resistance
- **Incendiary Bottle** and **Incendiary** effect: a throwable that sets the ground on **incendiary fire**
- [ ] Shots: brewing stand lineup, a Gnashing splash on a mob with fangs erupting, an incendiary bottle burning a patch of ground

### Quick flex of rare drops
- Spell and Viscose trims, slime and spirit banner patterns (see chapter 13)

---

## 13. Builder section: cosmetics

### Dyed mud bricks
- **16 dye colours** of mud bricks, plus chiseled, stairs, slabs and walls in each
- **Right-click a mud brick block with dye** to recolour it in place (the swamp folk do this on their own walls)
- Stonecutter and crafting-with-dye recipes for every variant
- [ ] Shots: a **rainbow wall** being dyed block by block, a finished build in two or three colours, the creative tab grid

### Armor trims
- **Spell** and **Viscose** trim templates (found in witch camp chests and the Soul Harvest reward)
- Duplicate: **Spell** costs diamonds + an amethyst block, **Viscose** costs diamonds + a slime block
- [ ] Shots: a turntable of armor with each trim, in daylight and in the fog

### Banner patterns
- **Slime** pattern (paper + slime ball) and **Spirit** pattern (paper + ghast tear)
- [ ] Shots: a banner wall showing each pattern in a few colours

### Paintings
- **Abomination** and **Swamp Night** (2x2), both by Icy
- [ ] Shot: hang them in a build

### Other decorative blocks
- **Bonfire** and **Soul Bonfire**, **Moss Carpet / Hanging Moss**

---

## 14. Outro

- [ ] **Config tour**: open `config/wildscapes.json` and show the knobs (necklace, soul harvest, abomination damage, swamp rarity, fog, mob models)
- [ ] **Advancements**: the three mod advancements
- [ ] Compatibility notes if you want them (GeckoLib is required, Icy's Lib provides the guide book)
- [ ] **Credits**: Goozt for block/item models and textures
- [ ] End card with a final **sunrise over the swamp**, camera tilting up from the water

---

## Appendix A: Shooting tips

- **Golden hour + fog** is the money shot for this mod. Film exteriors in the first 10 minutes of dawn and the last of dusk (`/time set 23000` and `/time set 12500`)
- **Night shots**: the pav shrooms and the Abomination's glow only read in the dark. Turn the gamma down
- **Water shots**: wait for the water to clear after you leave a splash. Duckweed ripples sell the scene
- **Particle close-ups** (cauldron bubbles, residue, soul trails) look best with **a locked-off camera at 60fps**, then slowed to 50% in the edit
- **Audio**: record the cauldron boil, Abomination croaks, Mirelash whip and the Soul Harvest horn clean with music off. The mod has custom sounds for most of them
- **Combat shots**: use creative, **spawn the mob, then switch to survival** so health is real and the hit-flash and damage numbers look natural

## Appendix B: Things I could not confirm (check in-game before you film)

- Where the base **Gnashing** potion comes from (no brewing recipe for it, probably loot, see `loot_table/gameplay/gnashing.json`)
- Whether **frog legs can be cooked** (I found a stew but no cooked-legs item)
- Whether `/place structure wildscapes:swamp_village_derelict` works as written
- What **`mobModels: AUTO`** picks in your modpack
- The direction of the rarity numbers for drowned and daylight slimes
- The **ominous bottle command syntax** on 26.x
