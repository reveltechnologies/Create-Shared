package net.yigitguven.create_shared.api.contraption;

/**
 * Cross-version replacement for Create's {@code MovementBehaviour}.
 */
public interface ContraptionMovementBehavior {
    default void startMoving(ContraptionContext context) {
    }

    default void tick(ContraptionContext context) {
    }

    default void visitNewPosition(ContraptionContext context) {
    }

    default void stopMoving(ContraptionContext context) {
    }
}
