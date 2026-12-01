package core;

import tileengine.TETile;
import tileengine.Tileset;

/**
 * A rectangular grid of tiles. Everything else reads and writes the grid through this class, so
 * generation, movement and saving all agree on what a world is.
 */
public class World {
    private final TETile[][] tiles;
    private final int width;
    private final int height;

    public World(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new TETile[width][height];
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public boolean inBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public TETile tileAt(int x, int y) {
        if (!inBounds(x, y)) {
            return Tileset.NOTHING;
        }
        return tiles[x][y];
    }

    public void setTile(int x, int y, TETile tile) {
        if (inBounds(x, y)) {
            tiles[x][y] = tile;
        }
    }

    public void fill(TETile tile) {
        for (int x = 0; x < width; x += 1) {
            for (int y = 0; y < height; y += 1) {
                tiles[x][y] = tile;
            }
        }
    }

    /** Anything the avatar is allowed to stand on. */
    public static boolean walkable(TETile tile) {
        return tile == Tileset.FLOOR || tile == Tileset.GRASS || tile == Tileset.FLOWER
                || tile == Tileset.SAND || tile == Tileset.UNLOCKED_DOOR;
    }

    public TETile[][] tiles() {
        return tiles;
    }
}
