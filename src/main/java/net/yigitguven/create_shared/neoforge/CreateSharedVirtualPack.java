package net.yigitguven.create_shared.neoforge;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.reveltechnologies.revel_lib.api.resource.RecipeSpec;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.IoSupplier;
import net.yigitguven.create_shared.api.recipe.CreateRecipeSpec;
import net.yigitguven.create_shared.api.recipe.CreateRecipeType;
import net.yigitguven.create_shared.api.recipe.FluidIngredient;
import net.yigitguven.create_shared.api.recipe.HeatCondition;
import net.yigitguven.create_shared.api.recipe.ProcessingOutput;
import net.yigitguven.create_shared.api.recipe.SequencedStep;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * In-memory datapack that emits Create 6 recipe JSONs for all registered {@link CreateRecipeSpec}s.
 */
public final class CreateSharedVirtualPack implements PackResources {
    private static final String PACK_ID = "create_shared_virtual";
    private final Map<ResourceLocation, String> files = new LinkedHashMap<>();
    private final Set<String> namespaces;
    private final PackLocationInfo locationInfo;

    public CreateSharedVirtualPack(List<CreateRecipeSpec> recipes) {
        for (CreateRecipeSpec recipe : recipes) {
            ResourceLocation path = ResourceLocation.fromNamespaceAndPath(
                    recipe.id().namespace(),
                    "recipe/" + recipe.id().path() + ".json"
            );
            files.put(path, toJson(recipe).toString());
        }
        this.namespaces = files.keySet().stream()
                .map(ResourceLocation::getNamespace)
                .collect(Collectors.toUnmodifiableSet());
        this.locationInfo = new PackLocationInfo(
                PACK_ID,
                Component.literal("Create: Shared Virtual Recipes"),
                PackSource.BUILT_IN,
                Optional.empty()
        );
    }

    public Pack createPack() {
        return Pack.readMetaAndCreate(
                locationInfo,
                new Pack.ResourcesSupplier() {
                    @Override public PackResources openPrimary(PackLocationInfo info) { return CreateSharedVirtualPack.this; }
                    @Override public PackResources openFull(PackLocationInfo info, Pack.Metadata metadata) { return CreateSharedVirtualPack.this; }
                },
                PackType.SERVER_DATA,
                new PackSelectionConfig(true, Pack.Position.TOP, false)
        );
    }

    private static JsonObject toJson(CreateRecipeSpec recipe) {
        JsonObject root = new JsonObject();
        root.addProperty("type", recipe.type().createTypeId());

        if (recipe.type() == CreateRecipeType.MECHANICAL_CRAFTING) {
            JsonArray pattern = new JsonArray();
            for (String line : recipe.pattern()) {
                pattern.add(line);
            }
            root.add("pattern", pattern);

            JsonObject key = new JsonObject();
            for (Map.Entry<Character, RecipeSpec.Ingredient> entry : recipe.key().entrySet()) {
                key.add(String.valueOf(entry.getKey()), ingredientJson(entry.getValue()));
            }
            root.add("key", key);
            root.addProperty("accept_mirrored", recipe.acceptMirrored());
            if (!recipe.itemResults().isEmpty()) {
                root.add("result", outputJson(recipe.itemResults().get(0)));
            }
            return root;
        }

        if (recipe.type() == CreateRecipeType.SEQUENCED_ASSEMBLY) {
            if (!recipe.itemIngredients().isEmpty()) {
                root.add("ingredient", ingredientJson(recipe.itemIngredients().get(0)));
            }
            if (recipe.transitionalItem() != null) {
                JsonObject trans = new JsonObject();
                trans.addProperty("id", recipe.transitionalItem().toString());
                root.add("transitional_item", trans);
            }
            root.addProperty("loops", recipe.loops());

            JsonArray seq = new JsonArray();
            for (SequencedStep step : recipe.sequence()) {
                JsonObject s = new JsonObject();
                s.addProperty("type", step.type().createTypeId());
                JsonArray ing = new JsonArray();
                JsonObject transIng = new JsonObject();
                transIng.addProperty("item", recipe.transitionalItem() != null ? recipe.transitionalItem().toString() : "minecraft:air");
                ing.add(transIng);
                if (step.extraIngredient() != null) {
                    ing.add(ingredientJson(step.extraIngredient()));
                }
                if (step.fluidIngredient() != null) {
                    ing.add(fluidIngredientJson(step.fluidIngredient()));
                }
                s.add("ingredients", ing);
                if (step.keepHeldItem()) {
                    s.addProperty("keep_held_item", true);
                }
                JsonArray res = new JsonArray();
                JsonObject transRes = new JsonObject();
                transRes.addProperty("id", recipe.transitionalItem() != null ? recipe.transitionalItem().toString() : "minecraft:air");
                res.add(transRes);
                s.add("results", res);
                seq.add(s);
            }
            root.add("sequence", seq);

            JsonArray results = new JsonArray();
            for (ProcessingOutput out : recipe.itemResults()) {
                results.add(outputJson(out));
            }
            root.add("results", results);
            return root;
        }

        JsonArray ingredients = new JsonArray();
        for (RecipeSpec.Ingredient ing : recipe.itemIngredients()) {
            ingredients.add(ingredientJson(ing));
        }
        for (FluidIngredient fluid : recipe.fluidIngredients()) {
            ingredients.add(fluidIngredientJson(fluid));
        }
        root.add("ingredients", ingredients);

        JsonArray results = new JsonArray();
        for (ProcessingOutput out : recipe.itemResults()) {
            results.add(outputJson(out));
        }
        for (var fluidOut : recipe.fluidResults()) {
            JsonObject f = new JsonObject();
            f.addProperty("id", fluidOut.fluidId().toString());
            f.addProperty("amount", fluidOut.amountMb());
            results.add(f);
        }
        root.add("results", results);

        if (recipe.processingDuration() > 0) {
            root.addProperty("processing_time", recipe.processingDuration());
        }
        if (recipe.heatCondition() != HeatCondition.NONE) {
            root.addProperty("heat_requirement", recipe.heatCondition().serializedName());
        }
        if (recipe.keepHeldItem()) {
            root.addProperty("keep_held_item", true);
        }

        return root;
    }

    private static JsonObject ingredientJson(RecipeSpec.Ingredient ing) {
        JsonObject obj = new JsonObject();
        if (ing.isTag()) {
            obj.addProperty("tag", ing.id().toString());
        } else {
            obj.addProperty("item", ing.id().toString());
        }
        return obj;
    }

    private static JsonObject fluidIngredientJson(FluidIngredient fluid) {
        JsonObject obj = new JsonObject();
        obj.addProperty("type", fluid.isTag() ? "fluid_tag" : "fluid_stack");
        if (fluid.isTag()) {
            obj.addProperty("fluid_tag", fluid.id().toString());
        } else {
            obj.addProperty("fluid", fluid.id().toString());
        }
        obj.addProperty("amount", fluid.amountMb());
        return obj;
    }

    private static JsonObject outputJson(ProcessingOutput out) {
        JsonObject obj = new JsonObject();
        obj.addProperty("id", out.itemId().toString());
        if (out.count() > 1) {
            obj.addProperty("count", out.count());
        }
        if (out.chance() < 1.0f) {
            obj.addProperty("chance", out.chance());
        }
        return obj;
    }

    @Override
    public IoSupplier<InputStream> getRootResource(String... elements) {
        return null;
    }

    @Override
    public IoSupplier<InputStream> getResource(PackType packType, ResourceLocation location) {
        if (packType != PackType.SERVER_DATA) {
            return null;
        }
        String content = files.get(location);
        if (content == null) {
            return null;
        }
        byte[] bytes = content.getBytes(StandardCharsets.UTF_8);
        return () -> new ByteArrayInputStream(bytes);
    }

    @Override
    public void listResources(PackType packType, String namespace, String path, ResourceOutput output) {
        if (packType != PackType.SERVER_DATA) {
            return;
        }
        for (Map.Entry<ResourceLocation, String> entry : files.entrySet()) {
            ResourceLocation id = entry.getKey();
            if (id.getNamespace().equals(namespace) && id.getPath().startsWith(path)) {
                byte[] bytes = entry.getValue().getBytes(StandardCharsets.UTF_8);
                output.accept(id, () -> new ByteArrayInputStream(bytes));
            }
        }
    }

    @Override
    public Set<String> getNamespaces(PackType packType) {
        return packType == PackType.SERVER_DATA ? namespaces : Collections.emptySet();
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getMetadataSection(MetadataSectionSerializer<T> deserializer) {
        if (deserializer == PackMetadataSection.TYPE) {
            return (T) new PackMetadataSection(Component.literal("Create: Shared Virtual Recipes"), 48);
        }
        return null;
    }

    @Override
    public PackLocationInfo location() {
        return locationInfo;
    }

    @Override
    public void close() {
    }
}
