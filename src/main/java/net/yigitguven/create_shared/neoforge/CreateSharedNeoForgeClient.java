package net.yigitguven.create_shared.neoforge;

import net.createmod.ponder.foundation.PonderIndex;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

public final class CreateSharedNeoForgeClient {
    private CreateSharedNeoForgeClient() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(CreateSharedNeoForgeClient::onClientSetup);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            if (!NeoForgeCreateRegistryService.PONDER_TAGS.isEmpty()
                    || !NeoForgeCreateRegistryService.PONDER_SCENES.isEmpty()) {
                PonderIndex.addPlugin(new CreateSharedPonderPlugin());
            }
        });
    }
}
