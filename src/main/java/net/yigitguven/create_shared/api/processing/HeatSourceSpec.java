package net.yigitguven.create_shared.api.processing;

import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.block.BlockStateSnapshot;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * Registers a block as a heat source for Create Steam Boilers and Basins.
 */
public record HeatSourceSpec(
        ResourceId blockId,
        HeatLevel heatLevel,
        Predicate<BlockStateSnapshot> statePredicate
) {
    public HeatSourceSpec {
        Objects.requireNonNull(blockId, "blockId");
        Objects.requireNonNull(heatLevel, "heatLevel");
        statePredicate = statePredicate == null ? state -> true : statePredicate;
    }

    public static HeatSourceSpec of(ResourceId blockId, HeatLevel heatLevel) {
        return new HeatSourceSpec(blockId, heatLevel, state -> true);
    }

    public static HeatSourceSpec conditional(ResourceId blockId, HeatLevel heatLevel, Predicate<BlockStateSnapshot> predicate) {
        return new HeatSourceSpec(blockId, heatLevel, predicate);
    }
}
