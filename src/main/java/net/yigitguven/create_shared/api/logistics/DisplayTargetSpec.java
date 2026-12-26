package net.yigitguven.create_shared.api.logistics;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

/**
 * Registers a block as a Display Link target that receives text lines.
 */
public record DisplayTargetSpec(
        ResourceId id,
        ResourceId blockId,
        BiConsumer<DisplayLinkContext, List<String>> lineReceiver
) {
    public DisplayTargetSpec {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(blockId, "blockId");
        Objects.requireNonNull(lineReceiver, "lineReceiver");
    }

    public static DisplayTargetSpec of(ResourceId id, ResourceId blockId, BiConsumer<DisplayLinkContext, List<String>> lineReceiver) {
        return new DisplayTargetSpec(id, blockId, lineReceiver);
    }
}
