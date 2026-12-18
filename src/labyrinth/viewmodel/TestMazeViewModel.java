package labyrinth.viewmodel;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import labyrinth.model.GameState;
import labyrinth.model.MazeMove;
import labyrinth.model.Direction;
import labyrinth.model.TileKind;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.Grid;
import labyrinth.util.collection.Position;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class TestMazeViewModel implements MazeViewModel {
    private final Grid<CellViewModel> cellViewModels;
    private final TestTileViewModel extraTileViewModel = new TestTileViewModel();
    private final Map<MazeMove, SlotViewModel> slotViewModels = new HashMap<>();
    private final ObjectProperty<MazeMove> forbiddenMove = new SimpleObjectProperty<>();
    private final ObjectProperty<GameState> state = new SimpleObjectProperty<>(GameState.SETUP);

    public TestMazeViewModel() {
        cellViewModels = new ArrayGrid<>(7, 7);
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                cellViewModels.set(row, col, new TestCellViewModel(new Position(row, col), state));
            }
        }
        for (int i : new int[]{1, 3, 5}) {
            addSlot(new MazeMove(Direction.RIGHT, i));
            addSlot(new MazeMove(Direction.LEFT, i));
            addSlot(new MazeMove(Direction.DOWN, i));
            addSlot(new MazeMove(Direction.UP, i));
        }
    }

    private void addSlot(MazeMove move) {
        slotViewModels.put(move, new TestSlotViewModel(move, this));
    }

    @Override public Grid<CellViewModel> getCellViewModels() { return cellViewModels; }
    @Override public TileViewModel getExtraTileViewModel() { return extraTileViewModel; }
    @Override public void rotateExtraTile(int nbTimes) { extraTileViewModel.rotate(nbTimes); }
    @Override public Map<MazeMove, SlotViewModel> getSlotViewModels() { return slotViewModels; }
    @Override public ObservableValue<GameState> stateProperty() { return state; }
    @Override public ObservableValue<MazeMove> forbiddenMoveProperty() { return forbiddenMove; }
    @Override public GameState getState() { return state.get(); }
    @Override public MazeMove getForbiddenMove() { return forbiddenMove.get(); }

    public void setState(GameState newState) {
        state.set(newState);
    }

    public void setForbiddenMove(MazeMove move) {
        forbiddenMove.set(move);
        for (SlotViewModel svm : slotViewModels.values()) {
            ((TestSlotViewModel) svm).updateForbidden(move);
        }
    }

    public void randomize() {
        Random random = new Random();
        TileKind[] kinds = TileKind.values();
        Direction[] directions = Direction.values();
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                TestCellViewModel cell = (TestCellViewModel) cellViewModels.get(row, col);
                cell.getTileViewModel().setKind(kinds[random.nextInt(kinds.length)]);
                cell.getTileViewModel().setDirection(directions[random.nextInt(directions.length)]);
            }
        }
    }

    public void rotateAll(int nbTimes) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                TestCellViewModel cell = (TestCellViewModel) cellViewModels.get(row, col);
                cell.getTileViewModel().rotate(nbTimes);
            }
        }
    }
}
