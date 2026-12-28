package net.yigitguven.create_shared.api.ui;

import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.reveltechnologies.revel_lib.api.ui.ButtonWidget;
import com.reveltechnologies.revel_lib.api.ui.ScreenSettings;
import com.reveltechnologies.revel_lib.api.ui.TextureWidget;

/**
 * Reusable Create GUI texture constants, Stock Keeper bitmap count-font settings,
 * button presets, and localized tooltip helpers built on top of Revel Lib's generic UI API.
 */
public final class CreateGui {
    public static final ResourceId STOCK_KEEPER_TEXTURE =
            ResourceId.of("create", "textures/gui/stock_keeper.png");
    public static final ResourceId PLAYER_INVENTORY_TEXTURE =
            ResourceId.of("create", "textures/gui/player_inventory.png");
    public static final String LOCKED_ACTION_BAR =
            "red:key:create.gui.stock_keeper.network_locked";

    private CreateGui() {
    }

    /**
     * Configures Revel Lib's generic bitmap count font renderer to use Create's
     * Stock Keeper pixel digits ({@code 0123456789.KMB}).
     */
    public static void applyStockKeeperCountFont(DataTag out) {
        out.putString("revel_count_font_texture", STOCK_KEEPER_TEXTURE.toString());
        out.putInt("revel_count_font_u", 48);
        out.putInt("revel_count_font_v", 177);
        out.putInt("revel_count_font_step", 6);
        out.putInt("revel_count_font_h", 7);
        out.putInt("revel_count_font_tex_w", 256);
        out.putInt("revel_count_font_tex_h", 256);
        out.putInt("revel_count_font_dot_u", 108);
        out.putInt("revel_count_font_k_u", 112);
        out.putInt("revel_count_font_m_u", 118);
        out.putInt("revel_count_font_b_u", 126);
    }

    /**
     * Enables Create Stock Keeper-style container behavior via Revel Lib's generic opt-in
     * {@link DataTag} keys (recipe viewer sync, single-item left-click take, click bounce animation,
     * scrollbar bounds, and Create's compact bitmap count font).
     */
    public static void applyStockKeeperBehavior(
            DataTag out,
            int recipeViewerSyncMode,
            int scrollbarX,
            int scrollbarY,
            int scrollbarW,
            int scrollbarH
    ) {
        out.putInt("revel_recipe_viewer_sync", recipeViewerSyncMode);
        out.putBoolean("revel_single_item_take", true);
        out.putBoolean("revel_slot_bounce", true);
        out.putInt("revel_scrollbar_x", scrollbarX);
        out.putInt("revel_scrollbar_y", scrollbarY);
        out.putInt("revel_scrollbar_w", scrollbarW);
        out.putInt("revel_scrollbar_h", scrollbarH);
        out.putString("revel_scrollbar_action", "scrollbar");
        applyStockKeeperCountFont(out);
    }

    /**
     * Returns Create's localized 3-line tooltip for the Stock Keeper recipe viewer sync button.
     */
    public static String jeiSyncTooltip(int mode) {
        return switch (Math.floorMod(mode, 4)) {
            case 0 -> "key:create.gui.stock_keeper.jei_sync.sync_both\n"
                    + "key:create.gui.stock_keeper.jei_sync.sync_both.description\n"
                    + "dark_gray:key:create.gui.stock_keeper.click_to_cycle";
            case 1 -> "key:create.gui.stock_keeper.jei_sync.sync_from_jei\n"
                    + "key:create.gui.stock_keeper.jei_sync.sync_from_jei.description\n"
                    + "dark_gray:key:create.gui.stock_keeper.click_to_cycle";
            case 2 -> "key:create.gui.stock_keeper.jei_sync.sync_from_stock_keeper\n"
                    + "key:create.gui.stock_keeper.jei_sync.sync_from_stock_keeper.description\n"
                    + "dark_gray:key:create.gui.stock_keeper.click_to_cycle";
            default -> "key:create.gui.stock_keeper.jei_sync.none\n"
                    + "key:create.gui.stock_keeper.jei_sync.none.description\n"
                    + "dark_gray:key:create.gui.stock_keeper.click_to_cycle";
        };
    }

    /**
     * Returns Create's localized 3-line tooltip for the Stock Keeper lock/unlock padlock button.
     */
    public static String lockButtonTooltip(boolean locked) {
        return locked
                ? "key:create.gui.stock_keeper.network_locked\n"
                        + "key:create.gui.stock_keeper.network_lock_tip\n"
                        + "key:create.gui.stock_keeper.network_lock_tip_2"
                : "key:create.gui.stock_keeper.network_open\n"
                        + "key:create.gui.stock_keeper.network_lock_tip\n"
                        + "key:create.gui.stock_keeper.network_lock_tip_2";
    }

    /**
     * Adds Create's arrow-free Player Inventory panel slices ({@code 176×100}) at {@code (x, y)}.
     */
    public static void addArrowFreePlayerInventory(ScreenSettings.Builder builder, int x, int y) {
        builder.addWidget(TextureWidget.of("bg_player_inv_top", x, y, 176, 97, PLAYER_INVENTORY_TEXTURE, 0, 0));
        builder.addWidget(TextureWidget.of("bg_player_inv_bl", x, y + 97, 4, 3, PLAYER_INVENTORY_TEXTURE, 0, 97));
        builder.addWidget(TextureWidget.of("bg_player_inv_bm1", x + 4, y + 97, 84, 3, PLAYER_INVENTORY_TEXTURE, 80, 97));
        builder.addWidget(TextureWidget.of("bg_player_inv_bm2", x + 88, y + 97, 84, 3, PLAYER_INVENTORY_TEXTURE, 80, 97));
        builder.addWidget(TextureWidget.of("bg_player_inv_br", x + 172, y + 97, 4, 3, PLAYER_INVENTORY_TEXTURE, 172, 97));
    }

    /**
     * Adds Create's Stock Keeper recipe viewer sync icon and transparent hit-target button ({@code 15×15}).
     */
    public static void addJeiSyncButton(ScreenSettings.Builder builder, int x, int y, int mode, String actionId) {
        int syncU = 160 + Math.floorMod(mode, 4) * 16;
        builder.addWidget(TextureWidget.of("jei_sync_tex", x, y, 15, 15, STOCK_KEEPER_TEXTURE, syncU, 176));
        builder.addWidget(new ButtonWidget("jei_sync_btn", x, y, 15, 15, "", actionId, true)
                .withTooltip(jeiSyncTooltip(mode)));
    }

    /**
     * Adds Create's Stock Keeper padlock icon and transparent hit-target button ({@code 15×16}).
     */
    public static void addLockButton(ScreenSettings.Builder builder, int x, int y, boolean locked, String actionId) {
        int lockU = locked ? 16 : 32;
        builder.addWidget(TextureWidget.of("lock_tex", x, y, 15, 16, STOCK_KEEPER_TEXTURE, lockU, 176));
        builder.addWidget(new ButtonWidget("lock_btn", x, y, 15, 16, "", actionId, true)
                .withTooltip(lockButtonTooltip(locked)));
    }

    /**
     * Adds a single Create Stock Keeper slot background ({@code 18×18}).
     */
    public static void addStockKeeperSlotBg(ScreenSettings.Builder builder, String id, int x, int y) {
        builder.addWidget(TextureWidget.of(id, x, y, 18, 18, STOCK_KEEPER_TEXTURE, 32, 200));
    }

    /**
     * Adds a Create Stock Keeper scrollbar thumb ({@code 5×20}) tinted with {@code tintRgb}.
     */
    public static void addScrollbarThumb(ScreenSettings.Builder builder, int x, int y, int tintRgb) {
        builder.addWidget(TextureWidget.of("scrollbar_thumb", x, y, 5, 20, STOCK_KEEPER_TEXTURE, 219, 192)
                .withTint(tintRgb));
    }
}
