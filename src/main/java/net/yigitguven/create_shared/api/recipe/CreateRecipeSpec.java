package net.yigitguven.create_shared.api.recipe;

import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.fluid.FluidStackData;
import com.reveltechnologies.revel_lib.api.resource.RecipeSpec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable cross-version specification for all Create recipe types.
 */
public final class CreateRecipeSpec {
    private final ResourceId id;
    private final CreateRecipeType type;
    private final List<RecipeSpec.Ingredient> itemIngredients;
    private final List<FluidIngredient> fluidIngredients;
    private final List<ProcessingOutput> itemResults;
    private final List<FluidStackData> fluidResults;
    private final int processingDuration;
    private final HeatCondition heatCondition;
    private final boolean keepHeldItem;
    private final List<String> pattern;
    private final Map<Character, RecipeSpec.Ingredient> key;
    private final boolean acceptMirrored;
    private final ResourceId transitionalItem;
    private final int loops;
    private final List<SequencedStep> sequence;

    private CreateRecipeSpec(Builder builder) {
        this.id = Objects.requireNonNull(builder.id, "id");
        this.type = Objects.requireNonNull(builder.type, "type");
        this.itemIngredients = List.copyOf(builder.itemIngredients);
        this.fluidIngredients = List.copyOf(builder.fluidIngredients);
        this.itemResults = List.copyOf(builder.itemResults);
        this.fluidResults = List.copyOf(builder.fluidResults);
        this.processingDuration = builder.processingDuration;
        this.heatCondition = builder.heatCondition;
        this.keepHeldItem = builder.keepHeldItem;
        this.pattern = List.copyOf(builder.pattern);
        this.key = Collections.unmodifiableMap(new LinkedHashMap<>(builder.key));
        this.acceptMirrored = builder.acceptMirrored;
        this.transitionalItem = builder.transitionalItem;
        this.loops = builder.loops;
        this.sequence = List.copyOf(builder.sequence);
    }

    public static Builder builder(ResourceId id, CreateRecipeType type) {
        return new Builder(id, type);
    }

    public static CreateRecipeSpec crushing(ResourceId id, RecipeSpec.Ingredient input, int duration, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.CRUSHING).ingredient(input).processingDuration(duration).results(outputs).build();
    }

    public static CreateRecipeSpec milling(ResourceId id, RecipeSpec.Ingredient input, int duration, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.MILLING).ingredient(input).processingDuration(duration).results(outputs).build();
    }

    public static CreateRecipeSpec pressing(ResourceId id, RecipeSpec.Ingredient input, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.PRESSING).ingredient(input).results(outputs).build();
    }

    public static CreateRecipeSpec cutting(ResourceId id, RecipeSpec.Ingredient input, int duration, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.CUTTING).ingredient(input).processingDuration(duration).results(outputs).build();
    }

    public static CreateRecipeSpec splashing(ResourceId id, RecipeSpec.Ingredient input, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.SPLASHING).ingredient(input).results(outputs).build();
    }

    public static CreateRecipeSpec haunting(ResourceId id, RecipeSpec.Ingredient input, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.HAUNTING).ingredient(input).results(outputs).build();
    }

    public static CreateRecipeSpec deploying(ResourceId id, RecipeSpec.Ingredient base, RecipeSpec.Ingredient held, boolean keepHeldItem, ProcessingOutput... outputs) {
        return builder(id, CreateRecipeType.DEPLOYING).ingredient(base).ingredient(held).keepHeldItem(keepHeldItem).results(outputs).build();
    }

    public static CreateRecipeSpec sandpaperPolishing(ResourceId id, RecipeSpec.Ingredient input, ProcessingOutput output) {
        return builder(id, CreateRecipeType.SANDPAPER_POLISHING).ingredient(input).result(output).build();
    }

    public static CreateRecipeSpec itemApplication(ResourceId id, RecipeSpec.Ingredient base, RecipeSpec.Ingredient applied, boolean keepHeldItem, ProcessingOutput output) {
        return builder(id, CreateRecipeType.ITEM_APPLICATION).ingredient(base).ingredient(applied).keepHeldItem(keepHeldItem).result(output).build();
    }

    public static CreateRecipeSpec filling(ResourceId id, RecipeSpec.Ingredient input, FluidIngredient fluid, ProcessingOutput output) {
        return builder(id, CreateRecipeType.FILLING).ingredient(input).fluidIngredient(fluid).result(output).build();
    }

    public static CreateRecipeSpec emptying(ResourceId id, RecipeSpec.Ingredient input, FluidStackData fluidOutput, ProcessingOutput itemOutput) {
        return builder(id, CreateRecipeType.EMPTYING).ingredient(input).fluidResult(fluidOutput).result(itemOutput).build();
    }

    public static CreateRecipeSpec mechanicalCrafting(ResourceId id, List<String> pattern, Map<Character, RecipeSpec.Ingredient> key, ProcessingOutput result) {
        return builder(id, CreateRecipeType.MECHANICAL_CRAFTING).pattern(pattern).key(key).result(result).build();
    }

    public static CreateRecipeSpec sequencedAssembly(
            ResourceId id,
            RecipeSpec.Ingredient input,
            ResourceId transitionalItem,
            int loops,
            List<SequencedStep> steps,
            ProcessingOutput... results
    ) {
        return builder(id, CreateRecipeType.SEQUENCED_ASSEMBLY)
                .ingredient(input)
                .transitionalItem(transitionalItem)
                .loops(loops)
                .sequence(steps)
                .results(results)
                .build();
    }

    public ResourceId id() { return id; }
    public CreateRecipeType type() { return type; }
    public List<RecipeSpec.Ingredient> itemIngredients() { return itemIngredients; }
    public List<FluidIngredient> fluidIngredients() { return fluidIngredients; }
    public List<ProcessingOutput> itemResults() { return itemResults; }
    public List<FluidStackData> fluidResults() { return fluidResults; }
    public int processingDuration() { return processingDuration; }
    public HeatCondition heatCondition() { return heatCondition; }
    public boolean keepHeldItem() { return keepHeldItem; }
    public List<String> pattern() { return pattern; }
    public Map<Character, RecipeSpec.Ingredient> key() { return key; }
    public boolean acceptMirrored() { return acceptMirrored; }
    public ResourceId transitionalItem() { return transitionalItem; }
    public int loops() { return loops; }
    public List<SequencedStep> sequence() { return sequence; }

    public static final class Builder {
        private final ResourceId id;
        private final CreateRecipeType type;
        private final List<RecipeSpec.Ingredient> itemIngredients = new ArrayList<>();
        private final List<FluidIngredient> fluidIngredients = new ArrayList<>();
        private final List<ProcessingOutput> itemResults = new ArrayList<>();
        private final List<FluidStackData> fluidResults = new ArrayList<>();
        private int processingDuration = 0;
        private HeatCondition heatCondition = HeatCondition.NONE;
        private boolean keepHeldItem = false;
        private List<String> pattern = List.of();
        private final Map<Character, RecipeSpec.Ingredient> key = new LinkedHashMap<>();
        private boolean acceptMirrored = true;
        private ResourceId transitionalItem;
        private int loops = 1;
        private final List<SequencedStep> sequence = new ArrayList<>();

        private Builder(ResourceId id, CreateRecipeType type) {
            this.id = Objects.requireNonNull(id, "id");
            this.type = Objects.requireNonNull(type, "type");
        }

        public Builder ingredient(RecipeSpec.Ingredient ingredient) {
            this.itemIngredients.add(Objects.requireNonNull(ingredient, "ingredient"));
            return this;
        }

        public Builder ingredients(RecipeSpec.Ingredient... ingredients) {
            Objects.requireNonNull(ingredients, "ingredients");
            for (RecipeSpec.Ingredient i : ingredients) {
                ingredient(i);
            }
            return this;
        }

        public Builder fluidIngredient(FluidIngredient ingredient) {
            this.fluidIngredients.add(Objects.requireNonNull(ingredient, "ingredient"));
            return this;
        }

        public Builder result(ProcessingOutput output) {
            this.itemResults.add(Objects.requireNonNull(output, "output"));
            return this;
        }

        public Builder results(ProcessingOutput... outputs) {
            Objects.requireNonNull(outputs, "outputs");
            for (ProcessingOutput o : outputs) {
                result(o);
            }
            return this;
        }

        public Builder fluidResult(FluidStackData fluid) {
            this.fluidResults.add(Objects.requireNonNull(fluid, "fluid"));
            return this;
        }

        public Builder processingDuration(int ticks) {
            if (ticks < 0) {
                throw new IllegalArgumentException("processingDuration must be >= 0");
            }
            this.processingDuration = ticks;
            return this;
        }

        public Builder heatCondition(HeatCondition heatCondition) {
            this.heatCondition = Objects.requireNonNull(heatCondition, "heatCondition");
            return this;
        }

        public Builder keepHeldItem(boolean keepHeldItem) {
            this.keepHeldItem = keepHeldItem;
            return this;
        }

        public Builder pattern(List<String> pattern) {
            this.pattern = List.copyOf(Objects.requireNonNull(pattern, "pattern"));
            return this;
        }

        public Builder key(Map<Character, RecipeSpec.Ingredient> key) {
            this.key.clear();
            this.key.putAll(Objects.requireNonNull(key, "key"));
            return this;
        }

        public Builder define(char symbol, RecipeSpec.Ingredient ingredient) {
            this.key.put(symbol, Objects.requireNonNull(ingredient, "ingredient"));
            return this;
        }

        public Builder acceptMirrored(boolean acceptMirrored) {
            this.acceptMirrored = acceptMirrored;
            return this;
        }

        public Builder transitionalItem(ResourceId itemId) {
            this.transitionalItem = Objects.requireNonNull(itemId, "itemId");
            return this;
        }

        public Builder loops(int loops) {
            if (loops < 1) {
                throw new IllegalArgumentException("loops must be >= 1");
            }
            this.loops = loops;
            return this;
        }

        public Builder step(SequencedStep step) {
            this.sequence.add(Objects.requireNonNull(step, "step"));
            return this;
        }

        public Builder sequence(List<SequencedStep> steps) {
            this.sequence.addAll(Objects.requireNonNull(steps, "steps"));
            return this;
        }

        public CreateRecipeSpec build() {
            return new CreateRecipeSpec(this);
        }
    }
}
