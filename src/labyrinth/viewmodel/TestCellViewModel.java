package labyrinth.viewmodel;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ObservableValue;

public class TestCellViewModel implements CellViewModel {
    private final TestTileViewModel tileViewModel = new TestTileViewModel();
    private final BooleanProperty active = new SimpleBooleanProperty(false);

    public TestCellViewModel(labyrinth.util.collection.Position position, ObservableValue<labyrinth.model.GameState> gameState) {
        active.bind(gameState.map(s -> s == labyrinth.model.GameState.PLAYER_MOVE));
    }

    @Override public TestTileViewModel getTileViewModel() { return tileViewModel; }
    @Override public ObservableValue<Boolean> activeProperty() { return active; }
    @Override public void movePlayer() { System.out.println("Déplacement du pion."); }
    @Override public boolean isActive() { return active.get(); }
}
