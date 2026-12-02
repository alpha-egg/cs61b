package core;

import tileengine.TERenderer;

public class Main {
    public static void main(String[] args) {
        TERenderer renderer = new TERenderer();
        Menu.setup();

        while (true) {
            char choice = Menu.showMainMenu();
            if (choice == 'Q') {
                System.exit(0);
            }

            long seed;
            String savedMoves = "";
            if (choice == 'N') {
                seed = Menu.readSeed();
            } else {
                String[] save = SaveLoad.load();
                if (save == null) {
                    Menu.showMessage("No save file yet.");
                    continue;
                }
                seed = Long.parseLong(save[0]);
                savedMoves = save[1];
            }

            if (choice == 'R') {
                Game replay = new Game(seed, renderer);
                replay.replayVisually(savedMoves);
                replay.run();
            } else {
                new Game(seed, renderer, savedMoves).run();
            }
            Menu.setup();
        }
    }
}
