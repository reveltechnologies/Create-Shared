[← Back to Wiki Home](Home)

# Fan Processing & Heat

Packages:
- `net.yigitguven.create_shared.api.fan`
- `net.yigitguven.create_shared.api.processing`

## On This Page

- [Custom Fan Processing Types](#custom-fan-processing-types)
- [AirCurrentInfo](#aircurrentinfo)
- [HeatLevel](#heatlevel)
- [HeatSourceSpec](#heatsourcespec)

---

## Custom Fan Processing Types

Use `FanProcessingTypeSpec` to define a custom Encased Fan catalyst and processing behavior (analogous to Create's Washing, Haunting, Smoking, and Blasting):

```java
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.item.ItemStackData;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.fan.FanProcessingTypeSpec;

import java.util.List;

public final class ModFanProcessing {
    public static void register() {
        CreateRegistryService.INSTANCE.registerFanProcessingType(
                FanProcessingTypeSpec.builder(ResourceId.of("myaddon", "freezing"))
                        .priority(150)
                        .catalystBlock(ResourceId.minecraft("blue_ice"))
                        .particle(ResourceId.minecraft("snowflake"), 0xAEE8FF)
                        .canProcess((world, stack) ->
                                stack.itemId().equals(ResourceId.minecraft("water_bucket")))
                        .processItem((world, stack) ->
                                List.of(ItemStackData.of(ResourceId.minecraft("ice"), stack.count())))
                        .affectEntity((world, entity) -> {
                            // Optional: apply chill/slow effect or custom interaction
                        })
                        .build()
        );
    }
}
```

### `FanProcessingTypeSpec.Builder` Methods

| Method | Default | Description |
| :--- | :--- | :--- |
| `priority(int)` | `100` | Higher priority types are checked first when catalysts overlap. |
| `catalystBlock(ResourceId)` | empty | Block ID that activates this processing type behind a fan. |
| `catalystFluid(ResourceId)` | empty | Fluid ID that activates this processing type behind a fan. |
| `particle(ResourceId particleId, int colorRgb)` | `null`, `0xFFFFFF` | Particle and RGB tint emitted in the air stream. |
| `canProcess(BiPredicate<WorldAccess, ItemStackData>)` | always `false` | Determines if a dropped/belt item can be processed. |
| `processItem(BiFunction<WorldAccess, ItemStackData, List<ItemStackData>>)` | empty list | Produces output stacks for a processed item. |
| `affectEntity(BiConsumer<WorldAccess, EntitySnapshot>)` | no-op | Optional effect on entities standing in the air stream. |

---

## `AirCurrentInfo`

Returned by `CreateWorldService.INSTANCE.getAirCurrentAt(world, pos)`:

```java
public record AirCurrentInfo(
        Direction flowDirection,
        boolean pushing,
        float speedRpm,
        int distance,
        ResourceId processingTypeId
) {}
```

---

## `HeatLevel`

Enum representing Create Blaze Burner / Steam Boiler heat tiers:

| Constant | Level |
| :--- | :---: |
| `NONE` | `0` |
| `SMOULDERING` | `1` |
| `FADING` | `2` |
| `KINDLED` | `3` |
| `SEETHING` | `4` |

Use `heat.isAtLeast(HeatLevel.KINDLED)` to compare tiers cleanly.

---

## `HeatSourceSpec`

Registers a block as a heat source for Create Steam Boilers and Basins (`BoilerHeater` on NeoForge 1.21.1):

```java
import com.reveltechnologies.revel_lib.api.ResourceId;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.processing.HeatLevel;
import net.yigitguven.create_shared.api.processing.HeatSourceSpec;

public final class ModHeatSources {
    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;

        // Unconditional heat source
        create.registerHeatSource(HeatSourceSpec.of(
                ResourceId.of("myaddon", "magma_coil"),
                HeatLevel.KINDLED
        ));

        // Conditional heat source based on blockstate properties
        create.registerHeatSource(HeatSourceSpec.conditional(
                ResourceId.of("myaddon", "plasma_heater"),
                HeatLevel.SEETHING,
                state -> Boolean.TRUE.equals(state.rawValues().get("active"))
        ));
    }
}
```
