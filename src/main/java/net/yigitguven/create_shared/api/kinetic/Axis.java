package net.yigitguven.create_shared.api.kinetic;

import com.reveltechnologies.revel_lib.api.Direction;

/**
 * Rotational axis representation independent of Minecraft's {@code Direction.Axis}.
 */
public enum Axis {
    X(Direction.EAST, Direction.WEST),
    Y(Direction.UP, Direction.DOWN),
    Z(Direction.SOUTH, Direction.NORTH);

    private final Direction positive;
    private final Direction negative;

    Axis(Direction positive, Direction negative) {
        this.positive = positive;
        this.negative = negative;
    }

    public Direction positive() {
        return positive;
    }

    public Direction negative() {
        return negative;
    }

    public static Axis fromDirection(Direction direction) {
        return switch (direction) {
            case EAST, WEST -> X;
            case UP, DOWN -> Y;
            case NORTH, SOUTH -> Z;
        };
    }
}
