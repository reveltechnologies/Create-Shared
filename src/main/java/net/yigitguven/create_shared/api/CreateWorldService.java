package net.yigitguven.create_shared.api;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.world.PlayerAccess;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import net.yigitguven.create_shared.api.fan.AirCurrentInfo;
import net.yigitguven.create_shared.api.kinetic.KineticNetworkInfo;
import net.yigitguven.create_shared.api.processing.HeatLevel;
import net.yigitguven.create_shared.api.storage.VaultAccess;
import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.Optional;
import java.util.ServiceLoader;

/**
 * Cross-loader, cross-version runtime query facade for Create world state.
 */
public interface CreateWorldService {
    CreateWorldService INSTANCE = ServiceLoader.load(CreateWorldService.class)
            .findFirst()
            .orElse(new CreateWorldService() {});

    default float getKineticSpeed(WorldAccess world, BlockPos pos) {
        return 0.0f;
    }

    default float getKineticStressImpact(WorldAccess world, BlockPos pos) {
        return 0.0f;
    }

    default float getKineticStressCapacity(WorldAccess world, BlockPos pos) {
        return 0.0f;
    }

    default boolean isOverstressed(WorldAccess world, BlockPos pos) {
        return false;
    }

    default Optional<KineticNetworkInfo> getNetworkInfo(WorldAccess world, BlockPos pos) {
        return Optional.empty();
    }

    default HeatLevel getHeatLevel(WorldAccess world, BlockPos pos) {
        return HeatLevel.NONE;
    }

    default Optional<AirCurrentInfo> getAirCurrentAt(WorldAccess world, BlockPos pos) {
        return Optional.empty();
    }

    default boolean isWearingGoggles(PlayerAccess player) {
        return false;
    }

    default boolean isHoldingWrench(PlayerAccess player) {
        return false;
    }

    default String getCreateVersion() {
        return "unknown";
    }

    default boolean isItemVault(ResourceId blockId) {
        if (blockId == null) {
            return false;
        }
        String ns = blockId.namespace();
        String path = blockId.path();
        boolean validNamespace = ns.equals(CreateIds.MOD_ID)
                || ns.contains("vibrant_vaults")
                || ns.contains("vibrantvaults");
        boolean validPath = path.contains("vault") || path.contains("shipping_container");
        return validNamespace && validPath;
    }

    default Optional<VaultAccess> getVault(WorldAccess world, BlockPos pos) {
        return Optional.empty();
    }
}
