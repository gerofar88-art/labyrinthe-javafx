//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import javafx.beans.value.ObservableValue;
import labyrinth.model.MazeMove;

public interface SlotViewModel {
    MazeMove getMazeMove();

    TileViewModel getExtraTileViewModel();

    ObservableValue<Boolean> activeProperty();

    ObservableValue<Boolean> forbiddenProperty();

    ObservableValue<Boolean> magnetizedProperty();

    void magnetize();

    void demagnetize();

    void moveMaze();

    boolean isActive();

    boolean isForbidden();

    boolean isMagnetized();
}
//
