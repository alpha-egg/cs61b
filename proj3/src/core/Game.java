package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Runs one game once a world exists: draws the frame and reacts to keys.
 */
public class Game {
    private static final int WORLD_WIDTH = 80;
    private static final int WORLD_HEIGHT = 40;

    private final TERenderer renderer;
    private final World world;
    private final Avatar avatar;
    private final long seed;
    private int moves;

    public Game(long seed, TERenderer renderer) {
        this.seed = seed;
        this.renderer = renderer;
        this.world = new World(WORLD_WIDTH, WORLD_HEIGHT);
        new WorldGenerator(seed).generate(world);

        int[] spawn = spawnPoint();
        this.avatar = new Avatar(world, spawn[0], spawn[1]);
    }

    public World world() {
        return world;
    }

    public long seed() {
        return seed;
    }

    public int moves() {
        return moves;
    }

    /** Any walkable tile, picked with the seed so the same seed always starts on the same tile. */
    private int[] spawnPoint() {
        List<int[]> tiles = new ArrayList<>();
        for (int x = 0; x < world.width(); x += 1) {
            for (int y = 0; y < world.height(); y += 1) {
                if (World.walkable(world.tileAt(x, y))) {
                    tiles.add(new int[]{x, y});
                }
            }
        }
        return tiles.get(new Random(seed).nextInt(tiles.size()));
    }

    public void run() {
        renderer.initialize(WORLD_WIDTH, WORLD_HEIGHT);
        while (true) {
            renderer.renderFrame(world.tiles());
            while (StdDraw.hasNextKeyTyped()) {
                handleKey(StdDraw.nextKeyTyped());
            }
            StdDraw.pause(16);
        }
    }

    private void handleKey(char typed) {
        char key = Character.toLowerCase(typed);
        if (key == 'w') {
            step(0, 1);
        } else if (key == 'a') {
            step(-1, 0);
        } else if (key == 's') {
            step(0, -1);
        } else if (key == 'd') {
            step(1, 0);
        } else if (key == 'q') {
            System.exit(0);
        }
    }

    private void step(int dx, int dy) {
        if (avatar.move(world, dx, dy)) {
            moves += 1;
        }
    }
}
