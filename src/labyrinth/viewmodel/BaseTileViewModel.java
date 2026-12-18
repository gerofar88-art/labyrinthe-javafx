package labyrinth.viewmodel;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import labyrinth.model.*;

public class BaseTileViewModel implements TileViewModel {

    private final SimpleObjectProperty<TileKind> kind;
    private final SimpleObjectProperty<Direction> direction;
    private final SimpleObjectProperty<Integer> startingPosition;
    private final SimpleObjectProperty<Integer> treasure;
    private final SimpleObjectProperty<List<Integer>> playersId;
    private final SimpleObjectProperty<Integer> currentPlayerId;
    private final ObservableList<Integer> observablePlayers = FXCollections.observableArrayList();
    private Tile tile;

    public BaseTileViewModel(Tile tile) {
        this.tile = tile;
        this.kind = new SimpleObjectProperty<>(tile.getKind());
        this.direction = new SimpleObjectProperty<>(tile.getOrientation());

        // Refresh auto
        tile.orientationProperty().addListener(o -> direction.setValue(this.tile.getOrientation()));

        // position de départ
        if (tile.getContent() instanceof StartingPosition sp) {
            this.startingPosition = new SimpleObjectProperty<>(sp.id());
        } else {
            this.startingPosition = new SimpleObjectProperty<>(-1);
        }

        // trésor
        if (tile.getContent() instanceof Treasure t) {
            this.treasure = new SimpleObjectProperty<>(t.id());
        } else {
            this.treasure = new SimpleObjectProperty<>(-1);
        }

        // joueurs
        this.playersId = new SimpleObjectProperty<>(new ArrayList<>());
        this.currentPlayerId = new SimpleObjectProperty<>(-1);

        updatePlayers();
        tile.playersProperty().addListener(o -> updatePlayers());
    }

    public void updateTile(Tile newTile) {
        this.tile = newTile;
        this.kind.setValue(newTile.getKind());
        this.direction.setValue(newTile.getOrientation());

        if (newTile.getContent() instanceof StartingPosition sp) {
            this.startingPosition.setValue(sp.id());
        } else {
            this.startingPosition.setValue(-1);
        }

        if (newTile.getContent() instanceof Treasure t) {
            this.treasure.setValue(t.id());
        } else {
            this.treasure.setValue(-1);
        }

        newTile.orientationProperty().addListener(o -> direction.setValue(this.tile.getOrientation()));
        newTile.playersProperty().addListener(o -> updatePlayers());
        updatePlayers();
    }

    private void updatePlayers() {
        List<Integer> ids = new ArrayList<>();
        for (Player p : tile.getPlayers()) {
            ids.add(p.getId());
        }
        playersId.setValue(ids);
        observablePlayers.setAll(ids);
    }

    @Override
    public ObservableValue<TileKind> kindProperty() {
        return kind;
    }

    @Override
    public TileKind getKind() {
        return kind.getValue();
    }

    @Override
    public ObservableValue<Direction> directionProperty() {
        return direction;
    }

    @Override
    public Direction getDirection() {
        return direction.getValue();
    }

    @Override
    public ObservableValue<Integer> startingPositionProperty() {
        return startingPosition;
    }

    @Override
    public OptionalInt getStartingPosition() {
        int v = startingPosition.getValue();
        return v == -1 ? OptionalInt.empty() : OptionalInt.of(v);
    }

    @Override
    public ObservableValue<Integer> treasureProperty() {
        return (ObservableValue<Integer>) (Object) treasure;
    }

    @Override
    public OptionalInt getTreasure() {
        int v = (Integer) treasure.getValue();
        return v == -1 ? OptionalInt.empty() : OptionalInt.of(v);
    }

    @Override
    public ObservableList<Integer> playersProperty() {
        return observablePlayers;
    }

    @Override
    public List<Integer> getPlayers() {
        return playersId.getValue();
    }

    @Override
    public ObservableValue<Integer> currentPlayerProperty() {
        return currentPlayerId;
    }

    @Override
    public int getCurrentPlayer() {
        return currentPlayerId.getValue();
    }

    public void rotate(int nbTimes) {
        tile.rotate(nbTimes);
        direction.setValue(tile.getOrientation());
    }
}