package net.yigitguven.create_shared.api.fan;

import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.item.ItemStackData;
import com.reveltechnologies.revel_lib.api.world.EntitySnapshot;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

/**
 * Declarative specification for a custom Create Encased Fan processing type.
 */
public final class FanProcessingTypeSpec {
    private final ResourceId id;
    private final int priority;
    private final List<ResourceId> catalystBlocks;
    private final List<ResourceId> catalystFluids;
    private final ResourceId particleId;
    private final int particleColorRgb;
    private final BiPredicate<WorldAccess, ItemStackData> canProcess;
    private final BiFunction<WorldAccess, ItemStackData, List<ItemStackData>> processItem;
    private final BiConsumer<WorldAccess, EntitySnapshot> affectEntity;

    private FanProcessingTypeSpec(Builder builder) {
        this.id = Objects.requireNonNull(builder.id, "id");
        this.priority = builder.priority;
        this.catalystBlocks = List.copyOf(builder.catalystBlocks);
        this.catalystFluids = List.copyOf(builder.catalystFluids);
        this.particleId = builder.particleId;
        this.particleColorRgb = builder.particleColorRgb & 0xFFFFFF;
        this.canProcess = builder.canProcess;
        this.processItem = builder.processItem;
        this.affectEntity = builder.affectEntity;
    }

    public static Builder builder(ResourceId id) {
        return new Builder(id);
    }

    public ResourceId id() { return id; }
    public int priority() { return priority; }
    public List<ResourceId> catalystBlocks() { return catalystBlocks; }
    public List<ResourceId> catalystFluids() { return catalystFluids; }
    public ResourceId particleId() { return particleId; }
    public int particleColorRgb() { return particleColorRgb; }
    public BiPredicate<WorldAccess, ItemStackData> canProcess() { return canProcess; }
    public BiFunction<WorldAccess, ItemStackData, List<ItemStackData>> processItem() { return processItem; }
    public BiConsumer<WorldAccess, EntitySnapshot> affectEntity() { return affectEntity; }

    public static final class Builder {
        private final ResourceId id;
        private int priority = 100;
        private final List<ResourceId> catalystBlocks = new ArrayList<>();
        private final List<ResourceId> catalystFluids = new ArrayList<>();
        private ResourceId particleId;
        private int particleColorRgb = 0xFFFFFF;
        private BiPredicate<WorldAccess, ItemStackData> canProcess = (world, stack) -> false;
        private BiFunction<WorldAccess, ItemStackData, List<ItemStackData>> processItem = (world, stack) -> List.of();
        private BiConsumer<WorldAccess, EntitySnapshot> affectEntity = (world, entity) -> {};

        private Builder(ResourceId id) {
            this.id = Objects.requireNonNull(id, "id");
        }

        public Builder priority(int priority) {
            this.priority = priority;
            return this;
        }

        public Builder catalystBlock(ResourceId blockId) {
            this.catalystBlocks.add(Objects.requireNonNull(blockId, "blockId"));
            return this;
        }

        public Builder catalystFluid(ResourceId fluidId) {
            this.catalystFluids.add(Objects.requireNonNull(fluidId, "fluidId"));
            return this;
        }

        public Builder particle(ResourceId particleId, int colorRgb) {
            this.particleId = Objects.requireNonNull(particleId, "particleId");
            this.particleColorRgb = colorRgb;
            return this;
        }

        public Builder canProcess(BiPredicate<WorldAccess, ItemStackData> canProcess) {
            this.canProcess = Objects.requireNonNull(canProcess, "canProcess");
            return this;
        }

        public Builder processItem(BiFunction<WorldAccess, ItemStackData, List<ItemStackData>> processItem) {
            this.processItem = Objects.requireNonNull(processItem, "processItem");
            return this;
        }

        public Builder affectEntity(BiConsumer<WorldAccess, EntitySnapshot> affectEntity) {
            this.affectEntity = Objects.requireNonNull(affectEntity, "affectEntity");
            return this;
        }

        public FanProcessingTypeSpec build() {
            return new FanProcessingTypeSpec(this);
        }
    }
}
