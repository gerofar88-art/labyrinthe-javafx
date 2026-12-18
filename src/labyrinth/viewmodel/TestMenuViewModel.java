package labyrinth.viewmodel;

import javafx.application.Platform;

public class TestMenuViewModel implements MenuViewModel {
    @Override
    public void exit() {
        System.out.println("Quitter le jeu");
        Platform.exit();
    }

    @Override
    public void newGame() {
        System.out.println("Nouvelle partie demandée");
    }

    @Override
    public void startGame() {
        System.out.println("Partie commencée (Test)");
    }

    @Override public void loadGame() {}
    @Override public void saveGame() {}

    @Override
    public void showAbout() {
        System.out.println("Affichage de l'aide");
    }
    @Override
    public void showProfilesManager() {
        // test stub — rien à faire
    }
}
