package net.yigitguven.create_shared.api.storage;

import com.reveltechnologies.revel_lib.api.item.ItemStackData;

import java.util.Optional;

/**
 * Cross-loader, cross-version abstraction over a Create Item Vault (or compatible vault structure).
 */
public interface VaultAccess {
    int getSlotCount();

    ItemStackData getStack(int slot);

    ItemStackData extractItem(int slot, int maxAmount, boolean simulate);

    ItemStackData insertItem(ItemStackData stack, boolean simulate);

    default int getOccupiedSlots() {
        int occupied = 0;
        int slots = getSlotCount();
        for (int i = 0; i < slots; i++) {
            ItemStackData stack = getStack(i);
            if (stack != null && !stack.isEmpty()) {
                occupied++;
            }
        }
        return occupied;
    }

    default long getTotalItemCount() {
        long total = 0L;
        int slots = getSlotCount();
        for (int i = 0; i < slots; i++) {
            ItemStackData stack = getStack(i);
            if (stack != null && !stack.isEmpty()) {
                total += stack.count();
            }
        }
        return total;
    }

    default long getEstimatedCapacity() {
        return getSlotCount() * 64L;
    }

    default Optional<String> getVaultColor() {
        return Optional.empty();
    }

    /**
     * Optional escape hatch returning the platform-native inventory handler
     * (e.g. NeoForge {@code IItemHandler}) so containers can interact with
     * backing storage without lossy item conversions.
     */
    default Object getNativeHandler() {
        return null;
    }
}
