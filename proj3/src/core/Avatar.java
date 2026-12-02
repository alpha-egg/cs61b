package core;

import tileengine.TETile;
import tileengine.Tileset;

/**
 * The player. Remembers what tile it is standing on so walking across flowers and grass does not
 * wipe them out.
 */
public class Avatar {
    private int x;
    private int y;
    private TETile under;

    public Avatar(World world, int x, int y) {
        this.x = x;
        this.y = y;
        this.under = world.tileAt(x, y);
        world.setTile(x, y, Tileset.AVATAR);
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    /** Moves one tile if the target is walkable; returns whether the avatar actually moved. */
    public boolean move(World world, int dx, int dy) {
        int nextX = x + dx;
        int nextY = y + dy;
        if (!World.walkable(world.tileAt(nextX, nextY))) {
            return false;
        }

        world.setTile(x, y, under);
        under = world.tileAt(nextX, nextY);
        x = nextX;
        y = nextY;
        world.setTile(x, y, Tileset.AVATAR);
        return true;
    }
}
