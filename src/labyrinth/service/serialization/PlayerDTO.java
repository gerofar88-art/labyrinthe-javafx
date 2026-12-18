package labyrinth.service.serialization;

import labyrinth.model.Player;
import java.util.UUID;

public class PlayerDTO {
    private final int index;
    private final UUID userId;
    private final DeckDTO deck;
    private final boolean isBot;

    public PlayerDTO(Player player){
        this.index = player.getId();
        this.userId = player.getUserId();
        this.deck = new DeckDTO(player.getDeck());
        this.isBot = player.isBot();
    }

    public int getIndex(){
        return index;
    }

    public UUID getUserId() {
        return userId;
    }

    public DeckDTO getDeck(){
        return deck;
    }

    public boolean isBot() {
        return isBot;
    }
}
