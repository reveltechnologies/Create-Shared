[← Back to Wiki Home](Home)

# Create Recipes

Package: `net.yigitguven.create_shared.api.recipe`

Create Shared supports all 15 Create recipe types in pure Java. On platform branches (such as `1.21.1-neoforge`), registered `CreateRecipeSpec` entries are emitted automatically into an in-memory virtual datapack (`CreateSharedVirtualPack`).

## On This Page

- [All 15 Supported Recipe Types](#all-15-supported-recipe-types)
- [Supporting Records & Enums](#supporting-records--enums)
- [Static Factory Methods](#static-factory-methods)
- [Examples](#examples)
- [Fluent Builder API](#fluent-builder-api)

---

## All 15 Supported Recipe Types

| `CreateRecipeType` | Create Type ID |
| :--- | :--- |
| `CRUSHING` | `create:crushing` |
| `MILLING` | `create:milling` |
| `MIXING` | `create:mixing` |
| `COMPACTING` | `create:compacting` |
| `PRESSING` | `create:pressing` |
| `CUTTING` | `create:cutting` |
| `SPLASHING` | `create:splashing` |
| `HAUNTING` | `create:haunting` |
| `DEPLOYING` | `create:deploying` |
| `SANDPAPER_POLISHING` | `create:sandpaper_polishing` |
| `FILLING` | `create:filling` |
| `EMPTYING` | `create:emptying` |
| `ITEM_APPLICATION` | `create:item_application` |
| `MECHANICAL_CRAFTING` | `create:mechanical_crafting` |
| `SEQUENCED_ASSEMBLY` | `create:sequenced_assembly` |

---

## Supporting Records & Enums

- **`HeatCondition`**: `NONE` (`"none"`), `HEATED` (`"heated"`), `SUPERHEATED` (`"superheated"`).
- **`ProcessingOutput(ResourceId itemId, int count, float chance)`**:
  - `ProcessingOutput.of(itemId)`
  - `ProcessingOutput.of(itemId, count)`
  - `ProcessingOutput.chance(itemId, count, chance)` (`0.0f` to `1.0f`)
- **`FluidIngredient(ResourceId id, boolean isTag, int amountMb)`**:
  - `FluidIngredient.fluid(fluidId, amountMb)`
  - `FluidIngredient.tag(fluidTagId, amountMb)`
- **`SequencedStep`**:
  - `SequencedStep.pressing()`
  - `SequencedStep.cutting()`
  - `SequencedStep.deploying(RecipeSpec.Ingredient heldItem)`
  - `SequencedStep.deploying(RecipeSpec.Ingredient heldItem, boolean keepHeldItem)`
  - `SequencedStep.filling(FluidIngredient fluid)`

---

## Static Factory Methods

On `CreateRecipeSpec`:
- `crushing(id, input, duration, outputs...)`
- `milling(id, input, duration, outputs...)`
- `pressing(id, input, outputs...)`
- `cutting(id, input, duration, outputs...)`
- `splashing(id, input, outputs...)`
- `haunting(id, input, outputs...)`
- `deploying(id, base, held, keepHeldItem, outputs...)`
- `sandpaperPolishing(id, input, output)`
- `itemApplication(id, base, applied, keepHeldItem, output)`
- `filling(id, input, fluid, output)`
- `emptying(id, input, fluidOutput, itemOutput)`
- `mechanicalCrafting(id, pattern, key, result)`
- `sequencedAssembly(id, input, transitionalItem, loops, steps, results...)`

For `MIXING` and `COMPACTING` (or any recipe needing `heatCondition` or extra fluids), use `CreateRecipeSpec.builder(id, type)`.

---

## Examples

```java
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.fluid.FluidStackData;
import com.reveltechnologies.revel_lib.api.resource.RecipeSpec;
import net.yigitguven.create_shared.api.CreateIds;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.recipe.*;

import java.util.List;
import java.util.Map;

public final class ModCreateRecipes {
    public static void register() {
        CreateRegistryService create = CreateRegistryService.INSTANCE;

        // Crushing with chance byproduct
        create.registerCreateRecipe(CreateRecipeSpec.crushing(
                ResourceId.of("myaddon", "crushing/raw_steel"),
                RecipeSpec.Ingredient.item(ResourceId.of("myaddon", "raw_steel")),
                250,
                ProcessingOutput.of(ResourceId.of("myaddon", "steel_dust"), 1),
                ProcessingOutput.chance(ResourceId.of("myaddon", "steel_nugget"), 2, 0.25f)
        ));

        // Heated mixing with fluid input
        create.registerCreateRecipe(CreateRecipeSpec.builder(
                        ResourceId.of("myaddon", "mixing/molten_alloy"),
                        CreateRecipeType.MIXING)
                .ingredient(RecipeSpec.Ingredient.item(CreateIds.ANDESITE_ALLOY))
                .fluidIngredient(FluidIngredient.fluid(ResourceId.minecraft("lava"), 250))
                .heatCondition(HeatCondition.HEATED)
                .result(ProcessingOutput.of(ResourceId.of("myaddon", "hot_alloy"), 2))
                .build());

        // Filling & Emptying
        create.registerCreateRecipe(CreateRecipeSpec.filling(
                ResourceId.of("myaddon", "filling/water_core"),
                RecipeSpec.Ingredient.item(ResourceId.of("myaddon", "empty_core")),
                FluidIngredient.fluid(ResourceId.minecraft("water"), 500),
                ProcessingOutput.of(ResourceId.of("myaddon", "water_core"))
        ));

        create.registerCreateRecipe(CreateRecipeSpec.emptying(
                ResourceId.of("myaddon", "emptying/water_core"),
                RecipeSpec.Ingredient.item(ResourceId.of("myaddon", "water_core")),
                FluidStackData.of(ResourceId.minecraft("water"), 500),
                ProcessingOutput.of(ResourceId.of("myaddon", "empty_core"))
        ));

        // Mechanical Crafting
        create.registerCreateRecipe(CreateRecipeSpec.mechanicalCrafting(
                ResourceId.of("myaddon", "mechanical_crafting/super_gear"),
                List.of(
                        " B ",
                        "BSB",
                        " B "
                ),
                Map.of(
                        'B', RecipeSpec.Ingredient.item(CreateIds.BRASS_INGOT),
                        'S', RecipeSpec.Ingredient.item(CreateIds.SHAFT)
                ),
                ProcessingOutput.of(ResourceId.of("myaddon", "super_gear"))
        ));

        // Sequenced Assembly
        create.registerCreateRecipe(CreateRecipeSpec.sequencedAssembly(
                ResourceId.of("myaddon", "sequenced_assembly/precision_core"),
                RecipeSpec.Ingredient.item(CreateIds.BRASS_CASING),
                ResourceId.of("myaddon", "incomplete_precision_core"),
                3,
                List.of(
                        SequencedStep.deploying(RecipeSpec.Ingredient.item(CreateIds.COGWHEEL)),
                        SequencedStep.pressing(),
                        SequencedStep.filling(FluidIngredient.fluid(ResourceId.minecraft("water"), 100))
                ),
                ProcessingOutput.chance(ResourceId.of("myaddon", "precision_core"), 1, 0.9f),
                ProcessingOutput.chance(CreateIds.BRASS_INGOT, 1, 0.1f)
        ));
    }
}
```

---

## Fluent Builder API

| Method | Description |
| :--- | :--- |
| `ingredient(RecipeSpec.Ingredient)` / `ingredients(...)` | Adds item or tag input ingredients. |
| `fluidIngredient(FluidIngredient)` | Adds a fluid or fluid-tag input. |
| `result(ProcessingOutput)` / `results(...)` | Adds item output(s) with optional probability. |
| `fluidResult(FluidStackData)` | Adds a fluid output. |
| `processingDuration(int ticks)` | Processing time in ticks (`>= 0`). |
| `heatCondition(HeatCondition)` | Required Blaze Burner heat level. |
| `keepHeldItem(boolean)` | Keeps deployed/applied item instead of consuming it. |
| `pattern(List<String>)` / `key(Map)` / `define(char, Ingredient)` | Mechanical Crafting grid shape. |
| `acceptMirrored(boolean)` | Whether Mechanical Crafting accepts mirrored layouts (default `true`). |
| `transitionalItem(ResourceId)` | Transitional item ID for Sequenced Assembly. |
| `loops(int)` | Loop count for Sequenced Assembly (default `1`). |
| `step(SequencedStep)` / `sequence(List<SequencedStep>)` | Ordered Sequenced Assembly steps. |
