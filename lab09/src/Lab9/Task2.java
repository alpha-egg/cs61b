package Lab9;

import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.Random;

/**
 * Fills the world with trees, then drops a few random squares of flowers,
 * walls and water on top.
 */
public class Task2 {
    private static final int WORLD_WIDTH = 30;
    private static final int WORLD_HEIGHT = 15;
    private static final int RENDER_HEIGHT = 20;
    private static final long SEED = 2873123L;

    private static void fillWithTrees(TETile[][] world) {
        for (int x = 0; x < world.length; x += 1) {
            for (int y = 0; y < world[x].length; y += 1) {
                world[x][y] = Tileset.TREE;
            }
        }
    }

    /**
     * Fills a square of the given size with the given tile. The top left corner of
     * the square goes at (startX, startY); parts of the square that fall outside the
     * world are skipped.
     */
    private static void drawSquare(TETile[][] world, int startX, int startY, int size, TETile tile) {
        for (int x = startX; x < startX + size; x += 1) {
            for (int y = startY; y < startY + size; y += 1) {
                if (x >= 0 && x < world.length && y >= 0 && y < world[x].length) {
                    world[x][y] = tile;
                }
            }
        }
    }

    private static TETile randomTile(Random rand) {
        switch (RandomUtils.uniform(rand, 3)) {
            case 0:
                return Tileset.FLOWER;
            case 1:
                return Tileset.WALL;
            default:
                return Tileset.WATER;
        }
    }

    private static void addRandomSquare(TETile[][] world, Random rand) {
        int size = RandomUtils.uniform(rand, 3, 8);
        int startX = rand.nextInt(world.length);
        int startY = rand.nextInt(world[0].length);
        drawSquare(world, startX, startY, size, randomTile(rand));
    }

    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(WORLD_WIDTH, RENDER_HEIGHT);

        TETile[][] world = new TETile[WORLD_WIDTH][WORLD_HEIGHT];
        fillWithTrees(world);

        Random rand = new Random(SEED);
        for (int i = 0; i < 5; i += 1) {
            addRandomSquare(world, rand);
        }

        ter.renderFrame(world);
    }
}
