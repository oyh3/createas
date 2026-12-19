# CreateAS (Infinite Oil)

Minecraft **1.20.1 (Forge)** addon connecting **Create** and **Ad Astra** to automate infinite oil.

## Items
- `createas:fine_obsidian_dust` (고운 흑요석 가루) — reuses `create:item/powdered_obsidian` texture with enchantment glint
- `createas:very_fine_obsidian_dust` (매우 고운 흑요석 가루) — reuses `create:item/powdered_obsidian` texture with enchantment glint
- `createas:obsidian_bucket` (흑요석 양동이) — reuses `ad_astra:item/oil_bucket` texture with enchantment glint (stack size 1)

## Recipes (JEI supported via Create)
1. **Crushing (`create:crushing`)**: `create:powdered_obsidian` → `createas:fine_obsidian_dust` (250 ticks)
2. **Crushing (`create:crushing`)**: `createas:fine_obsidian_dust` → `createas:very_fine_obsidian_dust` (250 ticks)
3. **Crushing (`create:crushing`)**: `createas:very_fine_obsidian_dust` → `createas:obsidian_bucket` (250 ticks)
4. **Mixing (`create:mixing`)**: `createas:very_fine_obsidian_dust` + `1000 mB minecraft:lava` → `1000 mB ad_astra:oil`
5. **Filling (`create:filling`)**: `createas:obsidian_bucket` + `1000 mB minecraft:lava` → `ad_astra:oil_bucket`

> Note: `createas:obsidian_bucket` is an item representing the crushed liquid (not a placeable Forge fluid). Create's Spout (`create:filling`) only supports item outputs, so filling turns it into `ad_astra:oil_bucket` while mixing outputs `ad_astra:oil` directly.

## Dependencies
- Minecraft `1.20.1`
- Forge `47.x`
- Create `>= 0.5.1`
- Ad Astra `>= 1.15`

## Build
Requires Java 17:
```bash
./gradlew build
```
The final jar is produced at `build/libs/createas-1.1.0.jar`.
