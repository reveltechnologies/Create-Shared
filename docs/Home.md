<p align="center">
  <a name="create-shared-wiki-banner"><img src="https://raw.githubusercontent.com/reveltechnologies/Create-Shared/common-api/docs/images/create_shared_wiki_banner.png" alt="Create Shared Wiki" width="460" /></a>
</p>

# Create Shared Documentation

**Create Shared** is a cross-loader, cross-version Minecraft library mod for **Create** addons, built on **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**. It exposes a pure Java 17 `common-api` (`net.yigitguven.create_shared:create-shared-api`) so addon authors can write their Create addon once and run it across supported Minecraft versions and mod loaders without loader- or Create-version-specific code.

> **New to Create Shared?** Start with [Getting Started](Getting-Started) or jump right in with the ready-to-build [create-shared-mod-template](https://github.com/reveltechnologies/create-shared-mod-template) (includes example items, kinetic machine, Create recipes, Ponder scene, and `./gradlew runclient` support).

---

## What Are You Trying to Build?

| Goal | Go To |
| :--- | :--- |
| Set up Gradle, mod metadata, `CreateSharedMod`, and `CreateRegistryService` | [Getting Started](Getting-Started) |
| Query RPM, stress, overstressed state, heat, goggles, wrench, or use `CreateIds` | [Create World & IDs](Create-World-and-Ids) |
| Register kinetic blocks, kinetic block entities, stress values, and rotation ticks | [Kinetics & Block Entities](Kinetics-and-Block-Entities) |
| Add crushing, milling, mixing, pressing, sequenced assembly, or mechanical crafting recipes | [Create Recipes](Create-Recipes) |
| Add custom Wrench behaviors or Engineer's Goggles tooltips | [Wrench & Goggles](Wrench-and-Goggles) |
| Create declarative Ponder tags, scenes, and animated storyboards | [Ponder Scenes](Ponder-Scenes) |
| Register custom Encased Fan processing types or boiler/basin heat sources | [Fan Processing & Heat](Fan-Processing-and-Heat) |
| Hook up Display Links, Mechanical Arm points, or contraption behaviors | [Logistics & Contraptions](Logistics-and-Contraptions) |
| Understand branch structure, `ServiceLoader`, porting, or GitHub Actions | [Architecture & Platform Branches](Architecture-and-Platform-Branches) |

---

## Documentation Index

### Start Here
- [Getting Started](Getting-Started) â€” Gradle setup, `neoforge.mods.toml` / `mods.toml` / `fabric.mod.json` metadata, `CreateSharedMod` entrypoint, complete `CreateRegistryService` reference, and packaging.
- [Create World & IDs](Create-World-and-Ids) â€” Complete `CreateWorldService` runtime query facade and `CreateIds` constants for Create blocks, items, and tags.

### Kinetics & Interactions
- [Kinetics & Block Entities](Kinetics-and-Block-Entities) â€” `Axis`, `KineticType`, `ShaftRenderMode`, `KineticNetworkInfo`, `KineticContext`, `KineticBlockSettings`, `KineticBlockEntitySettings`, `KineticBlockEntityInstance`, and standalone stress registration.
- [Wrench & Goggles](Wrench-and-Goggles) â€” `WrenchBehavior`, `WrenchContext`, `GoggleTooltipProvider`, `GoggleTooltipBuilder`, `TooltipLine`, and `TooltipStyle`.

### Recipes & Processing
- [Create Recipes](Create-Recipes) â€” All 15 `CreateRecipeType` values, `ProcessingOutput`, `FluidIngredient`, `HeatCondition`, `SequencedStep`, and `CreateRecipeSpec` factory methods and builder.
- [Fan Processing & Heat](Fan-Processing-and-Heat) â€” `FanProcessingTypeSpec`, `AirCurrentInfo`, `HeatLevel`, and `HeatSourceSpec`.

### Ponder, Logistics & Contraptions
- [Ponder Scenes](Ponder-Scenes) â€” `PonderTagSpec`, `PonderSceneSpec`, `PonderStoryBoard`, and all 19 `PonderSceneBuilder` methods.
- [Logistics & Contraptions](Logistics-and-Contraptions) â€” `DisplayLinkContext`, `DisplaySourceSpec`, `DisplayTargetSpec`, `ArmInteractionMode`, `ArmInteractionPointSpec`, `ContraptionContext`, `ContraptionMovementBehavior`, and `ContraptionInteractionBehavior`.

### Platform & Maintenance
- [Architecture & Platform Branches](Architecture-and-Platform-Branches) â€” `common-api` vs loader branches, `ServiceLoader` discovery, `jarJar` bundling, porting checklist, and release/wiki CI workflows.

---

## Architecture Overview

1. **Common API (`common-api` branch)** â€” Pure Java 17 module (`net.yigitguven.create_shared:create-shared-api`) depending only on `com.reveltechnologies.revel_lib:common-api`. Zero Minecraft, loader, or Create imports.
2. **ServiceLoader Bridge** â€” Each platform branch (e.g. `1.21.1-neoforge`) provides implementations of `CreateRegistryService` and `CreateWorldService` loaded automatically at runtime via Java `ServiceLoader`.
3. **Revel Lib Foundation** â€” Blocks, items, fluids, inventories, screens, events, configs, and assets continue to use **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib/wiki)** directly.

---

## Links

- **Modrinth:** [modrinth.com/mod/create-shared](https://modrinth.com/mod/create-shared)
- **CurseForge:** [curseforge.com/minecraft/mc-mods/create-shared](https://www.curseforge.com/minecraft/mc-mods/create-shared)
- **Mod Template:** [reveltechnologies/create-shared-mod-template](https://github.com/reveltechnologies/create-shared-mod-template)
- **Packages:** [GitHub Packages](https://github.com/reveltechnologies/Create-Shared/packages)
- **Source:** [GitHub Repository](https://github.com/reveltechnologies/Create-Shared)
- **Issues:** [GitHub Issues](https://github.com/reveltechnologies/Create-Shared/issues)
- **Discord:** [Join our Discord](https://discord.gg/WE4vFTRwcV)
- **Revel Lib Wiki:** [github.com/reveltechnologies/Revel-Lib/wiki](https://github.com/reveltechnologies/Revel-Lib/wiki)
