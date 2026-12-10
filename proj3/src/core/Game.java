package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Runs one game once a world exists: draws the frame and reacts to keys.
 */
public class Game {
    private static final int WORLD_WIDTH = 80;
    private static final int WORLD_HEIGHT = 40;
    private static final int HUD_HEIGHT = 4;
    private static final int SIGHT_RADIUS = 10;

    private final TERenderer renderer;
    private final World world;
    private final Avatar avatar;
    private final long seed;
    private final StringBuilder moveLog;
    private boolean colonHeld;
    private boolean lineOfSight;
    private int moves;

    public Game(long seed, TERenderer renderer) {
        this(seed, renderer, "");
    }

    public Game(long seed, TERenderer renderer, String savedMoves) {
        this.seed = seed;
        this.renderer = renderer;
        this.world = new World(WORLD_WIDTH, WORLD_HEIGHT);
        this.moveLog = new StringBuilder();
        new WorldGenerator(seed).generate(world);

        int[] spawn = spawnPoint();
        this.avatar = new Avatar(world, spawn[0], spawn[1]);

        for (char key : savedMoves.toCharArray()) {
            replay(key);
        }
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

    public String moveLog() {
        return moveLog.toString();
    }

    Avatar avatar() {
        return avatar;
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
        renderer.initialize(WORLD_WIDTH, WORLD_HEIGHT + HUD_HEIGHT);
        while (true) {
            while (StdDraw.hasNextKeyTyped()) {
                handleKey(StdDraw.nextKeyTyped());
            }
            TETile[][] shown = view();
            renderer.renderFrame(shown);
            drawHud(shown);
            StdDraw.show();
            StdDraw.pause(16);
        }
    }

    /** Animates the saved moves, then leaves the game running from the resulting state. */
    public void replayVisually(String savedMoves) {
        renderer.initialize(WORLD_WIDTH, WORLD_HEIGHT + HUD_HEIGHT);
        for (char key : savedMoves.toCharArray()) {
            replay(key);
            TETile[][] shown = view();
            renderer.renderFrame(shown);
            drawHud(shown);
            StdDraw.show();
            StdDraw.pause(45);
        }
    }

    /**
     * The grid handed to the renderer: the world itself, or only the tiles the avatar can see when
     * line of sight is switched on.
     */
    private TETile[][] view() {
        if (!lineOfSight) {
            return world.tiles();
        }

        boolean[][] seen = new boolean[WORLD_WIDTH][WORLD_HEIGHT];
        seen[avatar.x()][avatar.y()] = true;
        for (double angle = 0; angle < 2 * Math.PI; angle += 0.015) {
            castRay(seen, Math.cos(angle), Math.sin(angle));
        }

        TETile[][] shown = new TETile[WORLD_WIDTH][WORLD_HEIGHT];
        for (int x = 0; x < WORLD_WIDTH; x += 1) {
            for (int y = 0; y < WORLD_HEIGHT; y += 1) {
                shown[x][y] = seen[x][y] ? world.tileAt(x, y) : Tileset.NOTHING;
            }
        }
        return shown;
    }

    private void castRay(boolean[][] seen, double dx, double dy) {
        double x = avatar.x() + 0.5;
        double y = avatar.y() + 0.5;
        for (int step = 0; step < 2 * SIGHT_RADIUS; step += 1) {
            x += dx * 0.5;
            y += dy * 0.5;
            int tileX = (int) Math.floor(x);
            int tileY = (int) Math.floor(y);
            if (!world.inBounds(tileX, tileY)) {
                return;
            }
            seen[tileX][tileY] = true;
            if (world.tileAt(tileX, tileY) == Tileset.WALL) {
                return;
            }
        }
    }

    private void drawHud(TETile[][] shown) {
        StdDraw.setPenColor(200, 205, 215);
        StdDraw.setFont(new Font("Monaco", Font.PLAIN, 11));

        StdDraw.textLeft(1, WORLD_HEIGHT + 2.4,
                "seed " + seed + "    pos (" + avatar.x() + ", " + avatar.y() + ")    moves " + moves);
        StdDraw.textLeft(1, WORLD_HEIGHT + 1.1,
                "WASD move    v line of sight " + (lineOfSight ? "on " : "off")
                        + "    :q save and quit    hover a tile for its name");

        int mouseX = (int) Math.floor(StdDraw.mouseX());
        int mouseY = (int) Math.floor(StdDraw.mouseY());
        String label;
        if (mouseY >= WORLD_HEIGHT) {
            label = "hover the world";
        } else if (!world.inBounds(mouseX, mouseY)) {
            label = "outside the world";
        } else if (shown[mouseX][mouseY] == Tileset.NOTHING
                && world.tileAt(mouseX, mouseY) != Tileset.NOTHING) {
            label = "unseen";
        } else {
            label = world.tileAt(mouseX, mouseY).description();
        }
        StdDraw.textRight(WORLD_WIDTH - 1, WORLD_HEIGHT + 1.1, label);
    }

    void handleKey(char typed) {
        char key = Character.toLowerCase(typed);
        if (colonHeld) {
            colonHeld = false;
            if (key == 'q') {
                SaveLoad.save(seed, moveLog.toString());
                System.exit(0);
            }
            return;
        }

        if (key == ':') {
            colonHeld = true;
        } else if (key == 'v') {
            lineOfSight = !lineOfSight;
        } else if (key == 'w') {
            step(0, 1, 'w');
        } else if (key == 'a') {
            step(-1, 0, 'a');
        } else if (key == 's') {
            step(0, -1, 's');
        } else if (key == 'd') {
            step(1, 0, 'd');
        }
    }

    private void step(int dx, int dy, char key) {
        if (avatar.move(world, dx, dy)) {
            moves += 1;
            moveLog.append(key);
        }
    }

    private void replay(char key) {
        if (key == 'w') {
            step(0, 1, 'w');
        } else if (key == 'a') {
            step(-1, 0, 'a');
        } else if (key == 's') {
            step(0, -1, 's');
        } else if (key == 'd') {
            step(1, 0, 'd');
        }
    }
}
