package labyrinth.view;

import javafx.scene.layout.BorderPane;
import labyrinth.viewmodel.GameViewModel;

public class GameView extends BorderPane {
  public GameView(GameViewModel gameViewModel) {
    MenuView menuView = new MenuView(gameViewModel.getMenuViewModel());
    setTop(menuView);

    MainView mainView = new MainView(gameViewModel);
    setCenter(mainView);
    
    PlayersView playersView = new PlayersView(gameViewModel);
    setRight(playersView);
  }
}

