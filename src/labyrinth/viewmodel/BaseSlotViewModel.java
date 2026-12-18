//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package labyrinth.viewmodel;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ObservableValue;
import labyrinth.model.Game;
import labyrinth.model.GameState;
import labyrinth.model.MazeMove;

public class BaseSlotViewModel implements SlotViewModel {
    private final Game game;
    private final MazeMove move;
    private final BooleanProperty active = new SimpleBooleanProperty(false);
    private final BooleanProperty forbidden = new SimpleBooleanProperty(false);
    private final BooleanProperty magnetized = new SimpleBooleanProperty(false);
    private final MazeViewModel mazeViewModel;

    public BaseSlotViewModel(Game game,MazeMove move, MazeViewModel mazeViewModel) {
        this.game = game;
        this.move = move;
        this.mazeViewModel = mazeViewModel;
    }
    @Override
    public MazeMove getMazeMove() {
        return move;
    }
    @Override
    public TileViewModel getExtraTileViewModel() {
        return mazeViewModel.getExtraTileViewModel();
    }
    @Override
    public ObservableValue<Boolean> activeProperty() {
        return active;
    }
    @Override
    public ObservableValue<Boolean> forbiddenProperty() {
        return forbidden;
    }
    @Override
    public ObservableValue<Boolean> magnetizedProperty() {return magnetized;}
    @Override
    public boolean isActive() {
        return active.get();
    }
    @Override
    public boolean isForbidden() {
        return forbidden.get();
    }
    @Override
    public boolean isMagnetized() {
        return magnetized.get();
    }
    @Override
    public void magnetize() {
        if (!forbidden.get() && game.getState()== GameState.MAZE_MOVE) {
            magnetized.set(true);
            active.set(true);
        }

    }
    @Override
    public void demagnetize() {
        magnetized.set(false);
        active.set(false);
    }
    @Override
    public void moveMaze() {
        game.moveMaze(move);
        MazeMove forbidden = game.getMaze().getForbiddenMove();
        for (SlotViewModel svm : mazeViewModel.getSlotViewModels().values()) {
            ((BaseSlotViewModel) svm).updateForbidden(forbidden);
        }
    }

    public void updateForbidden(MazeMove forbiddenMove) {
        boolean isForbidden = forbiddenMove != null && forbiddenMove.equals(this.move);
        forbidden.set(isForbidden);
        if (isForbidden) {
            demagnetize();
        }

    }
}
//