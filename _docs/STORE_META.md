# Store metadata — Twilight Forest & Cuisine Delight Compat

| Field | Value |
|---|---|
| Title | Twilight Forest & Cuisine Delight Compat |
| Slug | `twilight-forest-cuisine-delight-compat` (same as `displayURL` in `neoforge.mods.toml`) |
| Summary | Use Twilight Forest venison, hydra chops and berries as Cuisine Delight skillet ingredients, with cooking times, nutrition and Glowing on torchberries. |
| License | All Rights Reserved; modpack distribution allowed. Pick the All Rights Reserved entry in the CF form (its numeric id is not confirmed locally). |
| Class | Mods (CF classId 6) |
| Comments | ON |

## CurseForge categories

| Slot | Category | Reason |
|---|---|---|
| Primary | Addons (426) | The mod only exists with both hosts installed; the download decision is "can I cook Twilight Forest food in the Cuisine Delight skillet". |
| Additional | Food (436) | The change is what the skillet accepts and how long it cooks it, so the cooking shelf is the second place a player looks. |

Not proposed: Adventure and RPG (no dimension, mob, structure or progression is added), Technology, World Gen, Twilight Forest (7669) and Farmer's Delight (10754) sub-shelves (the mod consumes items from one host and writes Cuisine config for another; the Food shelf states the player-facing change directly. Whether CF accepts a sub-shelf together with its parent Addons is not confirmed locally), Utility & QoL (no screen, command or option).

## Required relations

| Type | Project | CF project id | Reason |
|---|---|---|---|
| Required dependency | Farmer's Delight | 398521 | `neoforge.mods.toml` declares it `type="required"`; Cuisine Delight is built on it. |
| Required dependency | Cuisine Delight | 893541 | The data is `cuisinedelight_config` ingredient and transform entries; without it they are not read. |
| Required dependency | The Twilight Forest | 227639 | All 14 ingredient entries are `twilightforest:*` items and both transforms point at `twilightforest:cooked_*`. |

CF ids were read from the CF Core API by slug (`farmers-delight`, `cuisine-delight`, `the-twilight-forest`) on 2026-12-07. Slug `twilight-forest` returned no project.

## Notes for the first publish

- No GitHub repository exists for this mod yet, so the body has no Source line. Add the line to the body and the CF Source field when the repo is created.
- Counts and values in the body were read from `data/cuisine_twilight_compat/cuisinedelight_config/`: 14 ingredient entries (5 meat, 9 berry) and 2 item transforms. Nutrition, size, time range and the torchberries Glowing effect match the JSON.
- "Display only" was checked in the Cuisine Delight 1.2.10 JAR: `ItemStageTransform.renderStack` is called from `CuisineSkilletRenderer` and `CookingOverlay` (both client), and nothing converts the stored stack, so no cooked meat item is produced.
- Twilight's Flavors & Delight (CF 871735) already writes four of the same entries and both transforms. The four values here were copied from that mod so load order does not change them; the body says so and names what this mod adds on its own (cooked venison, cooked meef, eight berries).
- Windows play check of the raw-to-cooked display in the skillet is still open in `STATUS.md`; the Mac kprobe confirmed the items enter the skillet.
- Gallery: at least one image of the skillet holding Twilight Forest meat or berries, or the Cuisine JEI category. Not yet produced.
