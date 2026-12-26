package net.yigitguven.create_shared.api.recipe;

/**
 * Supported Create recipe types.
 */
public enum CreateRecipeType {
    CRUSHING("create:crushing"),
    MILLING("create:milling"),
    MIXING("create:mixing"),
    COMPACTING("create:compacting"),
    PRESSING("create:pressing"),
    CUTTING("create:cutting"),
    SPLASHING("create:splashing"),
    HAUNTING("create:haunting"),
    DEPLOYING("create:deploying"),
    SANDPAPER_POLISHING("create:sandpaper_polishing"),
    FILLING("create:filling"),
    EMPTYING("create:emptying"),
    ITEM_APPLICATION("create:item_application"),
    MECHANICAL_CRAFTING("create:mechanical_crafting"),
    SEQUENCED_ASSEMBLY("create:sequenced_assembly");

    private final String createTypeId;

    CreateRecipeType(String createTypeId) {
        this.createTypeId = createTypeId;
    }

    public String createTypeId() {
        return createTypeId;
    }
}
