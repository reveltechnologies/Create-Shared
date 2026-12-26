package net.yigitguven.create_shared.api;

/**
 * Entrypoint interface for Create addons built on Create Shared and Revel Lib.
 * Implementations are discovered via Java {@link java.util.ServiceLoader}
 * using {@code META-INF/services/net.yigitguven.create_shared.api.CreateSharedMod}.
 */
public interface CreateSharedMod {
    /**
     * Called during mod initialization after Revel Lib and Create Shared services are ready.
     */
    void onInitialize();
}
