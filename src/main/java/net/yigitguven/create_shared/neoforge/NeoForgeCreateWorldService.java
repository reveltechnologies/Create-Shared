package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.world.PlayerAccess;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.boiler.BoilerHeater;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.yigitguven.create_shared.api.CreateWorldService;
import net.yigitguven.create_shared.api.fan.AirCurrentInfo;
import net.yigitguven.create_shared.api.kinetic.KineticNetworkInfo;
import net.yigitguven.create_shared.api.processing.HeatLevel;

import java.util.Optional;

public final class NeoForgeCreateWorldService implements CreateWorldService {
    @Override
    public float getKineticSpeed(WorldAccess world, BlockPos pos) {
        return getKineticBE(world, pos).map(KineticBlockEntity::getSpeed).orElse(0.0f);
    }

    @Override
    public float getKineticStressImpact(WorldAccess world, BlockPos pos) {
        return getKineticBE(world, pos).map(KineticBlockEntity::calculateStressApplied).orElse(0.0f);
    }

    @Override
    public float getKineticStressCapacity(WorldAccess world, BlockPos pos) {
        return getKineticBE(world, pos).map(KineticBlockEntity::calculateAddedStressCapacity).orElse(0.0f);
    }

    @Override
    public boolean isOverstressed(WorldAccess world, BlockPos pos) {
        return getKineticBE(world, pos).map(KineticBlockEntity::isOverStressed).orElse(false);
    }

    @Override
    public Optional<KineticNetworkInfo> getNetworkInfo(WorldAccess world, BlockPos pos) {
        return getKineticBE(world, pos).map(be -> {
            var net = be.getOrCreateNetwork();
            return new KineticNetworkInfo(
                    be.network != null ? be.network : 0L,
                    net != null ? net.calculateStress() : 0.0f,
                    net != null ? net.calculateCapacity() : 0.0f,
                    net != null ? net.members.size() : 0,
                    be.isOverStressed()
            );
        });
    }

    @Override
    public HeatLevel getHeatLevel(WorldAccess world, BlockPos pos) {
        if (world instanceof CreateSharedTypeConverters.LevelWorldBridge bridge) {
            Level level = bridge.level();
            var mcPos = CreateSharedTypeConverters.toMcPos(pos);
            float heat = BoilerHeater.findHeat(level, mcPos, level.getBlockState(mcPos));
            if (heat >= 2.0f) return HeatLevel.SEETHING;
            if (heat >= 1.0f) return HeatLevel.KINDLED;
            if (heat >= 0.0f) return HeatLevel.SMOULDERING;
        }
        return HeatLevel.NONE;
    }

    @Override
    public Optional<AirCurrentInfo> getAirCurrentAt(WorldAccess world, BlockPos pos) {
        return Optional.empty();
    }

    @Override
    public boolean isWearingGoggles(PlayerAccess player) {
        if (player instanceof CreateSharedTypeConverters.SimplePlayerAccess spa) {
            Player mcPlayer = spa.player();
            return GogglesItem.isWearingGoggles(mcPlayer);
        }
        return false;
    }

    @Override
    public boolean isHoldingWrench(PlayerAccess player) {
        if (player instanceof CreateSharedTypeConverters.SimplePlayerAccess spa) {
            Player mcPlayer = spa.player();
            return AllItems.WRENCH.isIn(mcPlayer.getMainHandItem()) || AllItems.WRENCH.isIn(mcPlayer.getOffhandItem());
        }
        return false;
    }

    @Override
    public String getCreateVersion() {
        return ModList.get().getModContainerById("create")
                .map(c -> c.getModInfo().getVersion().toString())
                .orElse("unknown");
    }

    private static Optional<KineticBlockEntity> getKineticBE(WorldAccess world, BlockPos pos) {
        if (world instanceof CreateSharedTypeConverters.LevelWorldBridge bridge) {
            var be = bridge.level().getBlockEntity(CreateSharedTypeConverters.toMcPos(pos));
            if (be instanceof KineticBlockEntity kbe) {
                return Optional.of(kbe);
            }
        }
        return Optional.empty();
    }
}
