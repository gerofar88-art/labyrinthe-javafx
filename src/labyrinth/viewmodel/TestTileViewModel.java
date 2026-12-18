package labyrinth.viewmodel;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import labyrinth.model.Direction;
import labyrinth.model.TileKind;
import java.util.List;
import java.util.OptionalInt;

public class TestTileViewModel implements TileViewModel {
    private final ObjectProperty<TileKind> kindProperty = new SimpleObjectProperty<>(TileKind.CORRIDOR);
    private final ObjectProperty<Direction> directionProperty = new SimpleObjectProperty<>(Direction.UP);
    private final IntegerProperty startingPosition = new SimpleIntegerProperty(-1);
    private final ObjectProperty<Integer> treasure = new SimpleObjectProperty<>(null);
    private final ObservableList<Integer> players = FXCollections.observableArrayList();
    private final IntegerProperty currentPlayer = new SimpleIntegerProperty(-1);

    @Override public ObservableValue<TileKind> kindProperty() { return kindProperty; }
    @Override public ObservableValue<Direction> directionProperty() { return directionProperty; }
    @Override public ObservableValue<Integer> startingPositionProperty() { return startingPosition.asObject(); }
    @Override public ObservableValue<Integer> treasureProperty() { return treasure; }
    @Override public ObservableList<Integer> playersProperty() { return players; }
    @Override public ObservableValue<Integer> currentPlayerProperty() { return currentPlayer.asObject(); }

    @Override public TileKind getKind() { return kindProperty.get(); }
    @Override public Direction getDirection() { return directionProperty.get(); }
    @Override public OptionalInt getStartingPosition() { 
        return startingPosition.get() == -1 ? OptionalInt.empty() : OptionalInt.of(startingPosition.get()); 
    }
    @Override public OptionalInt getTreasure() { 
        return treasure.get() == null ? OptionalInt.empty() : OptionalInt.of(treasure.get()); 
    }
    @Override public List<Integer> getPlayers() { return players; }
    @Override public int getCurrentPlayer() { return currentPlayer.get(); }

    public void setKind(TileKind kind) { kindProperty.set(kind); }
    public void setDirection(Direction direction) { directionProperty.set(direction); }
    public void rotate(int nbTimes) { setDirection(getDirection().getRotated(nbTimes)); }
    public void setStartingPosition(int id) { startingPosition.set(id); }
    public void setTreasure(Integer id) { treasure.set(id); }
    public void addPlayer(int id) { players.add(id); }
    public void removePlayer(int id) { players.remove(Integer.valueOf(id)); }
    public void setCurrentPlayer(int id) { currentPlayer.set(id); }
}
