package labyrinth.model;

import labyrinth.util.observable.ObservableValue;
import labyrinth.util.observable.SimpleObservableValue;

import java.util.UUID;

public class Slot {
    private final int index;
    private final Game game;
    private final SimpleObservableValue<Player> player;

    public Slot(Game game, int index) {
        this.game = game;
        this.index = index;
        this.player = new SimpleObservableValue<>(null); // initially closed as per requirements
    }

    public int getIndex() {
        return index;
    }

    public Player getPlayer() {
        return player.getValue();
    }

    public ObservableValue<Player> playerProperty() {
        return player.asReadOnly();
    }
    
    public Game getGame() {
        return game;
    }
    //ouvre le slot et ajoute joueur
    public void open(){
        open(null);
    }

    public void open(UUID userId) {
        open(userId, false);
    }

    public void open(boolean isBot) {
        open(null, isBot);
    }

    public void open(UUID userId, boolean isBot) {
        if(game.getState() != GameState.SETUP){throw new IllegalStateException();}
        if(player.getValue() != null){throw new IllegalStateException();}
        this.player.setValue(new Player(index, userId, isBot));
    }
    //linère l'emplacement courant
    public void close(){
        if(game.getState() != GameState.SETUP){throw new IllegalStateException();}
        if(player.getValue() == null){throw new IllegalStateException();}
        this.player.setValue(null);
    }
}