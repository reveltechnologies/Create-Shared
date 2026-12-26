package net.yigitguven.create_shared.api.logistics;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.Objects;

/**
 * Registers a block type as a valid Mechanical Arm interaction point.
 */
public record ArmInteractionPointSpec(
        ResourceId id,
        ResourceId blockId,
        ArmInteractionMode mode
) {
    public ArmInteractionPointSpec {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(blockId, "blockId");
        Objects.requireNonNull(mode, "mode");
    }

    public static ArmInteractionPointSpec of(ResourceId id, ResourceId blockId, ArmInteractionMode mode) {
        return new ArmInteractionPointSpec(id, blockId, mode);
    }
}
