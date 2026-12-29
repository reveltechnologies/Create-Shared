[← Back to Wiki Home](Home)

# Create World & IDs

This page documents `CreateWorldService` (runtime world/player queries into Create) and `CreateIds` (well-known `ResourceId` constants for Create blocks, items, and tags).

## On This Page

- [CreateWorldService Reference](#createworldservice-reference)
- [Usage Examples](#usage-examples)
- [CreateIds Reference](#createids-reference)

---

## `CreateWorldService` Reference

Package: `net.yigitguven.create_shared.api.CreateWorldService`

Obtain the active platform implementation via:

```java
CreateWorldService createWorld = CreateWorldService.INSTANCE;
```

If no platform implementation is registered, `INSTANCE` falls back to a safe no-op default implementation returning zeroes, `false`, `HeatLevel.NONE`, `Optional.empty()`, or `"unknown"`.

| Method | Return | Description |
| :--- | :--- | :--- |
| `getKineticSpeed(WorldAccess world, BlockPos pos)` | `float` | Returns the rotational speed (RPM) of the kinetic block entity at `pos`, or `0.0f`. |
| `getKineticStressImpact(WorldAccess world, BlockPos pos)` | `float` | Returns the calculated stress impact (SU per RPM) at `pos`, or `0.0f`. |
| `getKineticStressCapacity(WorldAccess world, BlockPos pos)` | `float` | Returns the calculated added stress capacity (SU per RPM) at `pos`, or `0.0f`. |
| `isOverstressed(WorldAccess world, BlockPos pos)` | `boolean` | Returns `true` if the kinetic block entity at `pos` is currently overstressed. |
| `getNetworkInfo(WorldAccess world, BlockPos pos)` | `Optional<KineticNetworkInfo>` | Returns a snapshot of the kinetic network (`networkId`, `stress`, `capacity`, `nodeCount`, `overstressed`). |
| `getHeatLevel(WorldAccess world, BlockPos pos)` | `HeatLevel` | Queries Create's boiler/burner heat level at `pos` (`NONE`, `SMOULDERING`, `FADING`, `KINDLED`, `SEETHING`). |
| `getAirCurrentAt(WorldAccess world, BlockPos pos)` | `Optional<AirCurrentInfo>` | Returns Encased Fan air current info affecting `pos`, if any. |
| `isWearingGoggles(PlayerAccess player)` | `boolean` | Returns `true` if the player is wearing Engineer's Goggles. |
| `isHoldingWrench(PlayerAccess player)` | `boolean` | Returns `true` if the player is holding a Create Wrench in main or off hand. |
| `getCreateVersion()` | `String` | Returns the loaded Create mod version string (or `"unknown"`). |
| `isItemVault(ResourceId blockId)` | `boolean` | Returns `true` if `blockId` is a Create Item Vault or compatible Vibrant Vault / shipping container. |
| `getVault(WorldAccess world, BlockPos pos)` | `Optional<VaultAccess>` | Returns a cross-loader `VaultAccess` handle for the Item Vault at `pos`, if present. |

### `VaultAccess` Reference

Package: `net.yigitguven.create_shared.api.storage.VaultAccess`

| Method | Return | Description |
| :--- | :--- | :--- |
| `getSlotCount()` | `int` | Total number of slots in the vault structure. |
| `getStack(int slot)` | `ItemStackData` | Returns the item stack stored at `slot`. |
| `extractItem(int slot, int maxAmount, boolean simulate)` | `ItemStackData` | Extracts up to `maxAmount` items from `slot`. |
| `insertItem(ItemStackData stack, boolean simulate)` | `ItemStackData` | Inserts `stack` into the vault and returns any remainder. |
| `getOccupiedSlots()` | `int` | Count of non-empty slots in the vault. |
| `getTotalItemCount()` | `long` | Total item count across all slots. |
| `getEstimatedCapacity()` | `long` | Estimated maximum capacity (`getSlotCount() * 64L`). |
| `getVaultColor()` | `Optional<String>` | Returns the dye color name for Create: Vibrant Vaults (empty for standard vaults). |
| `getNativeHandler()` | `Object` | Optional escape hatch returning the platform-native inventory handler (e.g. NeoForge `IItemHandler`) so containers can avoid lossy `ItemStackData` round-trips. |

---

## Usage Examples

```java
import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.world.PlayerAccess;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import net.yigitguven.create_shared.api.CreateWorldService;
import net.yigitguven.create_shared.api.kinetic.KineticNetworkInfo;
import net.yigitguven.create_shared.api.processing.HeatLevel;

import java.util.Optional;

public final class MachineQueries {
    public static boolean canRunHeatedRecipe(WorldAccess world, BlockPos machinePos) {
        CreateWorldService cw = CreateWorldService.INSTANCE;
        HeatLevel heat = cw.getHeatLevel(world, machinePos.below());
        if (!heat.isAtLeast(HeatLevel.KINDLED)) {
            return false;
        }
        return !cw.isOverstressed(world, machinePos) && Math.abs(cw.getKineticSpeed(world, machinePos)) >= 32.0f;
    }

    public static void reportNetwork(WorldAccess world, BlockPos pos, PlayerAccess player) {
        CreateWorldService cw = CreateWorldService.INSTANCE;
        if (!cw.isWearingGoggles(player)) {
            return;
        }
        Optional<KineticNetworkInfo> info = cw.getNetworkInfo(world, pos);
        info.ifPresent(net -> player.sendActionBar(
                String.format("Net #%d | %.0f / %.0f SU (%d blocks)",
                        net.networkId(), net.stress(), net.capacity(), net.nodeCount())
        ));
    }
}
```

---

## `CreateIds` Reference

Package: `net.yigitguven.create_shared.api.CreateIds`

`CreateIds.MOD_ID` is `"create"`. You can construct custom Create IDs with `CreateIds.id(String path)`.

### Kinetic Basics
| Constant | Resource ID |
| :--- | :--- |
| `SHAFT` | `create:shaft` |
| `COGWHEEL` | `create:cogwheel` |
| `LARGE_COGWHEEL` | `create:large_cogwheel` |
| `GEARBOX` | `create:gearbox` |
| `VERTICAL_GEARBOX` | `create:vertical_gearbox` |
| `CLUTCH` | `create:clutch` |
| `GEARSHIFT` | `create:gearshift` |
| `ENCASED_CHAIN_DRIVE` | `create:encased_chain_drive` |

### Materials & Casings
| Constant | Resource ID |
| :--- | :--- |
| `ANDESITE_ALLOY` | `create:andesite_alloy` |
| `BRASS_INGOT` | `create:brass_ingot` |
| `ZINC_INGOT` | `create:zinc_ingot` |
| `ANDESITE_CASING` | `create:andesite_casing` |
| `BRASS_CASING` | `create:brass_casing` |
| `COPPER_CASING` | `create:copper_casing` |
| `RAILWAY_CASING` | `create:railway_casing` |

### Tools, Gear & Power Sources
| Constant | Resource ID |
| :--- | :--- |
| `WRENCH` | `create:wrench` |
| `GOGGLES` | `create:goggles` |
| `SUPER_GLUE` | `create:super_glue` |
| `HAND_CRANK` | `create:hand_crank` |
| `WATER_WHEEL` | `create:water_wheel` |
| `LARGE_WATER_WHEEL` | `create:large_water_wheel` |
| `WINDMILL_BEARING` | `create:windmill_bearing` |
| `STEAM_ENGINE` | `create:steam_engine` |
| `CREATIVE_MOTOR` | `create:creative_motor` |

### Processing, Heat & Fluids
| Constant | Resource ID |
| :--- | :--- |
| `BLAZE_BURNER` | `create:blaze_burner` |
| `BASIN` | `create:basin` |
| `DEPOT` | `create:depot` |
| `BELT` | `create:belt` |
| `ENCASED_FAN` | `create:encased_fan` |
| `MECHANICAL_PRESS` | `create:mechanical_press` |
| `MECHANICAL_MIXER` | `create:mechanical_mixer` |
| `MECHANICAL_SAW` | `create:mechanical_saw` |
| `MECHANICAL_DRILL` | `create:mechanical_drill` |
| `DEPLOYER` | `create:deployer` |
| `MILLSTONE` | `create:millstone` |
| `CRUSHING_WHEEL` | `create:crushing_wheel` |
| `MECHANICAL_CRAFTER` | `create:mechanical_crafter` |
| `FLUID_TANK` | `create:fluid_tank` |
| `FLUID_PIPE` | `create:fluid_pipe` |
| `MECHANICAL_PUMP` | `create:mechanical_pump` |
| `SPOUT` | `create:spout` |
| `ITEM_DRAIN` | `create:item_drain` |

### Logistics, Display & Tags
| Constant | Resource ID |
| :--- | :--- |
| `DISPLAY_LINK` | `create:display_link` |
| `DISPLAY_BOARD` | `create:display_board` |
| `MECHANICAL_ARM` | `create:mechanical_arm` |
| `CHUTE` | `create:chute` |
| `SMART_CHUTE` | `create:smart_chute` |
| `ANDESITE_FUNNEL` | `create:andesite_funnel` |
| `BRASS_FUNNEL` | `create:brass_funnel` |
| `ANDESITE_TUNNEL` | `create:andesite_tunnel` |
| `BRASS_TUNNEL` | `create:brass_tunnel` |
| `TAG_CASING` | `create:casing` |
| `TAG_UPRIGHT_ON_BELT` | `create:upright_on_belt` |
| `TAG_WRENCH_PICKUP` | `create:wrench_pickup` |
| `TAG_FAN_TRANSPARENT` | `create:fan_transparent` |
| `TAG_FAN_PROCESSING_CATALYSTS_SPLASHING` | `create:fan_processing_catalysts/splashing` |
| `TAG_FAN_PROCESSING_CATALYSTS_HAUNTING` | `create:fan_processing_catalysts/haunting` |
| `TAG_FAN_PROCESSING_CATALYSTS_SMOKING` | `create:fan_processing_catalysts/smoking` |
| `TAG_FAN_PROCESSING_CATALYSTS_BLASTING` | `create:fan_processing_catalysts/blasting` |
