package net.yigitguven.create_shared.api.logistics;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

/**
 * Context passed to Display Link source and target callbacks.
 */
public record DisplayLinkContext(
        WorldAccess world,
        BlockPos sourcePos,
        BlockPos targetPos,
        int targetLine
) {
}
