package net.yigitguven.create_shared.api.recipe;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.Objects;

/**
 * Item output for Create processing recipes, with optional drop probability.
 */
public record ProcessingOutput(ResourceId itemId, int count, float chance) {
    public ProcessingOutput {
        Objects.requireNonNull(itemId, "itemId");
        if (count < 1) {
            throw new IllegalArgumentException("count must be >= 1");
        }
        if (chance < 0.0f || chance > 1.0f) {
            throw new IllegalArgumentException("chance must be between 0.0 and 1.0");
        }
    }

    public static ProcessingOutput of(ResourceId itemId) {
        return new ProcessingOutput(itemId, 1, 1.0f);
    }

    public static ProcessingOutput of(ResourceId itemId, int count) {
        return new ProcessingOutput(itemId, count, 1.0f);
    }

    public static ProcessingOutput chance(ResourceId itemId, int count, float chance) {
        return new ProcessingOutput(itemId, count, chance);
    }
}
