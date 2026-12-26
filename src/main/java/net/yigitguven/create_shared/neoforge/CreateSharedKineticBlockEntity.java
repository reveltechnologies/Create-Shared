package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.yigitguven.create_shared.api.interaction.GoggleTooltipBuilder;
import net.yigitguven.create_shared.api.interaction.GoggleTooltipProvider;
import net.yigitguven.create_shared.api.interaction.TooltipLine;
import net.yigitguven.create_shared.api.kinetic.Axis;
import net.yigitguven.create_shared.api.kinetic.KineticBlockEntityInstance;
import net.yigitguven.create_shared.api.kinetic.KineticContext;

import java.util.List;
import java.util.function.Supplier;

public class CreateSharedKineticBlockEntity extends KineticBlockEntity implements IHaveGoggleInformation {
    private final KineticBlockEntityInstance instance;

    public CreateSharedKineticBlockEntity(
            BlockEntityType<?> type,
            BlockPos pos,
            BlockState state,
            Supplier<KineticBlockEntityInstance> factory
    ) {
        super(type, pos, state);
        this.instance = factory.get();
    }

    public KineticBlockEntityInstance getInstance() {
        return instance;
    }

    @Override
    public void tick() {
        super.tick();
        if (level == null || instance == null) {
            return;
        }
        var world = CreateSharedTypeConverters.wrapLevel(level);
        var pos = CreateSharedTypeConverters.fromMcPos(worldPosition);
        if (level.isClientSide) {
            instance.tickClient(world, pos);
        } else {
            instance.tickServer(world, pos);
        }
        instance.tickKinetic(world, pos, createContext());
    }

    private KineticContext createContext() {
        return new KineticContext() {
            @Override public float speed() { return getSpeed(); }
            @Override public boolean isOverstressed() { return isOverStressed(); }
            @Override public float networkStress() { return stress; }
            @Override public float networkCapacity() { return capacity; }
            @Override public Axis axis() {
                return getBlockState().hasProperty(CreateSharedKineticBlock.AXIS)
                        ? CreateSharedTypeConverters.fromMcAxis(getBlockState().getValue(CreateSharedKineticBlock.AXIS))
                        : Axis.Y;
            }
            @Override public void updateGeneratedRotation() {
                if (level != null && !level.isClientSide) {
                    CreateSharedKineticBlockEntity.this.sendData();
                }
            }
            @Override public void detachKinetics() { CreateSharedKineticBlockEntity.this.detachKinetics(); }
            @Override public void attachKinetics() { CreateSharedKineticBlockEntity.this.attachKinetics(); }
        };
    }

    @Override
    public void onSpeedChanged(float previousSpeed) {
        super.onSpeedChanged(previousSpeed);
        if (level != null && instance != null) {
            instance.onSpeedChanged(
                    CreateSharedTypeConverters.wrapLevel(level),
                    CreateSharedTypeConverters.fromMcPos(worldPosition),
                    previousSpeed,
                    getSpeed()
            );
        }
    }

    @Override
    public float calculateStressApplied() {
        if (instance != null) {
            double custom = instance.calculateStressApplied();
            if (!Double.isNaN(custom)) {
                return (float) custom;
            }
        }
        return super.calculateStressApplied();
    }

    @Override
    public float calculateAddedStressCapacity() {
        if (instance != null) {
            double custom = instance.calculateAddedStressCapacity();
            if (!Double.isNaN(custom)) {
                return (float) custom;
            }
        }
        return super.calculateAddedStressCapacity();
    }

    @Override
    protected void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(compound, registries, clientPacket);
        if (instance != null) {
            DataTag data = new DataTag();
            if (clientPacket) {
                instance.writeSyncData(data);
            } else {
                instance.save(data);
            }
            compound.put("CreateSharedData", CreateSharedTypeConverters.toCompoundTag(data));
        }
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(compound, registries, clientPacket);
        if (instance != null && compound.contains("CreateSharedData")) {
            DataTag data = CreateSharedTypeConverters.fromCompoundTag(compound.getCompound("CreateSharedData"));
            if (clientPacket) {
                instance.readSyncData(data);
            } else {
                instance.load(data);
            }
        }
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        boolean handled = super.addToGoggleTooltip(tooltip, isPlayerSneaking);
        if (level == null) {
            return handled;
        }
        if (getBlockState().getBlock() instanceof CreateSharedKineticBlock block) {
            GoggleTooltipProvider provider = block.getKineticSettings().goggleTooltipProvider();
            if (provider != null) {
                GoggleTooltipBuilder builder = new GoggleTooltipBuilder();
                if (provider.addToGoggleTooltip(
                        CreateSharedTypeConverters.wrapLevel(level),
                        CreateSharedTypeConverters.fromMcPos(worldPosition),
                        CreateSharedTypeConverters.toSnapshot(getBlockState()),
                        isPlayerSneaking,
                        builder
                )) {
                    for (TooltipLine line : builder.lines()) {
                        tooltip.add(CreateSharedTypeConverters.toTooltipComponent(line));
                    }
                    handled = true;
                }
            }
        }
        return handled;
    }
}
