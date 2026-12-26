# Create Shared

**Create Shared** is a cross-loader, cross-version **Create** addon library built on **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**.

It provides a pure Java 17 `common-api` so Create addon authors can write their addon once and run it across supported Minecraft versions and mod loaders without loader- or Create-version-specific code.

## Architecture

- **`common-api` branch**: Pure Java 17 API (`net.yigitguven.create_shared:common-api`) depending only on `com.reveltechnologies.revel_lib:common-api`. Zero Minecraft, loader, or Create imports.
- **Platform branches** (e.g., `1.21.1-neoforge`): Implement `CreateRegistryService`, `CreateWorldService`, Ponder plugin bridging, virtual datapack recipe generation, kinetic block/BE adapters, and Create integrations.

## API Modules

- **Core** (`net.yigitguven.create_shared.api`): `CreateSharedMod`, `CreateRegistryService`, `CreateWorldService`, `CreateIds`
- **Kinetics** (`net.yigitguven.create_shared.api.kinetic`): Kinetic blocks, block entities, stress impact/capacity, rotation context, shaft/cogwheel render modes, network queries
- **Recipes** (`net.yigitguven.create_shared.api.recipe`): All 15 Create recipe types (crushing, milling, mixing, compacting, pressing, cutting, splashing, haunting, deploying, sandpaper polishing, filling, emptying, item application, mechanical crafting, sequenced assembly)
- **Interactions** (`net.yigitguven.create_shared.api.interaction`): Wrench behaviors & goggle tooltip builders
- **Ponder** (`net.yigitguven.create_shared.api.ponder`): Declarative cross-version Ponder tag & storyboard builder
- **Fan Processing** (`net.yigitguven.create_shared.api.fan`): Custom fan processing types & air current queries
- **Processing & Heat** (`net.yigitguven.create_shared.api.processing`): Heat levels & boiler heat source registration
- **Logistics** (`net.yigitguven.create_shared.api.logistics`): Display Link sources/targets & Mechanical Arm interaction points
- **Contraptions** (`net.yigitguven.create_shared.api.contraption`): Movement & moving interaction behaviors

## Building

```bash
./gradlew build publishToMavenLocal
```

## License

Licensed under the **GNU Lesser General Public License v3.0 (LGPL-3.0)**. See [LICENSE](LICENSE).
