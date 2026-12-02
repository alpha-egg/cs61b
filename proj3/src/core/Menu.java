package core;

import edu.princeton.cs.algs4.StdDraw;

import java.awt.Color;
import java.awt.Font;

/**
 * The screens shown before the game itself: the main menu and the seed prompt.
 */
public class Menu {
    private static final int CANVAS_WIDTH = 80;
    private static final int CANVAS_HEIGHT = 40;
    private static final Color BACKGROUND = new Color(18, 18, 24);
    private static final Color TEXT = new Color(232, 232, 238);
    private static final Color DIM = new Color(150, 150, 165);

    public static void setup() {
        StdDraw.setCanvasSize(900, 560);
        StdDraw.enableDoubleBuffering();
        StdDraw.setXscale(0, CANVAS_WIDTH);
        StdDraw.setYscale(0, CANVAS_HEIGHT);
    }

    /** Returns 'N' for a new game, 'L' for loading, 'Q' for quitting. */
    public static char showMainMenu() {
        while (true) {
            drawMainMenu();
            while (StdDraw.hasNextKeyTyped()) {
                char key = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (key == 'n') {
                    return 'N';
                }
                if (key == 'l') {
                    return 'L';
                }
                if (key == 'r') {
                    return 'R';
                }
                if (key == 'q') {
                    return 'Q';
                }
            }
            StdDraw.pause(20);
        }
    }

    /** Collects digits until S is pressed, then returns the seed. */
    public static long readSeed() {
        StringBuilder typed = new StringBuilder();
        while (true) {
            drawSeed(typed.toString());
            while (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                if (key >= '0' && key <= '9') {
                    typed.append(key);
                } else if ((key == 's' || key == 'S') && typed.length() > 0) {
                    return Long.parseLong(typed.toString());
                }
            }
            StdDraw.pause(20);
        }
    }

    /** A short centered notice, then back to whatever called it. */
    public static void showMessage(String message) {
        StdDraw.clear(BACKGROUND);
        StdDraw.setPenColor(TEXT);
        StdDraw.setFont(new Font("Monaco", Font.PLAIN, 18));
        StdDraw.text(CANVAS_WIDTH / 2.0, CANVAS_HEIGHT / 2.0, message);
        StdDraw.show();
        StdDraw.pause(900);
    }

    static void drawMainMenu() {
        StdDraw.clear(BACKGROUND);
        StdDraw.setPenColor(TEXT);
        StdDraw.setFont(new Font("Monaco", Font.BOLD, 32));
        StdDraw.text(CANVAS_WIDTH / 2.0, 30, "BUILD YOUR OWN WORLD");

        StdDraw.setFont(new Font("Monaco", Font.PLAIN, 18));
        StdDraw.text(CANVAS_WIDTH / 2.0, 23, "N)  New Game");
        StdDraw.text(CANVAS_WIDTH / 2.0, 19, "L)  Load Game");
        StdDraw.text(CANVAS_WIDTH / 2.0, 15, "R)  Replay Saved Run");
        StdDraw.text(CANVAS_WIDTH / 2.0, 11, "Q)  Quit");

        StdDraw.setPenColor(DIM);
        StdDraw.setFont(new Font("Monaco", Font.PLAIN, 13));
        StdDraw.text(CANVAS_WIDTH / 2.0, 6, "press a key");
        StdDraw.show();
    }

    static void drawSeed(String typed) {
        StdDraw.clear(BACKGROUND);
        StdDraw.setPenColor(TEXT);
        StdDraw.setFont(new Font("Monaco", Font.BOLD, 26));
        StdDraw.text(CANVAS_WIDTH / 2.0, 28, "ENTER A SEED");

        StdDraw.setFont(new Font("Monaco", Font.PLAIN, 24));
        StdDraw.text(CANVAS_WIDTH / 2.0, 20, typed.isEmpty() ? "_" : typed);

        StdDraw.setPenColor(DIM);
        StdDraw.setFont(new Font("Monaco", Font.PLAIN, 14));
        StdDraw.text(CANVAS_WIDTH / 2.0, 10, "digits only, S) start");
        StdDraw.show();
    }
}
