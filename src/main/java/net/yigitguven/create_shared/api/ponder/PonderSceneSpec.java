package net.yigitguven.create_shared.api.ponder;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Declarative specification for a Ponder scene bound to one or more components and tags.
 */
public final class PonderSceneSpec {
    private final ResourceId id;
    private final ResourceId schematicId;
    private final List<ResourceId> components;
    private final List<ResourceId> tags;
    private final String title;
    private final PonderStoryBoard storyboard;

    private PonderSceneSpec(Builder builder) {
        this.id = Objects.requireNonNull(builder.id, "id");
        this.schematicId = Objects.requireNonNull(builder.schematicId, "schematicId");
        this.components = List.copyOf(builder.components);
        this.tags = List.copyOf(builder.tags);
        this.title = Objects.requireNonNull(builder.title, "title");
        this.storyboard = Objects.requireNonNull(builder.storyboard, "storyboard");
    }

    public static Builder builder(ResourceId id) {
        return new Builder(id);
    }

    public ResourceId id() { return id; }
    public ResourceId schematicId() { return schematicId; }
    public List<ResourceId> components() { return components; }
    public List<ResourceId> tags() { return tags; }
    public String title() { return title; }
    public PonderStoryBoard storyboard() { return storyboard; }

    public static final class Builder {
        private final ResourceId id;
        private ResourceId schematicId;
        private final List<ResourceId> components = new ArrayList<>();
        private final List<ResourceId> tags = new ArrayList<>();
        private String title = "";
        private PonderStoryBoard storyboard;

        private Builder(ResourceId id) {
            this.id = Objects.requireNonNull(id, "id");
        }

        public Builder schematic(ResourceId schematicId) {
            this.schematicId = Objects.requireNonNull(schematicId, "schematicId");
            return this;
        }

        public Builder component(ResourceId componentId) {
            this.components.add(Objects.requireNonNull(componentId, "componentId"));
            return this;
        }

        public Builder components(ResourceId... ids) {
            for (ResourceId c : ids) {
                component(c);
            }
            return this;
        }

        public Builder tag(ResourceId tagId) {
            this.tags.add(Objects.requireNonNull(tagId, "tagId"));
            return this;
        }

        public Builder tags(ResourceId... ids) {
            for (ResourceId t : ids) {
                tag(t);
            }
            return this;
        }

        public Builder title(String title) {
            this.title = Objects.requireNonNull(title, "title");
            return this;
        }

        public Builder storyboard(PonderStoryBoard storyboard) {
            this.storyboard = Objects.requireNonNull(storyboard, "storyboard");
            return this;
        }

        public PonderSceneSpec build() {
            return new PonderSceneSpec(this);
        }
    }
}
