package net.yigitguven.create_shared.api;

import com.reveltechnologies.revel_lib.api.ResourceId;

/**
 * Well-known {@link ResourceId} constants for Create blocks, items, and tags.
 */
public final class CreateIds {
    public static final String MOD_ID = "create";

    // Kinetic basics
    public static final ResourceId SHAFT = id("shaft");
    public static final ResourceId COGWHEEL = id("cogwheel");
    public static final ResourceId LARGE_COGWHEEL = id("large_cogwheel");
    public static final ResourceId GEARBOX = id("gearbox");
    public static final ResourceId VERTICAL_GEARBOX = id("vertical_gearbox");
    public static final ResourceId CLUTCH = id("clutch");
    public static final ResourceId GEARSHIFT = id("gearshift");
    public static final ResourceId ENCASED_CHAIN_DRIVE = id("encased_chain_drive");

    // Materials & casings
    public static final ResourceId ANDESITE_ALLOY = id("andesite_alloy");
    public static final ResourceId BRASS_INGOT = id("brass_ingot");
    public static final ResourceId ZINC_INGOT = id("zinc_ingot");
    public static final ResourceId ANDESITE_CASING = id("andesite_casing");
    public static final ResourceId BRASS_CASING = id("brass_casing");
    public static final ResourceId COPPER_CASING = id("copper_casing");
    public static final ResourceId RAILWAY_CASING = id("railway_casing");

    // Tools & gear
    public static final ResourceId WRENCH = id("wrench");
    public static final ResourceId GOGGLES = id("goggles");
    public static final ResourceId SUPER_GLUE = id("super_glue");

    // Power sources
    public static final ResourceId HAND_CRANK = id("hand_crank");
    public static final ResourceId WATER_WHEEL = id("water_wheel");
    public static final ResourceId LARGE_WATER_WHEEL = id("large_water_wheel");
    public static final ResourceId WINDMILL_BEARING = id("windmill_bearing");
    public static final ResourceId STEAM_ENGINE = id("steam_engine");
    public static final ResourceId CREATIVE_MOTOR = id("creative_motor");

    // Processing & heat
    public static final ResourceId BLAZE_BURNER = id("blaze_burner");
    public static final ResourceId BASIN = id("basin");
    public static final ResourceId DEPOT = id("depot");
    public static final ResourceId BELT = id("belt");
    public static final ResourceId ENCASED_FAN = id("encased_fan");
    public static final ResourceId MECHANICAL_PRESS = id("mechanical_press");
    public static final ResourceId MECHANICAL_MIXER = id("mechanical_mixer");
    public static final ResourceId MECHANICAL_SAW = id("mechanical_saw");
    public static final ResourceId MECHANICAL_DRILL = id("mechanical_drill");
    public static final ResourceId DEPLOYER = id("deployer");
    public static final ResourceId MILLSTONE = id("millstone");
    public static final ResourceId CRUSHING_WHEEL = id("crushing_wheel");
    public static final ResourceId MECHANICAL_CRAFTER = id("mechanical_crafter");

    // Fluids
    public static final ResourceId FLUID_TANK = id("fluid_tank");
    public static final ResourceId FLUID_PIPE = id("fluid_pipe");
    public static final ResourceId MECHANICAL_PUMP = id("mechanical_pump");
    public static final ResourceId SPOUT = id("spout");
    public static final ResourceId ITEM_DRAIN = id("item_drain");
    public static final ResourceId ITEM_VAULT = id("item_vault");

    // Logistics & display
    public static final ResourceId DISPLAY_LINK = id("display_link");
    public static final ResourceId DISPLAY_BOARD = id("display_board");
    public static final ResourceId MECHANICAL_ARM = id("mechanical_arm");
    public static final ResourceId CHUTE = id("chute");
    public static final ResourceId SMART_CHUTE = id("smart_chute");
    public static final ResourceId ANDESITE_FUNNEL = id("andesite_funnel");
    public static final ResourceId BRASS_FUNNEL = id("brass_funnel");
    public static final ResourceId ANDESITE_TUNNEL = id("andesite_tunnel");
    public static final ResourceId BRASS_TUNNEL = id("brass_tunnel");

    // Common tags
    public static final ResourceId TAG_CASING = id("casing");
    public static final ResourceId TAG_UPRIGHT_ON_BELT = id("upright_on_belt");
    public static final ResourceId TAG_WRENCH_PICKUP = id("wrench_pickup");
    public static final ResourceId TAG_FAN_TRANSPARENT = id("fan_transparent");
    public static final ResourceId TAG_FAN_PROCESSING_CATALYSTS_SPLASHING = id("fan_processing_catalysts/splashing");
    public static final ResourceId TAG_FAN_PROCESSING_CATALYSTS_HAUNTING = id("fan_processing_catalysts/haunting");
    public static final ResourceId TAG_FAN_PROCESSING_CATALYSTS_SMOKING = id("fan_processing_catalysts/smoking");
    public static final ResourceId TAG_FAN_PROCESSING_CATALYSTS_BLASTING = id("fan_processing_catalysts/blasting");

    private CreateIds() {
    }

    public static ResourceId id(String path) {
        return ResourceId.of(MOD_ID, path);
    }
}
