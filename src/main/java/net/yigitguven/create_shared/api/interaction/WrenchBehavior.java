package net.yigitguven.create_shared.api.interaction;

import com.reveltechnologies.revel_lib.api.InteractionResult;

/**
 * Cross-version replacement for Create's {@code IWrenchable}.
 */
public interface WrenchBehavior {
    default InteractionResult onWrenched(WrenchContext context) {
        return InteractionResult.PASS;
    }

    default InteractionResult onSneakWrenched(WrenchContext context) {
        return InteractionResult.PASS;
    }
}
