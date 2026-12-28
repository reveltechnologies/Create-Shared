# Changelog

## [1.0.0.4] - 2026-12-28
### Fixed
- **Full ItemStack Component Preservation**: Fixed `CreateSharedTypeConverters.fromMcItemStack` / `toMcItemStack` and `NeoForgeCreateWorldService`'s `VaultAccess` implementation stripping all item data on Minecraft 1.21.1. Now preserves full lossless `DataComponentPatch` round-trips (enchantments, stored enchantments, durability, custom names, potions, shulker contents, modded components, and `CUSTOM_DATA`) using canonical `__revel_components_snbt` serialization and active world `RegistryAccess`.

### Changed
- Bumped `common-api` to `1.0.0.4` and NeoForge `1.21.1` build to `1.0.0.4.1`.

## [1.0.0.0] - 2026-12-26
### Added
- Rebuilt Create Shared from the ground up as a pure library mod ("Revel Lib for Create").
- Added `common-api` (`net.yigitguven.create_shared:common-api`) built on `com.reveltechnologies.revel_lib:common-api:1.0.1.0`.
- Added API modules for Core, Kinetics, Create Recipes, Wrench & Goggles, Ponder, Fan Processing, Heat Sources, Logistics (Display Links & Mechanical Arm), and Contraptions.
