package labyrinth.viewmodel;

import java.util.HashMap;
import java.util.Map;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import labyrinth.model.*;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.Grid;

public class BaseMazeViewModel implements MazeViewModel {
    private final Game game;
    private final Grid<CellViewModel> cellViewModels;
    private TileViewModel extraTileViewModel;
    private final Map<MazeMove, SlotViewModel> slotViewModels = new HashMap<>();
    private final ObjectProperty<MazeMove> forbiddenMove = new SimpleObjectProperty<>();
    private final ObjectProperty<GameState> state;

    public BaseMazeViewModel(Game game, ObservableValue<GameState> gameState) {
        this.game = game;
        this.state = new SimpleObjectProperty<>(game.getState());

        // Grille de 7x7 par défaut
        this.cellViewModels = new ArrayGrid<>(7, 7);
        this.extraTileViewModel = null;

        // On ajoute les slots sur les lignes/colonnes impaires
        for (int i : new int[]{1, 3, 5}) {
            addSlot(new MazeMove(Direction.RIGHT, i));
            addSlot(new MazeMove(Direction.LEFT, i));
            addSlot(new MazeMove(Direction.DOWN, i));
            addSlot(new MazeMove(Direction.UP, i));
        }

        gameState.addListener((obs, oldVal, newVal) -> {
            state.set(newVal);
            if (game.getMaze() != null) {
                // Initialisation de la tuile sup si pas encore fait
                if (this.extraTileViewModel == null && game.getMaze().getExtraTile() != null) {
                    this.extraTileViewModel = new BaseTileViewModel(game.getMaze().getExtraTile());
                }

                // Rafraîchir les cellules quand on bouge
                if (newVal == GameState.PLAYER_MOVE || newVal == GameState.MAZE_MOVE) {
                    updateCells(gameState);
                }

                // Gestion du coup interdit
                if (game.getMaze().getForbiddenMove() != null) {
                    forbiddenMove.set(game.getMaze().getForbiddenMove());
                    for (SlotViewModel svm : slotViewModels.values()) {
                        ((BaseSlotViewModel) svm).updateForbidden(game.getMaze().getForbiddenMove());
                    }
                }
            }
        });

        // Init direct si déjà en cours
        if (game.getMaze() != null) {
            updateCells(gameState);
            if (game.getMaze().getExtraTile() != null) {
                this.extraTileViewModel = new BaseTileViewModel(game.getMaze().getExtraTile());
            }
            this.state.set(game.getState());
        }
    }

    private void updateCells(ObservableValue<GameState> gameState) {
        for (int row = 0; row < 7; ++row) {
            for (int col = 0; col < 7; ++col) {
                Tile tile = game.getMaze().getTiles().get(col, row);
                if (cellViewModels.get(row, col) == null) {
                    cellViewModels.set(row, col, new BaseCellViewModel(game, tile, gameState));
                } else {
                    ((BaseCellViewModel) cellViewModels.get(row, col)).updateTile(tile);
                }
            }
        }
    }

    private void addSlot(MazeMove move) {
        slotViewModels.put(move, new BaseSlotViewModel(game, move, this));
    }

    @Override
    public Grid<CellViewModel> getCellViewModels() {
        return cellViewModels;
    }

    @Override
    public TileViewModel getExtraTileViewModel() {
        return extraTileViewModel;
    }

    @Override
    public void rotateExtraTile(int nbTimes) {
        if (game.getMaze() != null && game.getState() == GameState.MAZE_MOVE) {
            game.rotateExtraTile(nbTimes);
        }
    }

    @Override
    public Map<MazeMove, SlotViewModel> getSlotViewModels() {
        return slotViewModels;
    }

    @Override
    public ObservableValue<GameState> stateProperty() {
        return state;
    }

    @Override
    public ObservableValue<MazeMove> forbiddenMoveProperty() {
        return forbiddenMove;
    }

    @Override
    public GameState getState() {
        return state.get();
    }

    @Override
    public MazeMove getForbiddenMove() {
        return forbiddenMove.get();
    }
}