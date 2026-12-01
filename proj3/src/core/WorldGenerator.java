package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Builds a world from a seed: rooms first, then hallways joining them, then decoration and walls.
 * Each pass only touches the grid, so they can be tuned or replaced one at a time.
 */
public class WorldGenerator {
    private static final int ROOM_TARGET = 14;
    private static final int ROOM_TRIES = 400;
    private static final int ROOM_MIN = 4;
    private static final int ROOM_MAX = 9;

    private final Random rand;
    private final List<Room> rooms;

    public WorldGenerator(long seed) {
        this.rand = new Random(seed);
        this.rooms = new ArrayList<>();
    }

    public void generate(World world) {
        world.fill(Tileset.NOTHING);
        placeRooms(world);
        connectRooms(world);
        decorate(world);
        addWalls(world);
    }

    public List<Room> rooms() {
        return rooms;
    }

    private void placeRooms(World world) {
        int tries = 0;
        while (rooms.size() < ROOM_TARGET && tries < ROOM_TRIES) {
            tries += 1;
            int w = RandomUtils.uniform(rand, ROOM_MIN, ROOM_MAX);
            int h = RandomUtils.uniform(rand, ROOM_MIN, ROOM_MAX);
            int x = RandomUtils.uniform(rand, 1, world.width() - w - 1);
            int y = RandomUtils.uniform(rand, 1, world.height() - h - 1);

            Room candidate = new Room(x, y, w, h);
            if (overlaps(candidate)) {
                continue;
            }
            rooms.add(candidate);
            candidate.carve(world);
        }
    }

    private boolean overlaps(Room candidate) {
        for (Room room : rooms) {
            if (room.touches(candidate)) {
                return true;
            }
        }
        return false;
    }

    /** Joins every room to the closest room that is already joined, so the world is connected. */
    private void connectRooms(World world) {
        for (int i = 1; i < rooms.size(); i += 1) {
            Room from = rooms.get(i);
            Room closest = rooms.get(0);
            double best = distance(from, closest);
            for (int j = 1; j < i; j += 1) {
                double d = distance(from, rooms.get(j));
                if (d < best) {
                    best = d;
                    closest = rooms.get(j);
                }
            }
            carveHallway(world, from.centerX(), from.centerY(), closest.centerX(), closest.centerY());
        }
    }

    private double distance(Room a, Room b) {
        int dx = a.centerX() - b.centerX();
        int dy = a.centerY() - b.centerY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    private void carveHallway(World world, int x1, int y1, int x2, int y2) {
        if (rand.nextBoolean()) {
            carveHorizontal(world, x1, x2, y1);
            carveVertical(world, y1, y2, x2);
        } else {
            carveVertical(world, y1, y2, x1);
            carveHorizontal(world, x1, x2, y2);
        }
    }

    private void carveHorizontal(World world, int x1, int x2, int y) {
        int lo = Math.min(x1, x2);
        int hi = Math.max(x1, x2);
        for (int x = lo; x <= hi; x += 1) {
            carveFloor(world, x, y);
        }
    }

    private void carveVertical(World world, int y1, int y2, int x) {
        int lo = Math.min(y1, y2);
        int hi = Math.max(y1, y2);
        for (int y = lo; y <= hi; y += 1) {
            carveFloor(world, x, y);
        }
    }

    private void carveFloor(World world, int x, int y) {
        if (world.tileAt(x, y) == Tileset.NOTHING) {
            world.setTile(x, y, Tileset.FLOOR);
        }
    }

    private void decorate(World world) {
        for (int x = 0; x < world.width(); x += 1) {
            for (int y = 0; y < world.height(); y += 1) {
                if (world.tileAt(x, y) != Tileset.FLOOR) {
                    continue;
                }
                int roll = rand.nextInt(100);
                if (roll < 6) {
                    world.setTile(x, y, Tileset.GRASS);
                } else if (roll < 9) {
                    world.setTile(x, y, Tileset.FLOWER);
                }
            }
        }

        for (Room room : rooms) {
            if (room.width() >= 6 && room.height() >= 6 && rand.nextInt(3) == 0) {
                addPond(world, room);
            }
        }
    }

    /** A small pond, kept a couple of tiles away from the room center so hallways stay usable. */
    private void addPond(World world, Room room) {
        int x = room.x() + RandomUtils.uniform(rand, 1, room.width() - 2);
        int y = room.y() + RandomUtils.uniform(rand, 1, room.height() - 2);
        if (Math.abs(x - room.centerX()) <= 1 && Math.abs(y - room.centerY()) <= 1) {
            return;
        }
        for (int i = x; i < x + 2; i += 1) {
            for (int j = y; j < y + 2; j += 1) {
                if (world.tileAt(i, j) == Tileset.FLOOR) {
                    world.setTile(i, j, Tileset.WATER);
                }
            }
        }
    }

    private void addWalls(World world) {
        for (int x = 0; x < world.width(); x += 1) {
            for (int y = 0; y < world.height(); y += 1) {
                if (world.tileAt(x, y) == Tileset.NOTHING && hasFloorNeighbor(world, x, y)) {
                    world.setTile(x, y, Tileset.WALL);
                }
            }
        }
    }

    private boolean hasFloorNeighbor(World world, int x, int y) {
        for (int dx = -1; dx <= 1; dx += 1) {
            for (int dy = -1; dy <= 1; dy += 1) {
                TETile tile = world.tileAt(x + dx, y + dy);
                if (tile == Tileset.FLOOR || tile == Tileset.GRASS || tile == Tileset.FLOWER
                        || tile == Tileset.WATER) {
                    return true;
                }
            }
        }
        return false;
    }
}
