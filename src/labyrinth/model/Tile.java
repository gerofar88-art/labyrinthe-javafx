package labyrinth.model;

import labyrinth.util.observable.*;
import labyrinth.util.observable.ObservableValue;
import labyrinth.service.serialization.TileDTO;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

public class Tile {
    //attributs
    private final TileKind kind;
    private final Content content;
    private final SimpleObservableValue<Direction> orientation;
    private final SimpleObservableList<Player> players;

    //les constructeurs
    //avec kind et les autres par defuat
    public Tile(TileKind kind) {
        this(kind, new None(), Direction.UP);
    }
    public Tile(TileKind kind, Content content) {
        this(kind, content, Direction.UP);
    }
    public Tile(TileKind kind, Content content, Direction orientation) {
        this.kind = kind;
        this.content = content;
        this.orientation = new SimpleObservableValue<>(orientation);
        this.players = new SimpleObservableList<>();
    }

    //getters,
    public TileKind getKind() {
        return kind;
    }
    public Content getContent() {
        return content;
    }
    public Direction getOrientation() {return orientation.getValue();}
    public ObservableValue<Direction> orientationProperty() {
        return orientation.asReadOnly();
    }
    public Set<Direction> getExits() { //retourn les directions ouvertes de la tuile
        //HashSet pour eviter les redoundence
        Set<Direction> resultat = new HashSet<>();
        for (Direction direction: kind.getExits()){
            Direction ouverts = direction.getRotated(getOrientation().ordinal());
            resultat.add(ouverts);
        }
        return resultat;

    }
    public List<Player> getPlayers() {return players;}
    public ObservableList<Player> playersProperty() {
        return players.asReadOnly();
    }

    //tourne la tuile suplementaire avant l'insérer
    public void rotate(int nbTimes){
        for (int i =0; i<nbTimes ;i++){
            orientation.setValue(orientation.getValue().getRotated(1));
        }

    }

    //ajoute le joueur spécifié à la tuile courante
    void addPlayer(Player player) {
            players.add(player);
    }
    //retire le joeur spécifié de la tuile courante.
    public void removePlayer(Player player) {
        players.remove(player);
    }

    public static Tile from(TileDTO dto, List<Player> players) {
        Tile t = new Tile(dto.getKind(), dto.getContent(), dto.getOrientation());
        for (int id : dto.getPlayers()) {
            for (Player p : players) {
                if (p.getId() == id) {
                    t.addPlayer(p);
                    break;
                }
            }
        }
        return t;
    }

}
//

