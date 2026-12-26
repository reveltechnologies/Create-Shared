package net.yigitguven.create_shared.api.contraption;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Vec3;
import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

/**
 * Runtime context for a block moving as part of a Create contraption.
 */
public interface ContraptionContext {
    WorldAccess world();

    BlockPos localPos();

    Vec3 worldPos();

    Vec3 motion();

    DataTag blockEntityData();

    boolean isStalled();

    void setStalled(boolean stalled);
}
