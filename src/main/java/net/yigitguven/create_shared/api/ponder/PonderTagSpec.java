package net.yigitguven.create_shared.api.ponder;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Declarative specification for a Ponder tag grouping related components.
 */
public final class PonderTagSpec {
    private final ResourceId id;
    private final ResourceId iconItem;
    private final String title;
    private final String description;
    private final List<ResourceId> components;

    private PonderTagSpec(Builder builder) {
        this.id = Objects.requireNonNull(builder.id, "id");
        this.iconItem = Objects.requireNonNull(builder.iconItem, "iconItem");
        this.title = Objects.requireNonNull(builder.title, "title");
        this.description = Objects.requireNonNull(builder.description, "description");
        this.components = List.copyOf(builder.components);
    }

    public static Builder builder(ResourceId id) {
        return new Builder(id);
    }

    public ResourceId id() { return id; }
    public ResourceId iconItem() { return iconItem; }
    public String title() { return title; }
    public String description() { return description; }
    public List<ResourceId> components() { return components; }

    public static final class Builder {
        private final ResourceId id;
        private ResourceId iconItem;
        private String title = "";
        private String description = "";
        private final List<ResourceId> components = new ArrayList<>();

        private Builder(ResourceId id) {
            this.id = Objects.requireNonNull(id, "id");
        }

        public Builder iconItem(ResourceId iconItem) {
            this.iconItem = Objects.requireNonNull(iconItem, "iconItem");
            return this;
        }

        public Builder title(String title) {
            this.title = Objects.requireNonNull(title, "title");
            return this;
        }

        public Builder description(String description) {
            this.description = Objects.requireNonNull(description, "description");
            return this;
        }

        public Builder component(ResourceId itemOrBlockId) {
            this.components.add(Objects.requireNonNull(itemOrBlockId, "itemOrBlockId"));
            return this;
        }

        public Builder components(ResourceId... ids) {
            for (ResourceId c : ids) {
                component(c);
            }
            return this;
        }

        public PonderTagSpec build() {
            return new PonderTagSpec(this);
        }
    }
}
