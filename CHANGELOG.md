# Changelog

## [1.0.0.5] - 2026-12-29
### Added
- **Zero-Conversion Native Vault Handler**: Added `VaultAccess.getNativeHandler()` (implemented on NeoForge `1.21.1` to return the backing `IItemHandler`) so container UIs can interact directly with Create Item Vaults without lossy `ItemStackData` round-trips.

### Changed
- Bumped `common-api` to `1.0.0.5` and NeoForge `1.21.1` build to `1.0.0.5.1`.
- Updated Revel Lib dependency to `1.0.1.5`.

## [1.0.0.4] - 2026-12-28
### Fixed
- **Full ItemStack Component Preservation**: Fixed `CreateSharedTypeConverters.fromMcItemStack` / `toMcItemStack` and `NeoForgeCreateWorldService`'s `VaultAccess` implementation stripping all item data on Minecraft 1.21.1. Now preserves full lossless `DataComponentPatch` round-trips (enchantments, stored enchantments, durability, custom names, potions, shulker contents, modded components, and `CUSTOM_DATA`) using canonical `__revel_components_snbt` serialization and active world `RegistryAccess`.

### Changed
- Bumped `common-api` to `1.0.0.4` and NeoForge `1.21.1` build to `1.0.0.4.1`.

## [1.0.0.3] - 2026-12-28
### Added
- **Create UI Helpers** (`net.yigitguven.create_shared.api.ui.CreateGui`): Added reusable Create Stock Keeper texture constants (`STOCK_KEEPER_TEXTURE`, `PLAYER_INVENTORY_TEXTURE`, `LOCKED_ACTION_BAR`), bitmap count-font & opt-in behavior presets (`applyStockKeeperCountFont`, `applyStockKeeperBehavior`), localized tooltips (`jeiSyncTooltip`, `lockButtonTooltip`), and widget helpers (`addArrowFreePlayerInventory`, `addJeiSyncButton`, `addLockButton`, `addStockKeeperSlotBg`, `addScrollbarThumb`).

### Changed
- Bumped `common-api` to `1.0.0.3` and NeoForge `1.21.1` build to `1.0.0.3.1`.
- Updated Revel Lib dependency to `1.0.1.2`.

## [1.0.0.2] - 2026-12-27
### Changed
- Bumped `common-api` to `1.0.0.2` and NeoForge `1.21.1` build to `1.0.0.2.1`.
- Updated Revel Lib dependency to `1.0.1.1` (bringing `TextureWidget` tinting, `ButtonWidget` tooltips, custom screen scrolling/inventories, and translatable labels).

## [1.0.0.1] - 2026-12-27
### Added
- **Storage / Vault API**: Added `net.yigitguven.create_shared.api.storage.VaultAccess` and `CreateWorldService.isItemVault` / `getVault` (including `getVaultColor()` support for Create: Vibrant Vaults).
- **Documentation & Tooling**: Added comprehensive developer wiki under `docs/`, Modrinth/CurseForge links, and `gradle/create-shared-runclient.gradle`.

### Changed
- Added `Automatic-Module-Name: net.yigitguven.create_shared.api` to `common-api` to prevent JarJar module collisions with Revel Lib.

### Fixed
- Unwrapped Revel Lib `WorldAccess` and `PlayerAccess` instances in `NeoForgeCreateWorldService` so `getVault` and world queries resolve correctly at runtime.

## [1.0.0.0] - 2026-12-26
### Added
- Rebuilt Create Shared from the ground up as a pure library mod ("Revel Lib for Create").
- Added `common-api` (`net.yigitguven.create_shared:common-api`) built on `com.reveltechnologies.revel_lib:common-api:1.0.1.0`.
- Added API modules for Core, Kinetics, Create Recipes, Wrench & Goggles, Ponder, Fan Processing, Heat Sources, Logistics (Display Links & Mechanical Arm), and Contraptions.
