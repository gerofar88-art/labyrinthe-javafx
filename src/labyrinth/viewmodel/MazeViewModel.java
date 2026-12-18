//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import java.util.Map;
import javafx.beans.value.ObservableValue;
import labyrinth.model.GameState;
import labyrinth.model.MazeMove;
import labyrinth.util.collection.Grid;

public interface MazeViewModel {
    Grid<CellViewModel> getCellViewModels();

    TileViewModel getExtraTileViewModel();

    void rotateExtraTile(int var1);

    Map<MazeMove, SlotViewModel> getSlotViewModels();

    ObservableValue<GameState> stateProperty();

    ObservableValue<MazeMove> forbiddenMoveProperty();

    GameState getState();

    MazeMove getForbiddenMove();
}
//
