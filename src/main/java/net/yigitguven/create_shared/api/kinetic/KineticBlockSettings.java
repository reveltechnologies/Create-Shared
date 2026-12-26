package net.yigitguven.create_shared.api.kinetic;

import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.block.BlockSettings;
import net.yigitguven.create_shared.api.interaction.GoggleTooltipProvider;
import net.yigitguven.create_shared.api.interaction.WrenchBehavior;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/**
 * Registration settings for a kinetic block, wrapping Revel Lib's {@link BlockSettings}
 * with Create kinetic properties.
 */
public final class KineticBlockSettings {
    private final BlockSettings blockSettings;
    private final KineticType kineticType;
    private final ShaftRenderMode renderMode;
    private final double stressImpact;
    private final double stressCapacity;
    private final Axis defaultAxis;
    private final Set<Direction> shaftFaces;
    private final ResourceId kineticBlockEntityId;
    private final WrenchBehavior wrenchBehavior;
    private final GoggleTooltipProvider goggleTooltipProvider;

    private KineticBlockSettings(Builder builder) {
        this.blockSettings = Objects.requireNonNull(builder.blockSettings, "blockSettings");
        this.kineticType = builder.kineticType;
        this.renderMode = builder.renderMode;
        this.stressImpact = builder.stressImpact;
        this.stressCapacity = builder.stressCapacity;
        this.defaultAxis = builder.defaultAxis;
        this.shaftFaces = Collections.unmodifiableSet(EnumSet.copyOf(builder.shaftFaces));
        this.kineticBlockEntityId = builder.kineticBlockEntityId;
        this.wrenchBehavior = builder.wrenchBehavior;
        this.goggleTooltipProvider = builder.goggleTooltipProvider;
    }

    public static Builder builder(BlockSettings blockSettings) {
        return new Builder(blockSettings);
    }

    public BlockSettings blockSettings() {
        return blockSettings;
    }

    public KineticType kineticType() {
        return kineticType;
    }

    public ShaftRenderMode renderMode() {
        return renderMode;
    }

    public double stressImpact() {
        return stressImpact;
    }

    public double stressCapacity() {
        return stressCapacity;
    }

    public Axis defaultAxis() {
        return defaultAxis;
    }

    public Set<Direction> shaftFaces() {
        return shaftFaces;
    }

    public ResourceId kineticBlockEntityId() {
        return kineticBlockEntityId;
    }

    public WrenchBehavior wrenchBehavior() {
        return wrenchBehavior;
    }

    public GoggleTooltipProvider goggleTooltipProvider() {
        return goggleTooltipProvider;
    }

    public static final class Builder {
        private final BlockSettings blockSettings;
        private KineticType kineticType = KineticType.SHAFT;
        private ShaftRenderMode renderMode = ShaftRenderMode.SHAFT;
        private double stressImpact = 0.0;
        private double stressCapacity = 0.0;
        private Axis defaultAxis = Axis.Y;
        private final EnumSet<Direction> shaftFaces = EnumSet.of(Direction.UP, Direction.DOWN);
        private ResourceId kineticBlockEntityId;
        private WrenchBehavior wrenchBehavior;
        private GoggleTooltipProvider goggleTooltipProvider;

        public Builder(BlockSettings blockSettings) {
            this.blockSettings = Objects.requireNonNull(blockSettings, "blockSettings");
        }

        public Builder kineticType(KineticType kineticType) {
            this.kineticType = Objects.requireNonNull(kineticType, "kineticType");
            return this;
        }

        public Builder renderMode(ShaftRenderMode renderMode) {
            this.renderMode = Objects.requireNonNull(renderMode, "renderMode");
            return this;
        }

        public Builder stressImpact(double stressImpact) {
            if (stressImpact < 0.0) {
                throw new IllegalArgumentException("stressImpact must be >= 0");
            }
            this.stressImpact = stressImpact;
            return this;
        }

        public Builder stressCapacity(double stressCapacity) {
            if (stressCapacity < 0.0) {
                throw new IllegalArgumentException("stressCapacity must be >= 0");
            }
            this.stressCapacity = stressCapacity;
            return this;
        }

        public Builder defaultAxis(Axis defaultAxis) {
            this.defaultAxis = Objects.requireNonNull(defaultAxis, "defaultAxis");
            return this;
        }

        public Builder shaftFaces(Direction... faces) {
            Objects.requireNonNull(faces, "faces");
            this.shaftFaces.clear();
            for (Direction face : faces) {
                this.shaftFaces.add(Objects.requireNonNull(face, "face"));
            }
            return this;
        }

        public Builder kineticBlockEntity(ResourceId blockEntityId) {
            this.kineticBlockEntityId = Objects.requireNonNull(blockEntityId, "blockEntityId");
            return this;
        }

        public Builder wrenchBehavior(WrenchBehavior wrenchBehavior) {
            this.wrenchBehavior = wrenchBehavior;
            return this;
        }

        public Builder goggleTooltip(GoggleTooltipProvider provider) {
            this.goggleTooltipProvider = provider;
            return this;
        }

        public KineticBlockSettings build() {
            return new KineticBlockSettings(this);
        }
    }
}
