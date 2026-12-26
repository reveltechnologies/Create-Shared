package net.yigitguven.create_shared.neoforge;

import net.yigitguven.create_shared.api.CreateSharedMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ServiceLoader;

@Mod("create_shared")
public class CreateSharedNeoForge {
    public static final String MOD_ID = "create_shared";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public CreateSharedNeoForge(IEventBus modEventBus) {
        LOGGER.info("Initializing Create: Shared for NeoForge 1.21.1...");

        for (CreateSharedMod mod : ServiceLoader.load(CreateSharedMod.class)) {
            LOGGER.info("Discovered CreateSharedMod entrypoint: {}", mod.getClass().getName());
            mod.onInitialize();
        }

        NeoForgeCreateRegistryService.attachAll(modEventBus);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            CreateSharedNeoForgeClient.register(modEventBus);
        }
    }
}
