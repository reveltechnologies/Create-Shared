package net.yigitguven.create_shared.api.kinetic;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.blockentity.BlockEntityInstance;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

/**
 * Cross-version base interface for Create kinetic block entities.
 */
public interface KineticBlockEntityInstance extends BlockEntityInstance {
    /**
     * Called each tick on the kinetic block entity with its active Create kinetic context.
     */
    default void tickKinetic(WorldAccess world, BlockPos pos, KineticContext kinetic) {
    }

    /**
     * Called when the rotational speed changes.
     */
    default void onSpeedChanged(WorldAccess world, BlockPos pos, float previousSpeed, float newSpeed) {
    }

    /**
     * Called when the kinetic network enters or exits an overstressed state.
     */
    default void onOverstressedChanged(WorldAccess world, BlockPos pos, boolean overstressed) {
    }

    /**
     * Return a non-zero RPM value if this block entity acts as a rotational power generator.
     */
    default float getGeneratedSpeed(WorldAccess world, BlockPos pos) {
        return 0.0f;
    }

    /**
     * Stress units consumed per RPM. Return {@code Double.NaN} to use the registered block default.
     */
    default double calculateStressApplied() {
        return Double.NaN;
    }

    /**
     * Stress units generated per RPM. Return {@code Double.NaN} to use the registered block default.
     */
    default double calculateAddedStressCapacity() {
        return Double.NaN;
    }
}
