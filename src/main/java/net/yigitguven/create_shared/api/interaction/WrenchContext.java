package net.yigitguven.create_shared.api.interaction;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.block.BlockStateSnapshot;
import com.reveltechnologies.revel_lib.api.world.PlayerAccess;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

/**
 * Context supplied when a player interacts with a block using Create's Wrench.
 */
public record WrenchContext(
        WorldAccess world,
        BlockPos pos,
        Direction face,
        PlayerAccess player,
        boolean sneaking,
        BlockStateSnapshot state
) {
}
