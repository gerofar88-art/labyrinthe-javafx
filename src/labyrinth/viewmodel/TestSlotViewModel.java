package labyrinth.viewmodel;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import labyrinth.model.GameState;
import labyrinth.model.MazeMove;

public class TestSlotViewModel implements SlotViewModel {
    private final MazeMove move;
    private final BooleanProperty active = new SimpleBooleanProperty(false);
    private final BooleanProperty forbidden = new SimpleBooleanProperty(false);
    private final BooleanProperty magnetized = new SimpleBooleanProperty(false);
    private final TestMazeViewModel mazeViewModel;

    public TestSlotViewModel(MazeMove move, TestMazeViewModel mazeViewModel) {
        this.move = move;
        this.mazeViewModel = mazeViewModel;
    }

    @Override public MazeMove getMazeMove() { return move; }
    @Override public TileViewModel getExtraTileViewModel() { return mazeViewModel.getExtraTileViewModel(); }
    @Override public ObservableValue<Boolean> activeProperty() { return active; }
    @Override public ObservableValue<Boolean> forbiddenProperty() { return forbidden; }
    @Override public ObservableValue<Boolean> magnetizedProperty() { return magnetized; }
    @Override public boolean isActive() { return active.get(); }
    @Override public boolean isForbidden() { return forbidden.get(); }
    @Override public boolean isMagnetized() { return magnetized.get(); }

    @Override public void magnetize() {
        if (!forbidden.get() && mazeViewModel.stateProperty().getValue() == GameState.MAZE_MOVE) {
            magnetized.set(true);
            active.set(true);
        }
    }

    @Override public void demagnetize() {
        magnetized.set(false);
        active.set(false);
    }

    @Override public void moveMaze() {
        mazeViewModel.setForbiddenMove(move.getOpposite());
    }

    public void updateForbidden(MazeMove forbiddenMove) {
        boolean isForbidden = forbiddenMove != null && forbiddenMove.equals(move);
        this.forbidden.set(isForbidden);
        if (isForbidden) demagnetize();
    }
}
