package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.Vec3;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.PonderPalette;
import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.yigitguven.create_shared.api.ponder.PonderSceneBuilder;
import net.yigitguven.create_shared.api.ponder.PonderSceneSpec;
import net.yigitguven.create_shared.api.ponder.PonderTagSpec;

public class CreateSharedPonderPlugin implements PonderPlugin {
    @Override
    public String getModId() {
        return CreateSharedNeoForge.MOD_ID;
    }

    @Override
    public void registerTags(PonderTagRegistrationHelper<ResourceLocation> helper) {
        for (PonderTagSpec spec : NeoForgeCreateRegistryService.PONDER_TAGS) {
            ResourceLocation tagId = CreateSharedTypeConverters.toMcId(spec.id());
            var builder = helper.registerTag(tagId)
                    .item(BuiltInRegistries.ITEM.get(CreateSharedTypeConverters.toMcId(spec.iconItem())))
                    .title(spec.title())
                    .description(spec.description());
            builder.register();
            for (ResourceId comp : spec.components()) {
                helper.addToTag(tagId).add(CreateSharedTypeConverters.toMcId(comp));
            }
        }
    }

    @Override
    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        for (PonderSceneSpec spec : NeoForgeCreateRegistryService.PONDER_SCENES) {
            ResourceLocation[] components = spec.components().stream()
                    .map(CreateSharedTypeConverters::toMcId)
                    .toArray(ResourceLocation[]::new);
            ResourceLocation schematic = CreateSharedTypeConverters.toMcId(spec.schematicId());
            ResourceLocation[] tags = spec.tags().stream()
                    .map(CreateSharedTypeConverters::toMcId)
                    .toArray(ResourceLocation[]::new);

            helper.forComponents(components)
                    .addStoryBoard(schematic, (scene, util) ->
                            spec.storyboard().build(wrapScene(scene, util)), tags);
        }
    }

    private static PonderSceneBuilder wrapScene(SceneBuilder raw, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(raw);
        return new PonderSceneBuilder() {
            @Override
            public void title(String sceneId, String title) {
                scene.title(sceneId, title);
            }

            @Override
            public void configureBasePlate(int x, int z, int size) {
                scene.configureBasePlate(x, z, size);
            }

            @Override
            public void showBasePlate() {
                scene.showBasePlate();
            }

            @Override
            public void idle(int ticks) {
                scene.idle(ticks);
            }

            @Override
            public void idleSeconds(int seconds) {
                scene.idleSeconds(seconds);
            }

            @Override
            public void addKeyframe() {
                scene.addKeyframe();
            }

            @Override
            public void addLazyKeyframe() {
                scene.addLazyKeyframe();
            }

            @Override
            public void markAsFinished() {
                scene.markAsFinished();
            }

            @Override
            public void rotateCameraY(float degrees) {
                scene.rotateCameraY(degrees);
            }

            @Override
            public void scaleSceneView(float scale) {
                scene.scaleSceneView(scale);
            }

            @Override
            public void showSection(BlockPos from, BlockPos to, Direction revealDirection) {
                var sel = util.select().fromTo(CreateSharedTypeConverters.toMcPos(from), CreateSharedTypeConverters.toMcPos(to));
                scene.world().showSection(sel, CreateSharedTypeConverters.toMcDirection(revealDirection));
            }

            @Override
            public void hideSection(BlockPos from, BlockPos to, Direction hideDirection) {
                var sel = util.select().fromTo(CreateSharedTypeConverters.toMcPos(from), CreateSharedTypeConverters.toMcPos(to));
                scene.world().hideSection(sel, CreateSharedTypeConverters.toMcDirection(hideDirection));
            }

            @Override
            public void setBlock(BlockPos pos, ResourceId blockId, boolean spawnParticles) {
                Block block = BuiltInRegistries.BLOCK.get(CreateSharedTypeConverters.toMcId(blockId));
                scene.world().setBlock(CreateSharedTypeConverters.toMcPos(pos), block.defaultBlockState(), spawnParticles);
            }

            @Override
            public void destroyBlock(BlockPos pos) {
                scene.world().destroyBlock(CreateSharedTypeConverters.toMcPos(pos));
            }

            @Override
            public void setKineticSpeed(BlockPos from, BlockPos to, float rpm) {
                var sel = util.select().fromTo(CreateSharedTypeConverters.toMcPos(from), CreateSharedTypeConverters.toMcPos(to));
                scene.world().setKineticSpeed(sel, rpm);
            }

            @Override
            public void multiplyKineticSpeed(BlockPos from, BlockPos to, float multiplier) {
                var sel = util.select().fromTo(CreateSharedTypeConverters.toMcPos(from), CreateSharedTypeConverters.toMcPos(to));
                scene.world().multiplyKineticSpeed(sel, multiplier);
            }

            @Override
            public void showText(int durationTicks, String text, Vec3 point, boolean placeNearTarget, boolean attachKeyFrame) {
                var elem = scene.overlay().showText(durationTicks)
                        .text(text)
                        .pointAt(CreateSharedTypeConverters.toMcVec3(point));
                if (placeNearTarget) elem.placeNearTarget();
                if (attachKeyFrame) elem.attachKeyFrame();
            }

            @Override
            public void showControls(int durationTicks, Vec3 point, Direction direction, boolean rightClick, boolean whileSneaking, ResourceId itemId) {
                Pointing pointing = switch (direction) {
                    case DOWN -> Pointing.DOWN;
                    case UP -> Pointing.UP;
                    case WEST -> Pointing.LEFT;
                    case EAST -> Pointing.RIGHT;
                    default -> Pointing.UP;
                };
                var elem = scene.overlay().showControls(
                        CreateSharedTypeConverters.toMcVec3(point), pointing, durationTicks);
                if (rightClick) elem.rightClick();
                if (whileSneaking) elem.whileSneaking();
                if (itemId != null) {
                    elem.withItem(new ItemStack(BuiltInRegistries.ITEM.get(CreateSharedTypeConverters.toMcId(itemId))));
                }
            }

            @Override
            public void highlightSelection(int durationTicks, BlockPos from, BlockPos to, int colorRgb) {
                var sel = util.select().fromTo(CreateSharedTypeConverters.toMcPos(from), CreateSharedTypeConverters.toMcPos(to));
                scene.overlay().showOutline(PonderPalette.BLUE, new Object(), sel, durationTicks);
            }
        };
    }
}
