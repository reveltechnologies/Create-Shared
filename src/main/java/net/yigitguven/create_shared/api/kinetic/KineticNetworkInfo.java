package net.yigitguven.create_shared.api.kinetic;

/**
 * Snapshot of a Create kinetic network at a given position.
 */
public record KineticNetworkInfo(
        long networkId,
        float stress,
        float capacity,
        int nodeCount,
        boolean overstressed
) {
}
