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
import labyrinth.model.Tile;
import labyrinth.util.collection.Position;

public class BaseCellViewModel implements CellViewModel {
    private final Game game;
    private final Tile tile;
    private final TileViewModel tileViewModel ;
    private final BooleanProperty active = new SimpleBooleanProperty(false);

    public BaseCellViewModel(Game game,Tile tile,ObservableValue<GameState> gameState){
        this.game= game;
        this.tile = tile;
        this.tileViewModel = new BaseTileViewModel(tile);

        //si PLAYER_MOVE
        active.bind(gameState.map(s-> s== GameState.PLAYER_MOVE));
    }

    public void updateTile(Tile newTile) {
        ((BaseTileViewModel)tileViewModel).updateTile(newTile);
    }

    @Override
    public TileViewModel getTileViewModel() {
        return tileViewModel;
    }
    @Override
    public ObservableValue<Boolean> activeProperty() {
        return active;
    }
    @Override
    public void movePlayer() {
        game.movePlayer(tile);
        System.out.println("Déplacement du pion.");
    }
    @Override
    public boolean isActive() {
        return active.get();
    }
}
//
