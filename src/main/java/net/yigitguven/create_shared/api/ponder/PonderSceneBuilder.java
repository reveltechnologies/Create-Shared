package net.yigitguven.create_shared.api.ponder;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.Vec3;

/**
 * Pure-Java declarative storyboard builder bridged to Create's Ponder {@code SceneBuilder}
 * by each platform implementation branch.
 */
public interface PonderSceneBuilder {
    void title(String sceneId, String title);

    void configureBasePlate(int basePlateX, int basePlateZ, int basePlateSize);

    void showBasePlate();

    void idle(int ticks);

    void idleSeconds(int seconds);

    void addKeyframe();

    void addLazyKeyframe();

    void markAsFinished();

    void rotateCameraY(float degrees);

    void scaleSceneView(float scale);

    void showSection(BlockPos from, BlockPos to, Direction revealDirection);

    void hideSection(BlockPos from, BlockPos to, Direction hideDirection);

    void setBlock(BlockPos pos, ResourceId blockId, boolean spawnParticles);

    void destroyBlock(BlockPos pos);

    void setKineticSpeed(BlockPos from, BlockPos to, float rpm);

    void multiplyKineticSpeed(BlockPos from, BlockPos to, float multiplier);

    void showText(int durationTicks, String text, Vec3 point, boolean placeNearTarget, boolean attachKeyFrame);

    void showControls(int durationTicks, Vec3 point, Direction direction, boolean rightClick, boolean whileSneaking, ResourceId itemId);

    void highlightSelection(int durationTicks, BlockPos from, BlockPos to, int colorRgb);
}
