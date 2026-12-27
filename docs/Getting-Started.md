[â† Back to Wiki Home](Home)

# Getting Started

**Create Shared** lets you write a single pure Java 17 Create addon JAR and run it across supported Minecraft versions and mod loaders alongside **Create** and **Revel Lib**.

## On This Page

- [Gradle Setup](#gradle-setup)
- [Mod Metadata](#mod-metadata)
- [Entrypoint: CreateSharedMod](#entrypoint-createsharedmod)
- [CreateRegistryService Reference](#createregistryservice-reference)
- [Combining with Revel Lib](#combining-with-revel-lib)
- [Common Pitfalls & Tips](#common-pitfalls--tips)

---

## Gradle Setup

Add GitHub Packages (or `mavenLocal()` for local development) and depend on `net.yigitguven.create_shared:create-shared-api`. It transitively exposes `com.reveltechnologies.revel_lib:common-api` via the Gradle `api` configuration.

```groovy
plugins {
    id 'java-library'
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenLocal()
    mavenCentral()
    maven {
        name = 'CreateSharedGitHubPackages'
        url = uri('https://maven.pkg.github.com/reveltechnologies/Create-Shared')
        credentials {
            username = project.findProperty('gpr.user') ?: System.getenv('GITHUB_ACTOR')
            password = project.findProperty('gpr.key') ?: System.getenv('GITHUB_TOKEN')
        }
    }
    maven {
        name = 'RevelLibGitHubPackages'
        url = uri('https://maven.pkg.github.com/reveltechnologies/Revel-Lib')
        credentials {
            username = project.findProperty('gpr.user') ?: System.getenv('GITHUB_ACTOR')
            password = project.findProperty('gpr.key') ?: System.getenv('GITHUB_TOKEN')
        }
    }
}

dependencies {
    compileOnly "net.yigitguven.create_shared:create-shared-api:${create_shared_version}"
}
```

> **Credentials:** Define `gpr.user` and `gpr.key` (a GitHub PAT with `read:packages`) in `~/.gradle/gradle.properties`, or set `GITHUB_ACTOR` and `GITHUB_TOKEN` environment variables.

> **Want a working project immediately?** Start from the verified template repository at [reveltechnologies/create-shared-mod-template](https://github.com/reveltechnologies/create-shared-mod-template) â€” it includes dual `RevelLibMod` / `CreateSharedMod` entrypoints, custom items & creative tab, a kinetic machine with Wrench & Goggles, Create recipes, heat source, Display Link source, and a Ponder scene.

---

## Mod Metadata

Because your addon compiles as a universal Java 17 JAR, declare `revel_lib`, `create`, and `create_shared` as required dependencies in your loader metadata files.

### NeoForge 1.21.1 (`META-INF/neoforge.mods.toml`)

```toml
modLoader="lowcodefml"
loaderVersion="[1,)"
license="LGPL-3.0-only"

[[mods]]
modId="my_create_addon"
version="1.0.0"
displayName="My Create Addon"

[[dependencies.my_create_addon]]
    modId="revel_lib"
    type="required"
    versionRange="[1.0.1.0,)"
    ordering="AFTER"
    side="BOTH"

[[dependencies.my_create_addon]]
    modId="create"
    type="required"
    versionRange="[6.0.0,)"
    ordering="AFTER"
    side="BOTH"

[[dependencies.my_create_addon]]
    modId="create_shared"
    type="required"
    versionRange="[1.0.0.0,)"
    ordering="AFTER"
    side="BOTH"
```

### Forge 1.20.1 (`META-INF/mods.toml`)

Use the same structure with `mandatory=true` instead of `type="required"`.

### Fabric (`fabric.mod.json`)

```json
{
  "schemaVersion": 1,
  "id": "my_create_addon",
  "version": "1.0.0",
  "name": "My Create Addon",
  "depends": {
    "revel_lib": ">=1.0.1.0",
    "create": "*",
    "create_shared": ">=1.0.0.0"
  }
}
```

---

## Entrypoint: `CreateSharedMod`

Implement `net.yigitguven.create_shared.api.CreateSharedMod`:

```java
package com.example.myaddon;

import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.CreateSharedMod;

public class MyCreateAddon implements CreateSharedMod {
    public static final String MOD_ID = "my_create_addon";

    @Override
    public void onInitialize() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;
        // Register kinetic blocks, kinetic block entities, Create recipes,
        // Ponder scenes/tags, fan processing types, heat sources, logistics, etc.
    }
}
```

Register your entrypoint for Java `ServiceLoader` by creating:

```text
src/main/resources/META-INF/services/net.yigitguven.create_shared.api.CreateSharedMod
```

with its fully qualified class name:

```text
com.example.myaddon.MyCreateAddon
```

At startup, the platform branch (e.g. `CreateSharedNeoForge`) discovers every `CreateSharedMod` on the classpath via `ServiceLoader.load(CreateSharedMod.class)` and invokes `onInitialize()` before attaching deferred registries.

---

## `CreateRegistryService` Reference

Obtain the active platform implementation via:

```java
CreateRegistryService create = CreateRegistryService.INSTANCE;
```

If no platform implementation is on the classpath, accessing `INSTANCE` throws `IllegalStateException("No platform CreateRegistryService implementation found!")`.

All methods are `default` methods on the interface (throwing `UnsupportedOperationException` if a specific loader branch has not implemented that hook yet).

| Method | Return | Description |
| :--- | :--- | :--- |
| `registerKineticBlock(String modId, String name, KineticBlockSettings settings)` | `void` | Registers a kinetic block (and its `BlockItem`). See [Kinetics & Block Entities](Kinetics-and-Block-Entities). |
| `registerKineticBlock(ResourceId id, KineticBlockSettings settings)` | `ResourceId` | Delegates to `(id.namespace(), id.path(), settings)` and returns `id`. |
| `registerKineticBlockEntity(String modId, String name, KineticBlockEntitySettings settings)` | `void` | Registers a kinetic block entity type. See [Kinetics & Block Entities](Kinetics-and-Block-Entities). |
| `registerKineticBlockEntity(ResourceId id, KineticBlockEntitySettings settings)` | `ResourceId` | Delegates to `(id.namespace(), id.path(), settings)` and returns `id`. |
| `registerStressImpact(ResourceId blockId, double impact)` | `void` | Registers stress impact (SU per RPM) for any block ID. |
| `registerStressCapacity(ResourceId blockId, double capacity)` | `void` | Registers stress capacity (SU per RPM) for any block ID. |
| `registerCreateRecipe(CreateRecipeSpec recipe)` | `void` | Emits a Create processing/crafting/sequenced recipe. See [Create Recipes](Create-Recipes). |
| `registerPonderScene(PonderSceneSpec scene)` | `void` | Registers a declarative Ponder scene and storyboard. See [Ponder Scenes](Ponder-Scenes). |
| `registerPonderTag(PonderTagSpec tag)` | `void` | Registers a Ponder tag grouping related components. See [Ponder Scenes](Ponder-Scenes). |
| `registerFanProcessingType(FanProcessingTypeSpec spec)` | `void` | Registers a custom Encased Fan processing type. See [Fan Processing & Heat](Fan-Processing-and-Heat). |
| `registerHeatSource(HeatSourceSpec spec)` | `void` | Registers a boiler/basin heat source block. See [Fan Processing & Heat](Fan-Processing-and-Heat). |
| `registerContraptionMovementBehavior(ResourceId blockId, ContraptionMovementBehavior behavior)` | `void` | Attaches contraption movement logic to a block. See [Logistics & Contraptions](Logistics-and-Contraptions). |
| `registerContraptionInteractionBehavior(ResourceId blockId, ContraptionInteractionBehavior behavior)` | `void` | Attaches contraption player-interaction logic to a block. See [Logistics & Contraptions](Logistics-and-Contraptions). |
| `registerDisplaySource(DisplaySourceSpec spec)` | `void` | Registers a Display Link source. See [Logistics & Contraptions](Logistics-and-Contraptions). |
| `registerDisplayTarget(DisplayTargetSpec spec)` | `void` | Registers a Display Link target. See [Logistics & Contraptions](Logistics-and-Contraptions). |
| `registerArmInteractionPoint(ArmInteractionPointSpec spec)` | `void` | Registers a Mechanical Arm interaction point. See [Logistics & Contraptions](Logistics-and-Contraptions). |
| `registerWrenchBehavior(ResourceId blockId, WrenchBehavior behavior)` | `void` | Attaches standalone wrench behavior to a block. See [Wrench & Goggles](Wrench-and-Goggles). |
| `registerGoggleTooltip(ResourceId blockId, GoggleTooltipProvider provider)` | `void` | Attaches a standalone Engineer's Goggles tooltip provider to a block. See [Wrench & Goggles](Wrench-and-Goggles). |

---

## Combining with Revel Lib

An addon can implement **both** `RevelLibMod` (for regular blocks, items, fluids, creative tabs, screens, configs, sounds, and vanilla recipes) **and** `CreateSharedMod` (for Create kinetics, Create recipes, Ponder scenes, and integrations). Keep both service files under `META-INF/services/`:

- `META-INF/services/com.reveltechnologies.revel_lib.api.RevelLibMod`
- `META-INF/services/net.yigitguven.create_shared.api.CreateSharedMod`

---

## Testing in a Loader Client

Copy `gradle/revel-runclient.gradle` (from Revel Lib) and `gradle/create-shared-runclient.gradle` (from Create Shared) into your addon's `gradle/` folder and add to `build.gradle`:

```groovy
apply from: file('gradle/create-shared-runclient.gradle')
```

Then launch any supported Minecraft version and loader directly:

```bash
./gradlew runclient neoforge 1.21.1
./gradlew runclient forge 1.20.1
./gradlew runclient fabric 1.21.1
```

It automatically stages **Create** (from Modrinth), **Create Shared** (from GitHub Releases), **Revel Lib** (from GitHub Releases), and your built addon JAR into `run/mods/` (reusing any compatible JARs already present there).

---

## Common Pitfalls & Tips

- **Use `compileOnly` for `common-api`:** Never shade `common-api` into your addon JAR. The installed Create Shared mod already bundles it.
- **Target Java 17 bytecode:** Compiling your addon with `options.release = 17` ensures compatibility with both MC 1.20.1 (Java 17) and MC 1.21.1 (Java 21).
- **Register during `onInitialize()`:** All registrations are queued during `onInitialize()` and attached to loader registries immediately afterward. Do not call `CreateRegistryService.INSTANCE.register*` lazily during world ticks.
