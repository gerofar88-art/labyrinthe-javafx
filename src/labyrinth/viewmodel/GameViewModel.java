//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import java.util.List;
import javafx.beans.value.ObservableValue;
import labyrinth.model.GameState;

public interface GameViewModel {
    ObservableValue<String> titleProperty();

    ObservableValue<GameState> stateProperty();

    MenuViewModel getMenuViewModel();

    MazeViewModel getMazeViewModel();

    List<PlayerViewModel> getPlayersViewModel();

    ObservableValue<Integer> currentPlayerProperty();

    ObservableValue<MazeViewModel> mazeViewModelProperty();

    void startGame();

    String getTitle();

    GameState getState();

    int getCurrentPlayer();
}
//
