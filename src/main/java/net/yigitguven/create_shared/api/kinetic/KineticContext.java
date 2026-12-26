package net.yigitguven.create_shared.api.kinetic;

/**
 * Runtime kinetic context passed to {@link KineticBlockEntityInstance} callbacks.
 */
public interface KineticContext {
    float speed();

    default float absSpeed() {
        return Math.abs(speed());
    }

    boolean isOverstressed();

    float networkStress();

    float networkCapacity();

    Axis axis();

    void updateGeneratedRotation();

    void detachKinetics();

    void attachKinetics();
}
