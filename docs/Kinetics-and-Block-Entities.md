[← Back to Wiki Home](Home)

# Kinetics & Block Entities

Package: `net.yigitguven.create_shared.api.kinetic`

Create Shared wraps Revel Lib's `BlockSettings` and `BlockEntityInstance` with Create rotational power primitives so you can build shafts, cogwheels, stress consumers, and rotational generators without touching Create internals.

## On This Page

- [Types & Enums](#types--enums)
- [KineticBlockSettings](#kineticblocksettings)
- [KineticBlockEntitySettings & Instance](#kineticblockentitysettings--instance)
- [KineticContext & KineticNetworkInfo](#kineticcontext--kineticnetworkinfo)
- [Complete Example: Kinetic Crusher](#complete-example-kinetic-crusher)
- [Standalone Stress Registration](#standalone-stress-registration)
- [Common Pitfalls & Tips](#common-pitfalls--tips)

---

## Types & Enums

### `Axis`
Cross-version rotational axis enum with `positive()`, `negative()`, and `fromDirection(Direction)`:
- `X` (`EAST` / `WEST`)
- `Y` (`UP` / `DOWN`)
- `Z` (`SOUTH` / `NORTH`)

### `KineticType`
Controls how a kinetic block aligns and connects to adjacent kinetic blocks:
`SHAFT`, `COGWHEEL`, `LARGE_COGWHEEL`, `DIRECTIONAL`, `HORIZONTAL`, `CUSTOM`

### `ShaftRenderMode`
Controls built-in rotational geometry rendered for a kinetic block entity:
`NONE`, `SHAFT`, `HALF_SHAFT`, `COGWHEEL`, `LARGE_COGWHEEL`, `CUSTOM`

---

## `KineticBlockSettings`

Created with `KineticBlockSettings.builder(BlockSettings blockSettings)`.

| Builder Method | Default | Description |
| :--- | :--- | :--- |
| `kineticType(KineticType)` | `SHAFT` | Alignment and connection mode. |
| `renderMode(ShaftRenderMode)` | `SHAFT` | Built-in shaft/cogwheel renderer mode. |
| `stressImpact(double)` | `0.0` | Stress units consumed per RPM (`>= 0`). |
| `stressCapacity(double)` | `0.0` | Stress units generated per RPM (`>= 0`). |
| `defaultAxis(Axis)` | `Axis.Y` | Default blockstate rotational axis. |
| `shaftFaces(Direction...)` | `UP`, `DOWN` | Faces exposing a connectable shaft. |
| `kineticBlockEntity(ResourceId)` | `null` | ID of the registered `KineticBlockEntitySettings`. |
| `wrenchBehavior(WrenchBehavior)` | `null` | Inline Create Wrench handler. |
| `goggleTooltip(GoggleTooltipProvider)` | `null` | Inline Engineer's Goggles tooltip provider. |
| `build()` | — | Builds the immutable `KineticBlockSettings`. |

---

## `KineticBlockEntitySettings` & Instance

### `KineticBlockEntitySettings.builder(Supplier<KineticBlockEntityInstance> factory)`

| Builder Method | Default | Description |
| :--- | :--- | :--- |
| `addBlock(ResourceId)` / `validBlocks(ResourceId...)` | empty | Block IDs valid for this block entity type. |
| `tickServer(boolean)` | `true` | Whether server-side ticks run. |
| `tickClient(boolean)` | `false` | Whether client-side ticks run. |
| `renderer(BlockEntityRenderer)` | `null` | Optional custom Revel Lib renderer. |
| `build()` | — | Builds the immutable settings. |

### `KineticBlockEntityInstance`
Extends Revel Lib's `BlockEntityInstance` (`tickServer`, `tickClient`, `save`, `load`, `writeSyncData`, `readSyncData`, `getCapability`) and adds:

| Method | Default | Description |
| :--- | :--- | :--- |
| `tickKinetic(WorldAccess world, BlockPos pos, KineticContext kinetic)` | no-op | Called every tick with live kinetic state. |
| `onSpeedChanged(WorldAccess world, BlockPos pos, float prev, float next)` | no-op | Fired whenever RPM changes. |
| `onOverstressedChanged(WorldAccess world, BlockPos pos, boolean overstressed)` | no-op | Fired when network overstress state flips. |
| `getGeneratedSpeed(WorldAccess world, BlockPos pos)` | `0.0f` | Return non-zero RPM to act as a generator. |
| `calculateStressApplied()` | `Double.NaN` | Override SU/RPM impact (`NaN` uses block default). |
| `calculateAddedStressCapacity()` | `Double.NaN` | Override SU/RPM capacity (`NaN` uses block default). |

---

## `KineticContext` & `KineticNetworkInfo`

### `KineticContext`
- `float speed()` / `float absSpeed()`
- `boolean isOverstressed()`
- `float networkStress()` / `float networkCapacity()`
- `Axis axis()`
- `void updateGeneratedRotation()`
- `void detachKinetics()` / `void attachKinetics()`

### `KineticNetworkInfo`
Immutable record returned by `CreateWorldService.getNetworkInfo(...)`:
`long networkId, float stress, float capacity, int nodeCount, boolean overstressed`

---

## Complete Example: Kinetic Crusher

```java
import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.block.BlockSettings;
import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.interaction.TooltipStyle;
import net.yigitguven.create_shared.api.kinetic.*;

public final class CrusherMachine {
    public static final ResourceId BLOCK_ID = ResourceId.of("myaddon", "mini_crusher");
    public static final ResourceId BE_ID = ResourceId.of("myaddon", "mini_crusher");

    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;

        create.registerKineticBlockEntity(BE_ID, KineticBlockEntitySettings.builder(CrusherBE::new)
                .validBlocks(BLOCK_ID)
                .tickServer(true)
                .build());

        BlockSettings base = BlockSettings.builder()
                .strength(3.0f, 6.0f)
                .requiresCorrectToolForDrops()
                .noOcclusion()
                .build();

        create.registerKineticBlock(BLOCK_ID, KineticBlockSettings.builder(base)
                .kineticType(KineticType.SHAFT)
                .renderMode(ShaftRenderMode.SHAFT)
                .defaultAxis(Axis.Z)
                .shaftFaces(Direction.NORTH, Direction.SOUTH)
                .stressImpact(4.0)
                .kineticBlockEntity(BE_ID)
                .goggleTooltip((world, pos, state, sneaking, tooltip) -> {
                    tooltip.header("Mini Crusher");
                    tooltip.text("Runs at 16+ RPM", TooltipStyle.GRAY);
                    return true;
                })
                .build());
    }

    public static final class CrusherBE implements KineticBlockEntityInstance {
        private int progress;

        @Override
        public void tickKinetic(WorldAccess world, BlockPos pos, KineticContext kinetic) {
            if (world.isClientSide() || kinetic.isOverstressed() || kinetic.absSpeed() < 16.0f) {
                return;
            }
            progress += (int) Math.max(1, kinetic.absSpeed() / 16.0f);
            if (progress >= 100) {
                progress = 0;
                world.markDirty(pos);
            }
        }

        @Override
        public void save(DataTag tag) {
            tag.putInt("progress", progress);
        }

        @Override
        public void load(DataTag tag) {
            progress = tag.getInt("progress");
        }
    }
}
```

---

## Standalone Stress Registration

You can assign stress values to any existing block ID (including blocks registered through Revel Lib):

```java
CreateRegistryService.INSTANCE.registerStressImpact(ResourceId.of("myaddon", "heavy_press"), 8.0);
CreateRegistryService.INSTANCE.registerStressCapacity(ResourceId.of("myaddon", "turbine"), 64.0);
```

---

## Common Pitfalls & Tips

- **Always register the block entity ID you reference:** `KineticBlockSettings.kineticBlockEntity(id)` must match a `registerKineticBlockEntity(id, ...)` call.
- **Guard client vs server work:** `tickKinetic` runs on both sides; check `world.isClientSide()` before mutating gameplay state.
- **Use `Double.NaN` for default stress:** Override `calculateStressApplied()` only when stress changes dynamically.
