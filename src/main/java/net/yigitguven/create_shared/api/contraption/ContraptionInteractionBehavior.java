package net.yigitguven.create_shared.api.contraption;

import com.reveltechnologies.revel_lib.api.world.PlayerAccess;

/**
 * Cross-version replacement for Create's {@code MovingInteractionBehaviour}.
 */
@FunctionalInterface
public interface ContraptionInteractionBehavior {
    boolean handlePlayerInteraction(ContraptionContext context, PlayerAccess player, boolean mainHand);
}
