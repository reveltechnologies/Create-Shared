[← Back to Wiki Home](Home)

# Wrench & Goggles

Package: `net.yigitguven.create_shared.api.interaction`

Replace Create's `IWrenchable` and `IHaveGoggleInformation` with loader-agnostic Java interfaces that work identically across versions.

## On This Page

- [WrenchBehavior & WrenchContext](#wrenchbehavior--wrenchcontext)
- [GoggleTooltipProvider & GoggleTooltipBuilder](#goggletooltipprovider--goggletooltipbuilder)
- [Inline vs Standalone Registration](#inline-vs-standalone-registration)

---

## `WrenchBehavior` & `WrenchContext`

```java
public record WrenchContext(
        WorldAccess world,
        BlockPos pos,
        Direction face,
        PlayerAccess player,
        boolean sneaking,
        BlockStateSnapshot state
) {}

public interface WrenchBehavior {
    default InteractionResult onWrenched(WrenchContext context) {
        return InteractionResult.PASS;
    }

    default InteractionResult onSneakWrenched(WrenchContext context) {
        return InteractionResult.PASS;
    }
}
```

Return `InteractionResult.SUCCESS` or `CONSUME` when you handle the wrench click, or `PASS` to fall back to Create's default rotation/pickup logic.

```java
WrenchBehavior toggleBehavior = new WrenchBehavior() {
    @Override
    public InteractionResult onWrenched(WrenchContext ctx) {
        if (!ctx.world().isClientSide()) {
            ctx.player().sendActionBar("Wrenched face: " + ctx.face());
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult onSneakWrenched(WrenchContext ctx) {
        return InteractionResult.PASS; // use Create's default sneak-wrench pickup
    }
};
```

---

## `GoggleTooltipProvider` & `GoggleTooltipBuilder`

```java
@FunctionalInterface
public interface GoggleTooltipProvider {
    boolean addToGoggleTooltip(
            WorldAccess world,
            BlockPos pos,
            BlockStateSnapshot state,
            boolean isPlayerSneaking,
            GoggleTooltipBuilder tooltip
    );
}
```

### `GoggleTooltipBuilder` Methods

| Method | Description |
| :--- | :--- |
| `header(String)` | Adds an unindented white header line. |
| `headerTranslate(String key, Object... args)` | Adds a translatable white header line. |
| `text(String, TooltipStyle)` | Adds an indented plain text line (`indent = 1`). |
| `text(String, TooltipStyle, int indent)` | Adds a plain text line with explicit indent. |
| `translate(String key, TooltipStyle, Object... args)` | Adds an indented translatable line. |
| `translate(String key, TooltipStyle, int indent, Object... args)` | Adds a translatable line with explicit indent. |
| `stress(float impactPerRpm, float speedRpm)` | Formats Create-style kinetic stress impact readout. |
| `capacity(float capacityPerRpm, float speedRpm)` | Formats Create-style kinetic stress capacity readout. |
| `fluidTank(ResourceId fluidId, int amountMb, int capacityMb)` | Formats fluid tank readout in `mB`. |
| `progress(int percent)` | Formats a clamped `0–100%` progress readout. |
| `blankLine()` | Adds an empty spacer line. |
| `lines()` / `isEmpty()` | Inspects collected `TooltipLine` records. |

### `TooltipStyle` Values
`DEFAULT`, `GRAY`, `DARK_GRAY`, `WHITE`, `GOLD`, `YELLOW`, `GREEN`, `RED`, `AQUA`, `BLUE`, `LIGHT_PURPLE`

### Example

```java
GoggleTooltipProvider goggles = (world, pos, state, sneaking, tooltip) -> {
    tooltip.header("Hydraulic Press");
    tooltip.stress(4.0f, 32.0f);
    tooltip.fluidTank(ResourceId.minecraft("water"), 750, 2000);
    tooltip.progress(64);
    if (sneaking) {
        tooltip.text("Mode: High Pressure", TooltipStyle.GOLD);
    }
    return true;
};
```

---

## Inline vs Standalone Registration

- **Inline (recommended for kinetic blocks):** Pass `.wrenchBehavior(...)` and `.goggleTooltip(...)` directly on `KineticBlockSettings.builder(...)`.
- **Standalone (for any block ID):**
  ```java
  CreateRegistryService.INSTANCE.registerWrenchBehavior(blockId, toggleBehavior);
  CreateRegistryService.INSTANCE.registerGoggleTooltip(blockId, goggles);
  ```
