//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import java.util.List;
import java.util.OptionalInt;
import java.util.UUID;

import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;

public interface PlayerViewModel {
    int getIndex();
    ObservableValue<Boolean> activeProperty();
    boolean isActive();
    ObservableValue<Boolean> lockedProperty();
    boolean isLocked();
    ObservableValue<String> nameProperty();
    String getName();
    ObservableValue<Image> pictureProperty();
    Image getPicture();
    ObservableValue<Boolean> currentPlayerProperty();
    boolean isCurrentPlayer();
    ObservableValue<Integer> nextTreasureProperty();
    OptionalInt getNextTreasure();
    ObservableList<Integer> foundTreasuresProperty();
    List<Integer> getFoundTreasures();
    void addPlayer();
    void addPlayer(UUID profileId);
    void addBot();
    void removePlayer();
}
