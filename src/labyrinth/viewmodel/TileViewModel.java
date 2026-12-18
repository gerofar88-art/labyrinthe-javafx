//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import labyrinth.model.Direction;
import labyrinth.model.TileKind;

public interface TileViewModel {
    ObservableValue<TileKind> kindProperty();
    TileKind getKind();

    ObservableValue<Direction> directionProperty();
    Direction getDirection();

    ObservableValue<Integer> startingPositionProperty();
    OptionalInt getStartingPosition();

    ObservableValue<Integer> treasureProperty();
    OptionalInt getTreasure();

    ObservableList<Integer> playersProperty();
    List<Integer> getPlayers();

    ObservableValue<Integer> currentPlayerProperty();
    int getCurrentPlayer();

}
//
