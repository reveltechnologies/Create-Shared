package net.yigitguven.create_shared.api.recipe;

import com.reveltechnologies.revel_lib.api.resource.RecipeSpec;

import java.util.Objects;

/**
 * A single processing step inside a {@link CreateRecipeType#SEQUENCED_ASSEMBLY} recipe.
 */
public record SequencedStep(
        CreateRecipeType type,
        RecipeSpec.Ingredient extraIngredient,
        FluidIngredient fluidIngredient,
        boolean keepHeldItem
) {
    public SequencedStep {
        Objects.requireNonNull(type, "type");
    }

    public static SequencedStep pressing() {
        return new SequencedStep(CreateRecipeType.PRESSING, null, null, false);
    }

    public static SequencedStep cutting() {
        return new SequencedStep(CreateRecipeType.CUTTING, null, null, false);
    }

    public static SequencedStep deploying(RecipeSpec.Ingredient heldItem, boolean keepHeldItem) {
        Objects.requireNonNull(heldItem, "heldItem");
        return new SequencedStep(CreateRecipeType.DEPLOYING, heldItem, null, keepHeldItem);
    }

    public static SequencedStep deploying(RecipeSpec.Ingredient heldItem) {
        return deploying(heldItem, false);
    }

    public static SequencedStep filling(FluidIngredient fluid) {
        Objects.requireNonNull(fluid, "fluid");
        return new SequencedStep(CreateRecipeType.FILLING, null, fluid, false);
    }
}
