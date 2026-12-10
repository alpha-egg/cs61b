package Lab9;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.Random;

/**
 * Task 3 plus save and load. Press n for a new square, s to save, l to load, q to quit.
 */
public class Task4 {
    private static final int WORLD_WIDTH = 30;
    private static final int WORLD_HEIGHT = 15;
    private static final int RENDER_HEIGHT = 20;
    private static final long SEED = 2873123L;
    private static final String SAVE_FILE = "lab09_save.txt";

    private static void fillWithTrees(TETile[][] world) {
        for (int x = 0; x < world.length; x += 1) {
            for (int y = 0; y < world[x].length; y += 1) {
                world[x][y] = Tileset.TREE;
            }
        }
    }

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

    private static void save(int squares) {
        Out out = new Out(SAVE_FILE);
        out.println(squares);
        out.close();
    }

    /** Replays the saved key presses on a fresh world and returns how many squares it drew. */
    private static int load(TETile[][] world) {
        In in = new In(SAVE_FILE);
        if (!in.hasNextLine()) {
            return 0;
        }

        int squares = Integer.parseInt(in.readLine().trim());
        fillWithTrees(world);

        Random rand = new Random(SEED);
        for (int i = 0; i < squares; i += 1) {
            addRandomSquare(world, rand);
        }
        return squares;
    }

    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(WORLD_WIDTH, RENDER_HEIGHT);

        TETile[][] world = new TETile[WORLD_WIDTH][WORLD_HEIGHT];
        fillWithTrees(world);

        Random rand = new Random(SEED);
        int squares = 0;

        while (true) {
            while (StdDraw.hasNextKeyTyped()) {
                char c = StdDraw.nextKeyTyped();
                if (c == 'n') {
                    addRandomSquare(world, rand);
                    squares += 1;
                } else if (c == 's') {
                    save(squares);
                } else if (c == 'l') {
                    rand = new Random(SEED);
                    squares = load(world);
                } else if (c == 'q') {
                    System.exit(0);
                }
            }

            ter.renderFrame(world);
            StdDraw.textLeft(1, WORLD_HEIGHT + 2, "Squares: " + squares);
            StdDraw.pause(2);
        }
    }
}
