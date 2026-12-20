# CreateAS (Infinite Oil & Train/CRN Ponder)

Minecraft **1.21.1 (NeoForge)** addon connecting **Create**, **Ad Astra**, and **Create Railways Navigator (CRN)** to automate infinite oil and add in-game **Ponder** guides on **Train Casing** (`create:railway_casing`).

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

## Train Casing Ponder (기차 케이스 분석)
Hold `W` on **Train Casing (`create:railway_casing`)** to open two guides:
1. **기차 제작 종합 가이드 (`train_building_guide`)**: Tracks → Station → Bogeys → Train Casing → Controls/Seat/Super Glue → Two-way setup → Assemble & Schedule
2. **레일스 네비게이터(CRN) 전광판 연동 (`crn_integration_guide`)**: Uses **real CRN blocks** (`advanced_display_block`, `advanced_display`, `train_station_clock`) — Station Tags (`광역 설정 → 기차역 태그`) → Display Link + Advanced Display Block → Wrench right-click configuration (`승강장 전광판`) → On-train display (`열차 행선지` / `승객 안내용`) → 1 loop + 1-2 stations learning → Blacklist settings

## Dependencies
- Minecraft `1.21.1`
- NeoForge `21.1.x`
- Create `>= 6.0` (ships Ponder)
- Ad Astra `>= 1.16`
- Create Railways Navigator `>= 0.8`

## Build
Requires Java 21:
```bash
./gradlew build
```
The final jar is produced at `build/libs/createas-2.2.0.jar`.
