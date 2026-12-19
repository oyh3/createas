# CreateAS (Infinite Oil)

Minecraft **1.21.1 (NeoForge)** addon connecting **Create** and **Ad Astra** to automate infinite oil.

> The previous Forge 1.20.1 version is preserved on git tag `forge-1.20.1-v1.2.0`.

## Items & Fluids
- `createas:fine_obsidian_dust` (고운 흑요석 가루) — reuses `create:item/powdered_obsidian` texture with enchantment glint
- `createas:very_fine_obsidian_dust` (매우 고운 흑요석 가루) — reuses `create:item/powdered_obsidian` texture with enchantment glint
- `createas:obsidian_fluid` (액체 흑요석) — registered NeoForge fluid (`flowing_obsidian_fluid`, `obsidian_fluid_block`), reuses vanilla water fluid textures with obsidian-purple tint (`0xFF3B1B54`)
- `createas:obsidian_bucket` (흑요석 양동이) — `BucketItem` for `createas:obsidian_fluid`, reuses `ad_astra:item/oil_bucket` texture with enchantment glint

## Recipes (JEI supported via Create)
1. **Crushing (`create:crushing`)**: `create:powdered_obsidian` → `createas:fine_obsidian_dust` (250 ticks)
2. **Crushing (`create:crushing`)**: `createas:fine_obsidian_dust` → `createas:very_fine_obsidian_dust` (250 ticks)
3. **Mixing (`create:mixing`)**: `createas:fine_obsidian_dust` + `createas:very_fine_obsidian_dust` → `1000 mB createas:obsidian_fluid`
4. **Mixing (`create:mixing`)**: `1000 mB createas:obsidian_fluid` + `1000 mB minecraft:lava` → `1000 mB ad_astra:oil`
5. **Mixing (`create:mixing`)**: `createas:very_fine_obsidian_dust` + `1000 mB minecraft:lava` → `1000 mB ad_astra:oil`
6. **Filling (`create:filling`)**: `createas:obsidian_bucket` + `1000 mB minecraft:lava` → `ad_astra:oil_bucket`

## Dependencies
- Minecraft `1.21.1`
- NeoForge `21.1.x`
- Create `>= 6.0`
- Ad Astra `>= 1.16`

## Build
Requires Java 21:
```bash
./gradlew build
```
The final jar is produced at `build/libs/createas-2.0.0.jar`.
