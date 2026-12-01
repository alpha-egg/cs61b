package core;

import tileengine.TERenderer;

public class Main {
    private static final int WORLD_WIDTH = 80;
    private static final int WORLD_HEIGHT = 40;
    private static final long SEED = 12345L;

    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(WORLD_WIDTH, WORLD_HEIGHT);

        World world = new World(WORLD_WIDTH, WORLD_HEIGHT);
        new WorldGenerator(SEED).generate(world);

        ter.renderFrame(world.tiles());
    }
}
