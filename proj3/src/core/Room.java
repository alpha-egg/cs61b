package core;

import tileengine.Tileset;

/**
 * One rectangular room. Coordinates are the bottom left corner, matching the tile grid.
 */
public class Room {
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Room(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int centerX() {
        return x + width / 2;
    }

    public int centerY() {
        return y + height / 2;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    /** True when the two rooms are closer than one empty tile apart. */
    public boolean touches(Room other) {
        return x - 1 < other.x + other.width + 1 && other.x - 1 < x + width + 1
                && y - 1 < other.y + other.height + 1 && other.y - 1 < y + height + 1;
    }

    public void carve(World world) {
        for (int i = x; i < x + width; i += 1) {
            for (int j = y; j < y + height; j += 1) {
                world.setTile(i, j, Tileset.FLOOR);
            }
        }
    }
}
