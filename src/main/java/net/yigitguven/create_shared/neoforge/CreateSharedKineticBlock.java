package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.InteractionResult;
import com.reveltechnologies.revel_lib.api.block.BlockSettings;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.Block;
import net.yigitguven.create_shared.api.interaction.WrenchBehavior;
import net.yigitguven.create_shared.api.interaction.WrenchContext;
import net.yigitguven.create_shared.api.kinetic.KineticBlockSettings;

import java.util.function.Supplier;

public class CreateSharedKineticBlock extends KineticBlock implements IBE<CreateSharedKineticBlockEntity>, IWrenchable {
    public static final EnumProperty<net.minecraft.core.Direction.Axis> AXIS = BlockStateProperties.AXIS;

    private final KineticBlockSettings settings;
    private final Supplier<BlockEntityType<? extends CreateSharedKineticBlockEntity>> blockEntityType;

    public CreateSharedKineticBlock(
            Properties properties,
            KineticBlockSettings settings,
            Supplier<BlockEntityType<? extends CreateSharedKineticBlockEntity>> blockEntityType
    ) {
        super(properties);
        this.settings = settings;
        this.blockEntityType = blockEntityType;
        registerDefaultState(defaultBlockState().setValue(AXIS, CreateSharedTypeConverters.toMcAxis(settings.defaultAxis())));
    }

    public static Properties toMcProperties(BlockSettings bs) {
        Properties props = Properties.of().strength(bs.destroyTime(), bs.explosionResistance());
        if (bs.requiresCorrectToolForDrops()) {
            props = props.requiresCorrectToolForDrops();
        }
        if (bs.noOcclusion()) {
            props = props.noOcclusion();
        }
        return props;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(AXIS);
    }

    public KineticBlockSettings getKineticSettings() {
        return settings;
    }

    @Override
    public net.minecraft.core.Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(AXIS);
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, net.minecraft.core.Direction face) {
        Direction d = CreateSharedTypeConverters.fromMcDirection(face);
        return settings.shaftFaces().contains(d) || face.getAxis() == state.getValue(AXIS);
    }

    @Override
    public net.minecraft.world.InteractionResult onWrenched(BlockState state, UseOnContext context) {
        WrenchBehavior behavior = settings.wrenchBehavior();
        if (behavior != null) {
            Player player = context.getPlayer();
            WrenchContext wc = new WrenchContext(
                    CreateSharedTypeConverters.wrapLevel(context.getLevel()),
                    CreateSharedTypeConverters.fromMcPos(context.getClickedPos()),
                    CreateSharedTypeConverters.fromMcDirection(context.getClickedFace()),
                    player != null ? CreateSharedTypeConverters.wrapPlayer(player) : null,
                    false,
                    CreateSharedTypeConverters.toSnapshot(state)
            );
            InteractionResult res = behavior.onWrenched(wc);
            if (res != InteractionResult.PASS) {
                return CreateSharedTypeConverters.toMcInteractionResult(res);
            }
        }
        return super.onWrenched(state, context);
    }

    @Override
    public net.minecraft.world.InteractionResult onSneakWrenched(BlockState state, UseOnContext context) {
        WrenchBehavior behavior = settings.wrenchBehavior();
        if (behavior != null) {
            Player player = context.getPlayer();
            WrenchContext wc = new WrenchContext(
                    CreateSharedTypeConverters.wrapLevel(context.getLevel()),
                    CreateSharedTypeConverters.fromMcPos(context.getClickedPos()),
                    CreateSharedTypeConverters.fromMcDirection(context.getClickedFace()),
                    player != null ? CreateSharedTypeConverters.wrapPlayer(player) : null,
                    true,
                    CreateSharedTypeConverters.toSnapshot(state)
            );
            InteractionResult res = behavior.onSneakWrenched(wc);
            if (res != InteractionResult.PASS) {
                return CreateSharedTypeConverters.toMcInteractionResult(res);
            }
        }
        return super.onSneakWrenched(state, context);
    }

    @Override
    public Class<CreateSharedKineticBlockEntity> getBlockEntityClass() {
        return CreateSharedKineticBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends CreateSharedKineticBlockEntity> getBlockEntityType() {
        return blockEntityType.get();
    }
}
