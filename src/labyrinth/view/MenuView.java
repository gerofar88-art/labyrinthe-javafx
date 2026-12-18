package labyrinth.view;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import labyrinth.viewmodel.MenuViewModel;

public class MenuView extends MenuBar {
    public MenuView(MenuViewModel menuViewModel) {
        Menu gameMenu = new Menu("Jeu");
        MenuItem newGameItem = new MenuItem("Nouvelle partie");
        MenuItem startGameItem = new MenuItem("Démarrer la partie");
        MenuItem exitItem = new MenuItem("Quitter");
        
        newGameItem.setOnAction(e -> menuViewModel.newGame());
        startGameItem.setOnAction(e -> menuViewModel.startGame());
        exitItem.setOnAction(e -> menuViewModel.exit());
        
        gameMenu.getItems().addAll(newGameItem, startGameItem, exitItem);

        Menu editMenu = new Menu("Edit");
        MenuItem manageProfilesItem = new MenuItem("Manage Profiles...");
        manageProfilesItem.setOnAction(e -> menuViewModel.showProfilesManager());
        editMenu.getItems().add(manageProfilesItem);

        getMenus().addAll(gameMenu, editMenu);
    }
}
