package net.yigitguven.create_shared.api.fan;

import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.ResourceId;

/**
 * Snapshot of an Encased Fan air current at a block position.
 */
public record AirCurrentInfo(
        Direction flowDirection,
        boolean pushing,
        float speedRpm,
        int distance,
        ResourceId processingTypeId
) {
}
