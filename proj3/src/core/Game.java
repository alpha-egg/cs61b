package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;

/**
 * Runs one game once a world exists: draws the frame and reacts to keys.
 */
public class Game {
    private static final int WORLD_WIDTH = 80;
    private static final int WORLD_HEIGHT = 40;

    private final TERenderer renderer;
    private final World world;
    private final long seed;

    public Game(long seed, TERenderer renderer) {
        this.seed = seed;
        this.renderer = renderer;
        this.world = new World(WORLD_WIDTH, WORLD_HEIGHT);
        new WorldGenerator(seed).generate(world);
    }

    public World world() {
        return world;
    }

    public long seed() {
        return seed;
    }

    public void run() {
        renderer.initialize(WORLD_WIDTH, WORLD_HEIGHT);
        while (true) {
            renderer.renderFrame(world.tiles());
            while (StdDraw.hasNextKeyTyped()) {
                char key = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (key == 'q') {
                    return;
                }
            }
            StdDraw.pause(16);
        }
    }
}
