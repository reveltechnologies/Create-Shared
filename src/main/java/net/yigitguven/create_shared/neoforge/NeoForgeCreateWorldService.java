package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.item.ItemStackData;
import com.reveltechnologies.revel_lib.api.world.PlayerAccess;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.boiler.BoilerHeater;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.yigitguven.create_shared.api.CreateWorldService;
import net.yigitguven.create_shared.api.fan.AirCurrentInfo;
import net.yigitguven.create_shared.api.kinetic.KineticNetworkInfo;
import net.yigitguven.create_shared.api.processing.HeatLevel;
import net.yigitguven.create_shared.api.storage.VaultAccess;

import java.util.List;
import java.util.Locale;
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
        Level level = CreateSharedTypeConverters.unwrapLevel(world);
        if (level != null) {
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
        Player mcPlayer = CreateSharedTypeConverters.unwrapPlayer(player);
        return mcPlayer != null && GogglesItem.isWearingGoggles(mcPlayer);
    }

    @Override
    public boolean isHoldingWrench(PlayerAccess player) {
        Player mcPlayer = CreateSharedTypeConverters.unwrapPlayer(player);
        return mcPlayer != null && (AllItems.WRENCH.isIn(mcPlayer.getMainHandItem()) || AllItems.WRENCH.isIn(mcPlayer.getOffhandItem()));
    }

    @Override
    public String getCreateVersion() {
        return ModList.get().getModContainerById("create")
                .map(c -> c.getModInfo().getVersion().toString())
                .orElse("unknown");
    }

    private static final List<String> VAULT_COLORS = List.of(
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
    );

    @Override
    public Optional<VaultAccess> getVault(WorldAccess world, BlockPos pos) {
        Level level = CreateSharedTypeConverters.unwrapLevel(world);
        if (level == null) {
            return Optional.empty();
        }
        var mcPos = CreateSharedTypeConverters.toMcPos(pos);
        ResourceId blockId = CreateSharedTypeConverters.fromMcId(
                BuiltInRegistries.BLOCK.getKey(level.getBlockState(mcPos).getBlock())
        );
        if (!isItemVault(blockId)) {
            return Optional.empty();
        }
        IItemHandler handler = level.getCapability(Capabilities.ItemHandler.BLOCK, mcPos, null);
        if (handler == null) {
            return Optional.empty();
        }
        String color = extractVaultColor(blockId);
        return Optional.of(new VaultAccess() {
            @Override
            public int getSlotCount() {
                return handler.getSlots();
            }

            @Override
            public ItemStackData getStack(int slot) {
                return CreateSharedTypeConverters.fromMcItemStack(handler.getStackInSlot(slot), level.registryAccess());
            }

            @Override
            public ItemStackData extractItem(int slot, int maxAmount, boolean simulate) {
                return CreateSharedTypeConverters.fromMcItemStack(handler.extractItem(slot, maxAmount, simulate), level.registryAccess());
            }

            @Override
            public ItemStackData insertItem(ItemStackData stack, boolean simulate) {
                ItemStack remainder = ItemHandlerHelper.insertItemStacked(
                        handler,
                        CreateSharedTypeConverters.toMcItemStack(stack, level.registryAccess()),
                        simulate
                );
                return CreateSharedTypeConverters.fromMcItemStack(remainder, level.registryAccess());
            }

            @Override
            public Optional<String> getVaultColor() {
                return Optional.ofNullable(color);
            }

            @Override
            public Object getNativeHandler() {
                return handler;
            }
        });
    }

    private static String extractVaultColor(ResourceId blockId) {
        String ns = blockId.namespace();
        if (!ns.contains("vibrant_vaults") && !ns.contains("vibrantvaults")) {
            return null;
        }
        String[] parts = blockId.path().split("_");
        if (parts.length == 0) {
            return null;
        }
        String candidate = parts[0].toLowerCase(Locale.ROOT);
        if (candidate.equals("light") && parts.length > 1) {
            String second = parts[1].toLowerCase(Locale.ROOT);
            if (second.equals("blue") || second.equals("gray")) {
                candidate = "light_" + second;
            }
        }
        return VAULT_COLORS.contains(candidate) ? candidate : null;
    }

    private static Optional<KineticBlockEntity> getKineticBE(WorldAccess world, BlockPos pos) {
        Level level = CreateSharedTypeConverters.unwrapLevel(world);
        if (level != null) {
            var be = level.getBlockEntity(CreateSharedTypeConverters.toMcPos(pos));
            if (be instanceof KineticBlockEntity kbe) {
                return Optional.of(kbe);
            }
        }
        return Optional.empty();
    }
}
