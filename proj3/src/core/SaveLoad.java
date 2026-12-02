package core;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;

/**
 * Saves a game as the seed plus the list of moves, which is enough to rebuild it exactly.
 */
public class SaveLoad {
    private static final String FILE = "save.txt";

    public static boolean exists() {
        return new java.io.File(FILE).exists();
    }

    public static void save(long seed, String moves) {
        Out out = new Out(FILE);
        out.println(seed);
        out.println(moves);
        out.close();
    }

    /** Returns the seed on index 0 and the move string on index 1, or null when there is no save. */
    public static String[] load() {
        if (!exists()) {
            return null;
        }
        In in = new In(FILE);
        if (!in.hasNextLine()) {
            return null;
        }
        String seed = in.readLine().trim();
        String moves = in.hasNextLine() ? in.readLine().trim() : "";
        in.close();
        return new String[]{seed, moves};
    }
}
