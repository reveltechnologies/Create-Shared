[← Back to Wiki Home](Home)

# Ponder Scenes

Package: `net.yigitguven.create_shared.api.ponder`

Create Shared provides a declarative, pure-Java Ponder API so your addon's animated in-game tutorials work across Ponder versions without referencing Ponder's internal classes.

## On This Page

- [PonderTagSpec](#pondertagspec)
- [PonderSceneSpec & PonderStoryBoard](#ponderscenespec--ponderstoryboard)
- [PonderSceneBuilder Reference](#ponderscenebuilder-reference)
- [Complete Storyboard Example](#complete-storyboard-example)
- [Schematic Placement](#schematic-placement)

---

## `PonderTagSpec`

Groups related blocks and items in the Ponder index:

```java
CreateRegistryService.INSTANCE.registerPonderTag(
        PonderTagSpec.builder(ResourceId.of("myaddon", "processing_machines"))
                .iconItem(ResourceId.of("myaddon", "mini_crusher"))
                .title("MyAddon Machines")
                .description("Rotational processing machines added by MyAddon.")
                .components(
                        ResourceId.of("myaddon", "mini_crusher"),
                        ResourceId.of("myaddon", "heat_core")
                )
                .build()
);
```

---

## `PonderSceneSpec` & `PonderStoryBoard`

Binds a `.nbt` schematic and a `PonderStoryBoard` callback to one or more components and tags:

```java
CreateRegistryService.INSTANCE.registerPonderScene(
        PonderSceneSpec.builder(ResourceId.of("myaddon", "mini_crusher_intro"))
                .schematic(ResourceId.of("myaddon", "mini_crusher/intro"))
                .components(ResourceId.of("myaddon", "mini_crusher"))
                .tags(ResourceId.of("myaddon", "processing_machines"))
                .title("Using the Mini Crusher")
                .storyboard(CrusherPonder::intro)
                .build()
);
```

---

## `PonderSceneBuilder` Reference

| Method | Description |
| :--- | :--- |
| `title(String sceneId, String title)` | Sets the scene title. |
| `configureBasePlate(int x, int z, int size)` | Configures the base plate offset and square size. |
| `showBasePlate()` | Reveals the base plate. |
| `idle(int ticks)` | Waits for a number of game ticks (`20` ticks = 1 second). |
| `idleSeconds(int seconds)` | Waits for a number of seconds. |
| `addKeyframe()` | Marks a timeline keyframe. |
| `addLazyKeyframe()` | Marks a lazy timeline keyframe. |
| `markAsFinished()` | Marks the storyboard as finished. |
| `rotateCameraY(float degrees)` | Smoothly rotates the camera around Y. |
| `scaleSceneView(float scale)` | Zooms the scene view. |
| `showSection(BlockPos from, BlockPos to, Direction revealDirection)` | Reveals a block region from a direction. |
| `hideSection(BlockPos from, BlockPos to, Direction hideDirection)` | Hides a block region toward a direction. |
| `setBlock(BlockPos pos, ResourceId blockId, boolean spawnParticles)` | Places a block at `pos`. |
| `destroyBlock(BlockPos pos)` | Destroys the block at `pos` with particles. |
| `setKineticSpeed(BlockPos from, BlockPos to, float rpm)` | Sets rotational speed for a region. |
| `multiplyKineticSpeed(BlockPos from, BlockPos to, float multiplier)` | Multiplies rotational speed for a region. |
| `showText(int durationTicks, String text, Vec3 point, boolean placeNearTarget, boolean attachKeyFrame)` | Displays a callout tooltip anchored at `point`. |
| `showControls(int durationTicks, Vec3 point, Direction direction, boolean rightClick, boolean whileSneaking, ResourceId itemId)` | Shows an interaction prompt with optional item icon. |
| `highlightSelection(int durationTicks, BlockPos from, BlockPos to, int colorRgb)` | Outlines a region in the scene. |

---

## Complete Storyboard Example

```java
import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.Vec3;
import net.yigitguven.create_shared.api.CreateIds;
import net.yigitguven.create_shared.api.ponder.PonderSceneBuilder;

public final class CrusherPonder {
    public static void intro(PonderSceneBuilder scene) {
        scene.title("mini_crusher_intro", "Powering the Mini Crusher");
        scene.configureBasePlate(0, 0, 5);
        scene.showBasePlate();
        scene.idle(10);

        scene.showSection(new BlockPos(1, 1, 1), new BlockPos(3, 2, 3), Direction.DOWN);
        scene.setKineticSpeed(new BlockPos(1, 1, 2), new BlockPos(3, 1, 2), 32.0f);
        scene.idle(20);

        scene.showText(80, "Connect rotational power to either side shaft.",
                new Vec3(2.5, 1.5, 2.5), true, true);
        scene.idle(90);

        scene.showControls(50, new Vec3(2.5, 2.0, 2.5), Direction.DOWN, true, false, CreateIds.WRENCH);
        scene.idle(60);

        scene.highlightSelection(40, new BlockPos(2, 1, 2), new BlockPos(2, 1, 2), 0x4E95CE);
        scene.markAsFinished();
    }
}
```

---

## Schematic Placement

Place your `.nbt` structure files inside your addon's resources using the schematic `ResourceId`:

```text
src/main/resources/assets/<modid>/ponder/<schematic_path>.nbt
```

For example, `ResourceId.of("myaddon", "mini_crusher/intro")` maps to `assets/myaddon/ponder/mini_crusher/intro.nbt`.
