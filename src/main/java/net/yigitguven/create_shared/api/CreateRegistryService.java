package net.yigitguven.create_shared.api;

import com.reveltechnologies.revel_lib.api.ResourceId;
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

import java.util.ServiceLoader;

/**
 * Cross-loader, cross-version registration service for Create content and integrations.
 * Loaded via {@link ServiceLoader} from the active platform implementation branch.
 */
public interface CreateRegistryService {
    CreateRegistryService INSTANCE = ServiceLoader.load(CreateRegistryService.class)
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("No platform CreateRegistryService implementation found!"));

    default void registerKineticBlock(String modId, String name, KineticBlockSettings settings) {
        throw new UnsupportedOperationException("registerKineticBlock is not implemented by this platform adapter yet.");
    }

    default ResourceId registerKineticBlock(ResourceId id, KineticBlockSettings settings) {
        registerKineticBlock(id.namespace(), id.path(), settings);
        return id;
    }

    default void registerKineticBlockEntity(String modId, String name, KineticBlockEntitySettings settings) {
        throw new UnsupportedOperationException("registerKineticBlockEntity is not implemented by this platform adapter yet.");
    }

    default ResourceId registerKineticBlockEntity(ResourceId id, KineticBlockEntitySettings settings) {
        registerKineticBlockEntity(id.namespace(), id.path(), settings);
        return id;
    }

    default void registerStressImpact(ResourceId blockId, double impact) {
        throw new UnsupportedOperationException("registerStressImpact is not implemented by this platform adapter yet.");
    }

    default void registerStressCapacity(ResourceId blockId, double capacity) {
        throw new UnsupportedOperationException("registerStressCapacity is not implemented by this platform adapter yet.");
    }

    default void registerCreateRecipe(CreateRecipeSpec recipe) {
        throw new UnsupportedOperationException("registerCreateRecipe is not implemented by this platform adapter yet.");
    }

    default void registerPonderScene(PonderSceneSpec scene) {
        throw new UnsupportedOperationException("registerPonderScene is not implemented by this platform adapter yet.");
    }

    default void registerPonderTag(PonderTagSpec tag) {
        throw new UnsupportedOperationException("registerPonderTag is not implemented by this platform adapter yet.");
    }

    default void registerFanProcessingType(FanProcessingTypeSpec spec) {
        throw new UnsupportedOperationException("registerFanProcessingType is not implemented by this platform adapter yet.");
    }

    default void registerHeatSource(HeatSourceSpec spec) {
        throw new UnsupportedOperationException("registerHeatSource is not implemented by this platform adapter yet.");
    }

    default void registerContraptionMovementBehavior(ResourceId blockId, ContraptionMovementBehavior behavior) {
        throw new UnsupportedOperationException("registerContraptionMovementBehavior is not implemented by this platform adapter yet.");
    }

    default void registerContraptionInteractionBehavior(ResourceId blockId, ContraptionInteractionBehavior behavior) {
        throw new UnsupportedOperationException("registerContraptionInteractionBehavior is not implemented by this platform adapter yet.");
    }

    default void registerDisplaySource(DisplaySourceSpec spec) {
        throw new UnsupportedOperationException("registerDisplaySource is not implemented by this platform adapter yet.");
    }

    default void registerDisplayTarget(DisplayTargetSpec spec) {
        throw new UnsupportedOperationException("registerDisplayTarget is not implemented by this platform adapter yet.");
    }

    default void registerArmInteractionPoint(ArmInteractionPointSpec spec) {
        throw new UnsupportedOperationException("registerArmInteractionPoint is not implemented by this platform adapter yet.");
    }

    default void registerWrenchBehavior(ResourceId blockId, WrenchBehavior behavior) {
        throw new UnsupportedOperationException("registerWrenchBehavior is not implemented by this platform adapter yet.");
    }

    default void registerGoggleTooltip(ResourceId blockId, GoggleTooltipProvider provider) {
        throw new UnsupportedOperationException("registerGoggleTooltip is not implemented by this platform adapter yet.");
    }
}
