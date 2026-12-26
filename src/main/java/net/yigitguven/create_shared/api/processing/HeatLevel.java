package net.yigitguven.create_shared.api.processing;

/**
 * Cross-version representation of Create's Blaze Burner / boiler heat levels.
 */
public enum HeatLevel {
    NONE(0),
    SMOULDERING(1),
    FADING(2),
    KINDLED(3),
    SEETHING(4);

    private final int level;

    HeatLevel(int level) {
        this.level = level;
    }

    public int level() {
        return level;
    }

    public boolean isAtLeast(HeatLevel other) {
        return this.level >= other.level;
    }
}
