# Changelog

## [1.0.0.2] - 2026-12-27
### Changed
- Bumped `create-shared-api` to `1.0.0.2` and NeoForge `1.21.1` build to `1.0.0.2.1`.
- Updated Revel Lib dependency to `1.0.1.1` (bringing `TextureWidget` tinting, `ButtonWidget` tooltips, custom screen scrolling/inventories, and translatable labels).

## [1.0.0.1] - 2026-12-27
### Added
- **Storage / Vault API**: Added `net.yigitguven.create_shared.api.storage.VaultAccess` and `CreateWorldService.isItemVault` / `getVault` (including `getVaultColor()` support for Create: Vibrant Vaults).
- **Documentation & Tooling**: Added comprehensive developer wiki under `docs/`, Modrinth/CurseForge links, and `gradle/create-shared-runclient.gradle`.

### Changed
- Renamed common API artifact to `net.yigitguven.create_shared:create-shared-api` (`Automatic-Module-Name: net.yigitguven.create_shared.api`) to prevent JarJar module collisions with Revel Lib.

### Fixed
- Unwrapped Revel Lib `WorldAccess` and `PlayerAccess` instances in `NeoForgeCreateWorldService` so `getVault` and world queries resolve correctly at runtime.

## [1.0.0.0] - 2026-12-26
### Added
- Rebuilt Create Shared from the ground up as a pure library mod ("Revel Lib for Create").
- Added `common-api` (`net.yigitguven.create_shared:common-api`) built on `com.reveltechnologies.revel_lib:common-api:1.0.1.0`.
- Added API modules for Core, Kinetics, Create Recipes, Wrench & Goggles, Ponder, Fan Processing, Heat Sources, Logistics (Display Links & Mechanical Arm), and Contraptions.
