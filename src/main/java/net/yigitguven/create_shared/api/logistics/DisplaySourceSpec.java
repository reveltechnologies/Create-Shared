package net.yigitguven.create_shared.api.logistics;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.Objects;
import java.util.function.Function;

/**
 * Registers a block as a Display Link data source.
 */
public record DisplaySourceSpec(
        ResourceId id,
        ResourceId blockId,
        Function<DisplayLinkContext, String> lineProvider
) {
    public DisplaySourceSpec {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(blockId, "blockId");
        Objects.requireNonNull(lineProvider, "lineProvider");
    }

    public static DisplaySourceSpec of(ResourceId id, ResourceId blockId, Function<DisplayLinkContext, String> lineProvider) {
        return new DisplaySourceSpec(id, blockId, lineProvider);
    }
}
