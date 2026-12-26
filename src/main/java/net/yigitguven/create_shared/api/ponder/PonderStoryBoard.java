package net.yigitguven.create_shared.api.ponder;

/**
 * Functional callback that populates a Ponder scene storyboard.
 */
@FunctionalInterface
public interface PonderStoryBoard {
    void build(PonderSceneBuilder scene);
}
