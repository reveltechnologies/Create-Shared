package net.yigitguven.create_shared.api.recipe;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.Objects;

/**
 * Fluid ingredient for Create processing recipes.
 */
public record FluidIngredient(ResourceId id, boolean isTag, int amountMb) {
    public FluidIngredient {
        Objects.requireNonNull(id, "id");
        if (amountMb < 1) {
            throw new IllegalArgumentException("amountMb must be >= 1");
        }
    }

    public static FluidIngredient fluid(ResourceId fluidId, int amountMb) {
        return new FluidIngredient(fluidId, false, amountMb);
    }

    public static FluidIngredient tag(ResourceId fluidTagId, int amountMb) {
        return new FluidIngredient(fluidTagId, true, amountMb);
    }
}
