package labyrinth.model;
import labyrinth.service.serialization.PlayerDTO;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Player {
    private final int id;
    private final UUID userId;
    private final Deck deck;
    private final boolean isBot;

    public Player(int id) {
        this(id, null, false);
    }

    public Player(int id, boolean isBot) {
        this(id, null, isBot);
    }

    public Player(int id, UUID userId) {
        this(id, userId, false);
    }

    public Player(int id, UUID userId, boolean isBot) {
        this.id = id;
        this.userId = userId;
        this.isBot = isBot;
        this.deck = new Deck();
    }

    public int getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public boolean isBot() {
        return isBot;
    }

    public Deck getDeck() {
        return deck;
    }

    @Override
    public String toString() {
        return "P" + id;
    }

    public void updateFrom(PlayerDTO dto) {
        deck.updateFrom(dto.getDeck());
    }
}
//recuperartion du projet