package net.yigitguven.create_shared.api.recipe;

/**
 * Blaze Burner heat requirement for Create basin recipes.
 */
public enum HeatCondition {
    NONE("none"),
    HEATED("heated"),
    SUPERHEATED("superheated");

    private final String id;

    HeatCondition(String id) {
        this.id = id;
    }

    public String serializedName() {
        return id;
    }
}
