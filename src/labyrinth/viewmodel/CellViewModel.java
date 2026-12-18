//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import javafx.beans.value.ObservableValue;

public interface CellViewModel {
    TileViewModel getTileViewModel();

    ObservableValue<Boolean> activeProperty();

    void movePlayer();

    boolean isActive();
}
//
