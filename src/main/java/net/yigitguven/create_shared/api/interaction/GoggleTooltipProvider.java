package net.yigitguven.create_shared.api.interaction;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.block.BlockStateSnapshot;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

/**
 * Provides Engineer's Goggles tooltip lines for a block or kinetic block entity.
 */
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
