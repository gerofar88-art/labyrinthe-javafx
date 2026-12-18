package labyrinth.service.serialization;


import labyrinth.model.Game;
import labyrinth.model.GameState;
import labyrinth.model.Player;
import labyrinth.model.Slot;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GameDTO {
    private final UUID id;
    private final GameState state;
    private final int currentPlayer;
    private final MazeDTO maze;
    private final List<PlayerDTO> players;

    //constructeur
    public GameDTO(Game game) {
        this.id = game.getId();
        this.state = game.getState();
        //le joueur courrant si aucun joueur on met -1;
        this.currentPlayer = game.getCurrentPlayer() != null ? game.getCurrentPlayer().getId():-1;
        this.maze = game.getMaze() != null ? new MazeDTO(game.getMaze()) : null;

        this.players = new ArrayList<>(4);
        // Les joueurs apparaissent directement dans GameDTO. Ils sont représentés par une List<PlayerDTO de taille 4 (avec la valeur null si le joueur n’est pas présent)
        for (int i = 0; i < 4; i++) {
            Slot slot = game.getSlot(i);
            if (slot != null && slot.getPlayer() != null) {
                this.players.add(new PlayerDTO(slot.getPlayer()));
            } else {
                this.players.add(null);
            }
        }

    }
    //methodes
    public UUID getId() {
        return id;
    }

    public GameState getState(){
        return state;
    }

    public int getCurrentPlayerIndex(){
        return currentPlayer;
    }

    public MazeDTO getMaze() {return maze;}

    public List<PlayerDTO> getPlayers() {return players;}
}
