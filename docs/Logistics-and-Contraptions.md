[← Back to Wiki Home](Home)

# Logistics & Contraptions

Packages:
- `net.yigitguven.create_shared.api.logistics`
- `net.yigitguven.create_shared.api.contraption`

## On This Page

- [Display Links (Sources & Targets)](#display-links-sources--targets)
- [Mechanical Arm Interaction Points](#mechanical-arm-interaction-points)
- [Contraption Movement & Interaction Behaviors](#contraption-movement--interaction-behaviors)

---

## Display Links (Sources & Targets)

Connect custom blocks to Create's Display Link and Display Board network using `DisplaySourceSpec`, `DisplayTargetSpec`, and `DisplayLinkContext`.

```java
public record DisplayLinkContext(
        WorldAccess world,
        BlockPos sourcePos,
        BlockPos targetPos,
        int targetLine
) {}
```

```java
import com.reveltechnologies.revel_lib.api.ResourceId;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.CreateWorldService;
import net.yigitguven.create_shared.api.logistics.DisplaySourceSpec;
import net.yigitguven.create_shared.api.logistics.DisplayTargetSpec;

public final class ModLogistics {
    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;

        create.registerDisplaySource(DisplaySourceSpec.of(
                ResourceId.of("myaddon", "speed_readout"),
                ResourceId.of("myaddon", "mini_crusher"),
                ctx -> {
                    float rpm = CreateWorldService.INSTANCE.getKineticSpeed(ctx.world(), ctx.sourcePos());
                    return String.format("%.1f RPM", Math.abs(rpm));
                }
        ));

        create.registerDisplayTarget(DisplayTargetSpec.of(
                ResourceId.of("myaddon", "status_panel"),
                ResourceId.of("myaddon", "status_panel"),
                (ctx, lines) -> {
                    // Store or render incoming lines at ctx.targetPos()
                }
        ));
    }
}
```

---

## Mechanical Arm Interaction Points

Register custom blocks so Create's Mechanical Arm can insert into and/or extract from them:

- **`ArmInteractionMode`**: `DEPOSIT_ONLY`, `TAKE_ONLY`, `BOTH`

```java
import com.reveltechnologies.revel_lib.api.ResourceId;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.logistics.ArmInteractionMode;
import net.yigitguven.create_shared.api.logistics.ArmInteractionPointSpec;

CreateRegistryService.INSTANCE.registerArmInteractionPoint(
        ArmInteractionPointSpec.of(
                ResourceId.of("myaddon", "crusher_arm_point"),
                ResourceId.of("myaddon", "mini_crusher"),
                ArmInteractionMode.BOTH
        )
);
```

---

## Contraption Movement & Interaction Behaviors

Attach behavior to blocks moving on trains, windmills, mechanical bearings, or pistons.

### `ContraptionContext`
| Method | Description |
| :--- | :--- |
| `world()` | `WorldAccess` for the level containing the contraption. |
| `localPos()` | Local `BlockPos` inside the contraption structure. |
| `worldPos()` | Current world-space `Vec3` position of the block. |
| `motion()` | Current `Vec3` velocity vector. |
| `blockEntityData()` | Persistent `DataTag` carried with the moving block entity. |
| `isStalled()` / `setStalled(boolean)` | Queries or pauses contraption movement. |

### `ContraptionMovementBehavior` & `ContraptionInteractionBehavior`

```java
import com.reveltechnologies.revel_lib.api.ResourceId;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.contraption.*;

public final class ModContraptions {
    public static void register(ResourceId blockId) {
        CreateRegistryService create = CreateRegistryService.INSTANCE;

        create.registerContraptionMovementBehavior(blockId, new ContraptionMovementBehavior() {
            @Override
            public void startMoving(ContraptionContext context) {
                context.blockEntityData().putBoolean("moving", true);
            }

            @Override
            public void visitNewPosition(ContraptionContext context) {
                // Triggered when the block enters a new block space
            }

            @Override
            public void stopMoving(ContraptionContext context) {
                context.blockEntityData().putBoolean("moving", false);
            }
        });

        create.registerContraptionInteractionBehavior(blockId, (context, player, mainHand) -> {
            player.sendActionBar("Interacted with moving block at " + context.worldPos());
            return true;
        });
    }
}
```
