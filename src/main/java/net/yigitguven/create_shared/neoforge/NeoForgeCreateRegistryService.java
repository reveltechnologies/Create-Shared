package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.ResourceId;
import com.simibubi.create.api.boiler.BoilerHeater;
import com.simibubi.create.api.stress.BlockStressValues;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yigitguven.create_shared.api.CreateRegistryService;
import net.yigitguven.create_shared.api.contraption.ContraptionInteractionBehavior;
import net.yigitguven.create_shared.api.contraption.ContraptionMovementBehavior;
import net.yigitguven.create_shared.api.fan.FanProcessingTypeSpec;
import net.yigitguven.create_shared.api.interaction.GoggleTooltipProvider;
import net.yigitguven.create_shared.api.interaction.WrenchBehavior;
import net.yigitguven.create_shared.api.kinetic.KineticBlockEntitySettings;
import net.yigitguven.create_shared.api.kinetic.KineticBlockSettings;
import net.yigitguven.create_shared.api.logistics.ArmInteractionPointSpec;
import net.yigitguven.create_shared.api.logistics.DisplaySourceSpec;
import net.yigitguven.create_shared.api.logistics.DisplayTargetSpec;
import net.yigitguven.create_shared.api.ponder.PonderSceneSpec;
import net.yigitguven.create_shared.api.ponder.PonderTagSpec;
import net.yigitguven.create_shared.api.processing.HeatSourceSpec;
import net.yigitguven.create_shared.api.recipe.CreateRecipeSpec;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class NeoForgeCreateRegistryService implements CreateRegistryService {
    private static final Map<ResourceId, KineticBlockSettings> KINETIC_BLOCKS = new LinkedHashMap<>();
    private static final Map<ResourceId, KineticBlockEntitySettings> KINETIC_BLOCK_ENTITIES = new LinkedHashMap<>();
    private static final Map<ResourceId, Supplier<Block>> REGISTERED_BLOCKS = new LinkedHashMap<>();
    private static final Map<ResourceId, Supplier<BlockEntityType<? extends CreateSharedKineticBlockEntity>>> REGISTERED_BE_TYPES = new LinkedHashMap<>();
    private static final Map<ResourceId, Double> STRESS_IMPACTS = new LinkedHashMap<>();
    private static final Map<ResourceId, Double> STRESS_CAPACITIES = new LinkedHashMap<>();
    private static final List<CreateRecipeSpec> RECIPES = new ArrayList<>();
    static final List<PonderSceneSpec> PONDER_SCENES = new ArrayList<>();
    static final List<PonderTagSpec> PONDER_TAGS = new ArrayList<>();
    private static final List<FanProcessingTypeSpec> FAN_PROCESSING_TYPES = new ArrayList<>();
    private static final List<HeatSourceSpec> HEAT_SOURCES = new ArrayList<>();
    private static final Map<ResourceId, ContraptionMovementBehavior> MOVEMENT_BEHAVIORS = new LinkedHashMap<>();
    private static final Map<ResourceId, ContraptionInteractionBehavior> INTERACTION_BEHAVIORS = new LinkedHashMap<>();
    private static final List<DisplaySourceSpec> DISPLAY_SOURCES = new ArrayList<>();
    private static final List<DisplayTargetSpec> DISPLAY_TARGETS = new ArrayList<>();
    private static final List<ArmInteractionPointSpec> ARM_POINTS = new ArrayList<>();
    private static final Map<ResourceId, WrenchBehavior> WRENCH_BEHAVIORS = new LinkedHashMap<>();
    private static final Map<ResourceId, GoggleTooltipProvider> GOGGLE_TOOLTIPS = new LinkedHashMap<>();

    @Override
    public void registerKineticBlock(String modId, String name, KineticBlockSettings settings) {
        ResourceId id = ResourceId.of(modId, name);
        KINETIC_BLOCKS.put(id, settings);
        if (settings.stressImpact() > 0.0) {
            STRESS_IMPACTS.put(id, settings.stressImpact());
        }
        if (settings.stressCapacity() > 0.0) {
            STRESS_CAPACITIES.put(id, settings.stressCapacity());
        }
    }

    @Override
    public void registerKineticBlockEntity(String modId, String name, KineticBlockEntitySettings settings) {
        KINETIC_BLOCK_ENTITIES.put(ResourceId.of(modId, name), settings);
    }

    @Override
    public void registerStressImpact(ResourceId blockId, double impact) {
        STRESS_IMPACTS.put(blockId, impact);
    }

    @Override
    public void registerStressCapacity(ResourceId blockId, double capacity) {
        STRESS_CAPACITIES.put(blockId, capacity);
    }

    @Override
    public void registerCreateRecipe(CreateRecipeSpec recipe) {
        RECIPES.add(recipe);
    }

    @Override
    public void registerPonderScene(PonderSceneSpec scene) {
        PONDER_SCENES.add(scene);
    }

    @Override
    public void registerPonderTag(PonderTagSpec tag) {
        PONDER_TAGS.add(tag);
    }

    @Override
    public void registerFanProcessingType(FanProcessingTypeSpec spec) {
        FAN_PROCESSING_TYPES.add(spec);
    }

    @Override
    public void registerHeatSource(HeatSourceSpec spec) {
        HEAT_SOURCES.add(spec);
    }

    @Override
    public void registerContraptionMovementBehavior(ResourceId blockId, ContraptionMovementBehavior behavior) {
        MOVEMENT_BEHAVIORS.put(blockId, behavior);
    }

    @Override
    public void registerContraptionInteractionBehavior(ResourceId blockId, ContraptionInteractionBehavior behavior) {
        INTERACTION_BEHAVIORS.put(blockId, behavior);
    }

    @Override
    public void registerDisplaySource(DisplaySourceSpec spec) {
        DISPLAY_SOURCES.add(spec);
    }

    @Override
    public void registerDisplayTarget(DisplayTargetSpec spec) {
        DISPLAY_TARGETS.add(spec);
    }

    @Override
    public void registerArmInteractionPoint(ArmInteractionPointSpec spec) {
        ARM_POINTS.add(spec);
    }

    @Override
    public void registerWrenchBehavior(ResourceId blockId, WrenchBehavior behavior) {
        WRENCH_BEHAVIORS.put(blockId, behavior);
    }

    @Override
    public void registerGoggleTooltip(ResourceId blockId, GoggleTooltipProvider provider) {
        GOGGLE_TOOLTIPS.put(blockId, provider);
    }

    public static void attachAll(IEventBus modEventBus) {
        Map<String, DeferredRegister<Block>> blockRegs = new LinkedHashMap<>();
        Map<String, DeferredRegister<Item>> itemRegs = new LinkedHashMap<>();
        Map<String, DeferredRegister<BlockEntityType<?>>> beRegs = new LinkedHashMap<>();

        for (Map.Entry<ResourceId, KineticBlockSettings> entry : KINETIC_BLOCKS.entrySet()) {
            ResourceId id = entry.getKey();
            KineticBlockSettings settings = entry.getValue();
            var blocks = blockRegs.computeIfAbsent(id.namespace(), ns -> DeferredRegister.create(Registries.BLOCK, ns));
            var items = itemRegs.computeIfAbsent(id.namespace(), ns -> DeferredRegister.create(Registries.ITEM, ns));

            Supplier<Block> blockSupplier = blocks.register(id.path(), () ->
                    new CreateSharedKineticBlock(
                            CreateSharedKineticBlock.toMcProperties(settings.blockSettings()),
                            settings,
                            () -> REGISTERED_BE_TYPES.get(settings.kineticBlockEntityId()).get()
                    ));
            REGISTERED_BLOCKS.put(id, blockSupplier);
            items.register(id.path(), () -> new BlockItem(blockSupplier.get(), new Item.Properties()));
        }

        for (Map.Entry<ResourceId, KineticBlockEntitySettings> entry : KINETIC_BLOCK_ENTITIES.entrySet()) {
            ResourceId id = entry.getKey();
            KineticBlockEntitySettings settings = entry.getValue();
            var bes = beRegs.computeIfAbsent(id.namespace(), ns -> DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ns));

            Supplier<BlockEntityType<? extends CreateSharedKineticBlockEntity>> beSupplier = bes.register(id.path(), () -> {
                Block[] valid = settings.validBlocks().stream()
                        .map(bid -> REGISTERED_BLOCKS.containsKey(bid)
                                ? REGISTERED_BLOCKS.get(bid).get()
                                : BuiltInRegistries.BLOCK.get(CreateSharedTypeConverters.toMcId(bid)))
                        .toArray(Block[]::new);
                return BlockEntityType.Builder.of(
                        (pos, state) -> new CreateSharedKineticBlockEntity(
                                REGISTERED_BE_TYPES.get(id).get(),
                                pos,
                                state,
                                settings.factory()
                        ),
                        valid
                ).build(null);
            });
            REGISTERED_BE_TYPES.put(id, beSupplier);
        }

        blockRegs.values().forEach(r -> r.register(modEventBus));
        itemRegs.values().forEach(r -> r.register(modEventBus));
        beRegs.values().forEach(r -> r.register(modEventBus));

        modEventBus.addListener(NeoForgeCreateRegistryService::onCommonSetup);
        modEventBus.addListener(NeoForgeCreateRegistryService::onAddPackFinders);
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            for (Map.Entry<ResourceId, Double> entry : STRESS_IMPACTS.entrySet()) {
                Block block = BuiltInRegistries.BLOCK.get(CreateSharedTypeConverters.toMcId(entry.getKey()));
                double impact = entry.getValue();
                BlockStressValues.IMPACTS.register(block, () -> impact);
            }
            for (Map.Entry<ResourceId, Double> entry : STRESS_CAPACITIES.entrySet()) {
                Block block = BuiltInRegistries.BLOCK.get(CreateSharedTypeConverters.toMcId(entry.getKey()));
                double cap = entry.getValue();
                BlockStressValues.CAPACITIES.register(block, () -> cap);
            }
            for (HeatSourceSpec spec : HEAT_SOURCES) {
                Block block = BuiltInRegistries.BLOCK.get(CreateSharedTypeConverters.toMcId(spec.blockId()));
                BoilerHeater.REGISTRY.register(block, (level, pos, state) -> {
                    if (!spec.statePredicate().test(CreateSharedTypeConverters.toSnapshot(state))) {
                        return -1;
                    }
                    return switch (spec.heatLevel()) {
                        case NONE -> -1;
                        case SMOULDERING, FADING -> 0;
                        case KINDLED -> 1;
                        case SEETHING -> 2;
                    };
                });
            }
            CreateSharedNeoForge.LOGGER.info(
                    "Create: Shared setup complete ({} kinetic blocks, {} recipes, {} heat sources, {} ponder scenes).",
                    KINETIC_BLOCKS.size(), RECIPES.size(), HEAT_SOURCES.size(), PONDER_SCENES.size()
            );
        });
    }

    private static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA && !RECIPES.isEmpty()) {
            CreateSharedVirtualPack virtualPack = new CreateSharedVirtualPack(RECIPES);
            event.addRepositorySource(consumer -> consumer.accept(virtualPack.createPack()));
        }
    }
}
