package labyrinth.service.serialization;

import labyrinth.model.*;

import java.util.ArrayList;
import java.util.List;

public class TileDTO {
    private final Direction orientation;
    private final TileKind Kind;
    private final Content Content;
    private final List<Integer> players;

    //constructeur
    public TileDTO(Tile tile){
        this.orientation = tile.getOrientation();
        this.Kind = tile.getKind();

        // Contrainte respectée : le champ contient null à la place de None
        if (tile.getContent() instanceof None || tile.getContent() == null) {
            this.Content = null;
        } else {
            this.Content = tile.getContent();
        }
        //les id des joueurs
        this.players = new ArrayList<>();
        for (Player p : tile.getPlayers()) {
            this.players.add(p.getId());
        }
    }

    public TileKind getKind() {
        return Kind;
    }

    public Content getContent() {
        if(this.Content == null){
            return new None();
        }
        return Content;
    }

    public Direction getOrientation() {return orientation;}

    public List<Integer> getPlayers() {return players;}
}
