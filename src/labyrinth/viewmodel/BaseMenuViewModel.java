//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import javafx.application.Platform;
import labyrinth.model.Game;
import labyrinth.service.Services;
import labyrinth.service.serialization.GameDTO;
import java.io.IOException;
import java.nio.file.Files;

public class BaseMenuViewModel implements MenuViewModel {
    private final Game game;
    private final Services services;

    public BaseMenuViewModel(Game game, Services services) {
        this.game = game;
        this.services = services;
    }

    public void exit() {
        System.out.println("Quitter le jeu");
        Platform.exit();
    }

    public void newGame() {
        game.reset();
        System.out.println("Nouvelle partie demandée");
    }

    public void startGame() {
        game.init();
        System.out.println("Partie lancée");
    }

    public void loadGame() {
        services.getDialogService().requestFile().getFile().thenAccept(f -> {
            if (f != null) {
                try {
                    String s = Files.readString(f.toPath());
                    GameDTO dto = services.getSerializationService().deserialize(s);
                    Platform.runLater(() -> game.updateFrom(dto));
                } catch (IOException e) {
                    services.getDialogService().displayMessage("Erreur : " + e.getMessage());
                }
            }
        });
    }

    public void saveGame() {
        services.getDialogService().requestFile().getFile().thenAccept(f -> {
            if (f != null) {
                try {
                    GameDTO dto = new GameDTO(game);
                    String s = services.getSerializationService().serialize(dto);
                    Files.writeString(f.toPath(), s);
                    services.getDialogService().displayMessage("C'est sauvegardé !");
                } catch (IOException e) {
                    services.getDialogService().displayMessage("Erreur : " + e.getMessage());
                }
            }
        });
    }

    public void showAbout() {
        System.out.println("Affichage de l'aide");
    }
    //ouvrir fenetre de gestion
    @Override
    public void showProfilesManager() {
        services.getDialogService().requestShowProfilesManager();
    }
}
//