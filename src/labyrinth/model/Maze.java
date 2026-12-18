package labyrinth.model;

import labyrinth.util.collection.Grid;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.observable.ObservableValue;
import labyrinth.util.observable.SimpleObservableValue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import labyrinth.service.serialization.MazeDTO;
import labyrinth.service.serialization.TileDTO;

public class Maze {
    //attribut de classe
    private final Grid<SimpleObservableValue<Tile>> tiles; //grille du jeu (tuiles observables)
    private final SimpleObservableValue<Tile> extraTile; //tuile en dehors du plateau (observable)
    private final Set<Integer> fixedRows;//lignes et colones qu'on peut pas modifier(fixes)
    private final Set<Integer> fixedColumns;
    private final SimpleObservableValue<MazeMove> forbiddenMove;

    //constucteur
    public Maze(Grid<Tile> tiles, Tile extraTile, Set<Integer> fixedRows, Set<Integer> fixedColumns) {
        //verification
        if (tiles == null) throw new NullPointerException();
        if (extraTile == null) throw new NullPointerException();
        if (fixedRows == null) throw new NullPointerException();
        if (fixedColumns == null) throw new NullPointerException();

        for (int y = 0; y < tiles.getHeight(); y++) {
            for (int x = 0; x < tiles.getWidth(); x++) {
                if (tiles.get(x, y) == null) {
                    throw new NullPointerException();
                }
            }
        }

        Set<Tile> seen = new HashSet<>();
        for (int y = 0; y < tiles.getHeight(); y++) {
            for (int x = 0; x < tiles.getWidth(); x++) {
                Tile tile = tiles.get(x, y);
                if (!seen.add(tile)) { // add() retourne false si déjà présent
                    throw new IllegalArgumentException();
                }
            }
        }

        if (seen.contains(extraTile)) {
            throw new IllegalArgumentException();
        }

        Set<Integer> startingPositions = new HashSet<>();
        for (int y = 0; y < tiles.getHeight(); y++) {
            for (int x = 0; x < tiles.getWidth(); x++) {
                if (tiles.get(x, y).getContent() instanceof StartingPosition sp) {
                    if (!startingPositions.add(sp.id())) {
                        throw new IllegalArgumentException();
                    }
                }
            }
        }

        if (extraTile.getContent() instanceof StartingPosition sp) {
            if (!startingPositions.add(sp.id())) {
                throw new IllegalArgumentException();
            }
        }

        Set<Integer> treasures = new HashSet<>();
        for (int y = 0; y < tiles.getHeight(); y++) {
            for (int x = 0; x < tiles.getWidth(); x++) {
                if (tiles.get(x, y).getContent() instanceof Treasure t) {
                    if (!treasures.add(t.id())) {
                        throw new IllegalArgumentException();
                    }
                }
            }
        }

        if (extraTile.getContent() instanceof Treasure t) {
            if (!treasures.add(t.id())) {
                throw new IllegalArgumentException();
            }
        }

        // On convertit la grille de Tile en une grille de SimpleObservableValue<Tile>
        this.tiles = tiles.map(SimpleObservableValue::new);
        this.extraTile = new SimpleObservableValue<>(extraTile);
        this.fixedRows = fixedRows;
        this.fixedColumns = fixedColumns;
        this.forbiddenMove = new SimpleObservableValue<>(null);
    }

    public Grid<Tile> getTiles() {
        // On reconstruit systématiquement une Grid<Tile> à partir des valeurs observables
        return tiles.map(SimpleObservableValue::getValue);
    }

    public Grid<ObservableValue<Tile>> getObservableTiles() {
        // On renvoie une vue en lecture seule des valeurs observables
        return tiles.map(SimpleObservableValue::asReadOnly);
    }

    //retourne la position de tuile donnée
    public Position getPosition(Tile tile) {
        int height = tiles.getHeight(); //nb lignes
        int width = tiles.getWidth();   //nb colonnes
        //parcourir toutes la grille
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (tiles.get(x, y).getValue() == tile) {
                    return new Position(x, y);
                }
            }
        }
        //si elle trouve pas de tuile
        return null;
    }

    //getters
    public Set<Integer> getFixedRows() {return fixedRows;}
    public Set<Integer> getFixedColumns() {return fixedColumns;}
    
    public Tile getExtraTile() {return extraTile.getValue();}
    public ObservableValue<Tile> extraTileProperty() {
        return extraTile.asReadOnly();
    }
    
    //empecher de defaire le movement précedent
    public MazeMove getForbiddenMove(){return forbiddenMove.getValue();}
    public ObservableValue<MazeMove> forbiddenMoveProperty() {
        return forbiddenMove.asReadOnly();
    }


    //trouver la tuile d'un joueur
    public Tile getTile(Player player) {
        for (int y = 0; y < tiles.getHeight(); y++) {
            for (int x = 0; x < tiles.getWidth(); x++) {
                Tile tile = tiles.get(x, y).getValue();
                if (tile.getPlayers().contains(player)) {
                    return tile;
                }
            }
        }
        return null;
    }
    //la tuile de depart d'un joueur
    public Tile getStartingTile(Player player) {
        for (int y = 0; y < tiles.getHeight(); y++) {
            for (int x = 0; x < tiles.getWidth(); x++) {
                Tile tile = tiles.get(x, y).getValue();
                if (tile.getContent() instanceof StartingPosition sp && sp.id() == player.getId()) {
                    return tile;
                }
            }
        }
        return null;
    }

    //pusser une ligne ou colonne du labyrith(passer une direction et index)
    public void move(MazeMove move){
        int width = tiles.getWidth();
        int height = tiles.getHeight();
        Direction d = move.direction();
        int index = move.index();

        //le deplacement
        Tile newExtra;
        if(d==Direction.RIGHT){ //pousser a droite
            newExtra= tiles.get(width-1,index).getValue();
            for (int x = width-1; x>0; x--){
                tiles.get(x, index).setValue(tiles.get(x-1, index).getValue());
            }
            tiles.get(0, index).setValue(extraTile.getValue());
        }else if (d== Direction.LEFT){ //pousser a gauche
            newExtra = tiles.get(0,index).getValue();
            for (int x = 0; x< width-1 ;x++){
                tiles.get(x, index).setValue(tiles.get(x+1,index).getValue());
            }
            tiles.get(width-1,index).setValue(extraTile.getValue());
        }else if (d == Direction.DOWN){ //pousser vers le bas
            newExtra = tiles.get(index,height-1).getValue();
            for (int y = height-1; y> 0 ;y--){
                tiles.get(index, y).setValue(tiles.get(index, y-1).getValue());
            }
            tiles.get(index,0).setValue(extraTile.getValue());
        }else { //vers le haut
            newExtra = tiles.get(index, 0).getValue();
            for (int y = 0; y < height - 1; y++) {
                tiles.get(index, y).setValue(tiles.get(index, y + 1).getValue());
            }
            tiles.get(index, height - 1).setValue(extraTile.getValue());
        }
        extraTile.setValue(newExtra); //la tuile qui sort de la ligne ou colone

        // Règle du Labyrinthe : les joueurs sur la tuile éjectée sont déplacés sur la nouvelle tuile entrante
        if (!newExtra.getPlayers().isEmpty()) {
            List<Player> playersOnEjected = new ArrayList<>(newExtra.getPlayers());
            Tile enteredTile = extraTile.getValue(); // L'ancienne extraTile qui vient d'entrer
            for (Player p : playersOnEjected) {
                newExtra.removePlayer(p);
                enteredTile.addPlayer(p);
            }
        }

        forbiddenMove.setValue(move.getOpposite());
    }

    public static Maze from(MazeDTO dto, List<Player> players) {
        int w = dto.getTiles().getWidth();
        int h = dto.getTiles().getHeight();
        Grid<Tile> tiles = new ArrayGrid<>(w, h);
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                tiles.set(x, y, Tile.from(dto.getTiles().get(x, y), players));
            }
        }
        Tile extra = Tile.from(dto.getExtraTile(), players);
        Maze res = new Maze(tiles, extra, new java.util.HashSet<>(dto.getFixRows()), new java.util.HashSet<>(dto.getFixColumns()));
        res.forbiddenMove.setValue(dto.getForbiddenMove());
        return res;
    }

}
/*
grid du labyrinth
[Tile] [Tile] [Tile]
[Tile] [Tile] [Tile]
[Tile] [Tile] [Tile]
 */


