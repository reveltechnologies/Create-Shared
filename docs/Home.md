<p align="center">
  <img src="https://raw.githubusercontent.com/reveltechnologies/Create-Shared/common-api/docs/images/create_shared_wiki_banner.png" alt="Create Shared Wiki" width="460" />
</p>

Welcome to the **Create Shared** documentation wiki!

**Create Shared** is a cross-loader, cross-version **Create** addon library built on **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**. It exposes a pure Java 17 `common-api` (`net.yigitguven.create_shared:common-api`) so addon authors can write their Create addon once and run it across supported Minecraft versions and mod loaders.

## API Modules (`net.yigitguven.create_shared.api`)

| Package | Description |
| --- | --- |
| `api` | `CreateSharedMod`, `CreateRegistryService`, `CreateWorldService`, `CreateIds` |
| `api.kinetic` | Kinetic blocks, block entities, stress impact/capacity, rotation context, render modes, network snapshots |
| `api.recipe` | All 15 Create recipe types (crushing, milling, mixing, compacting, pressing, cutting, splashing, haunting, deploying, sandpaper polishing, filling, emptying, item application, mechanical crafting, sequenced assembly) |
| `api.interaction` | Wrench behaviors (`WrenchBehavior`, `WrenchContext`) and Engineer's Goggles tooltips (`GoggleTooltipProvider`, `GoggleTooltipBuilder`) |
| `api.ponder` | Declarative Ponder tags (`PonderTagSpec`), scenes (`PonderSceneSpec`), and storyboards (`PonderSceneBuilder`) |
| `api.fan` | Custom Encased Fan processing types (`FanProcessingTypeSpec`) and air current queries (`AirCurrentInfo`) |
| `api.processing` | Heat levels (`HeatLevel`) and boiler heat source registration (`HeatSourceSpec`) |
| `api.logistics` | Display Link sources/targets and Mechanical Arm interaction points |
| `api.contraption` | Contraption movement and moving interaction behaviors |

## Related Links

- **[Revel Lib Wiki](https://github.com/reveltechnologies/Revel-Lib/wiki)** — Core cross-loader blocks, items, fluids, inventories, UI, and world APIs
- **[GitHub Packages](https://github.com/reveltechnologies/Create-Shared/packages)** — Maven artifacts (`net.yigitguven.create_shared:common-api`)
- **[Source Repository](https://github.com/reveltechnologies/Create-Shared)**
- **[Issues](https://github.com/reveltechnologies/Create-Shared/issues)**
- **[Discord](https://discord.gg/WE4vFTRwcV)**
