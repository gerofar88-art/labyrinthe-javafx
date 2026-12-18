package labyrinth.model;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;

public enum TileKind {
    //3 types de tuiles chaque type a de direction d'ouverture
    //pas besoin de les définir toutes car y a la rolation
    CORRIDOR(Direction.UP, Direction.DOWN),
    ELBOW(Direction.UP, Direction.RIGHT),
    T_CROSS(Direction.UP, Direction.RIGHT, Direction.DOWN);

    private final Set<Direction> exits;
    //constructeur ensemble de direction
    TileKind(Direction... exits) {
        this.exits = Set.of(exits);
    }
    //retourner les directions ouverts
    public Set<Direction> getExits() {
        return exits;
    }
}

/*
TileKind.CORRIDOR.getExits();
[UP, DOWN]
 */