package labyrinth.model;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.Grid;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.Collections;

public class MazeBuilder {
    private final int width;
    private final int height;
    private final Grid<Tile> tiles;
    private final Set<Tile> freeTiles;
    private final Set<Integer> fixedRows;
    private final Set<Integer> fixedColumns;

    public MazeBuilder(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new ArrayGrid<>(width, height);
        this.freeTiles = new HashSet<>();
        this.fixedRows = new HashSet<>();
        this.fixedColumns = new HashSet<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles.set(x, y, null);
            }
        }
    }

    public MazeBuilder addFixedTile(int row, int col, Tile tile) {
        if (row < 0 || row >= height || col < 0 || col >= width) {
            throw new IllegalArgumentException("Position hors limites: (" + row + "," + col + ")");
        }

        tiles.set(col, row, tile);  // x=col, y=row
        fixedRows.add(row);
        fixedColumns.add(col);
        return this;
    }

    public MazeBuilder addFreeTile(Tile tile) {
        freeTiles.add(tile);
        return this;
    }

    public Maze build() {
        Random random = new Random();

        // 1. on mélange les tuiles qui bougent
        List<Tile> shuffledFreeTiles = new ArrayList<>(freeTiles);
        Collections.shuffle(shuffledFreeTiles, random);

        // 2. on tourne chaque tuile n'importe comment pour que ça change à chaque fois
        List<Tile> randomizedTiles = new ArrayList<>();
        for (Tile tile : shuffledFreeTiles) {
            Direction[] directions = Direction.values();
            Direction randomOrientation = directions[random.nextInt(directions.length)];

            Tile randomizedTile = new Tile(
                    tile.getKind(),
                    tile.getContent(),
                    randomOrientation
            );
            randomizedTiles.add(randomizedTile);
        }

        Grid<Tile> finalGrid = new ArrayGrid<>(width, height);

        // on remet les tuiles qui bougent pas aux bons endroits
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                finalGrid.set(x, y, tiles.get(x, y));
            }
        }

        // 3. on remplit les trous avec les tuiles mélangées
        int tileIndex = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (finalGrid.get(x, y) == null && tileIndex < randomizedTiles.size()) {
                    finalGrid.set(x, y, randomizedTiles.get(tileIndex));
                    tileIndex++;
                }
            }
        }

        // 4. la tuile qui reste, c'est celle pour le joueur (la tuile en plus)
        Tile extraTile;
        if (tileIndex < randomizedTiles.size()) {
            extraTile = randomizedTiles.get(tileIndex);
        } else {
            // au cas où, on met une tuile couloir par défaut
            extraTile = new Tile(TileKind.CORRIDOR, new None(), Direction.values()[random.nextInt(4)]);
        }

        return new Maze(finalGrid, extraTile, fixedRows, fixedColumns);
    }

    public static Maze buildStandardMaze() {
        MazeBuilder builder = new MazeBuilder(7, 7);

        // on crée les 24 trésors (pour les mélanger après)
        List<Treasure> treasures = new ArrayList<>();
        for (int i = 0; i < 24; i++) {
            treasures.add(new Treasure(i));
        }
        Collections.shuffle(treasures);

        int treasureIndex = 0;

        // LES TUILES QUI BOUGENT PAS (16 tuiles)
        // les 4 coins pour les joueurs
        builder.addFixedTile(0, 0, new Tile(TileKind.ELBOW, new StartingPosition(0), Direction.RIGHT));
        builder.addFixedTile(0, 6, new Tile(TileKind.ELBOW, new StartingPosition(1), Direction.DOWN));
        builder.addFixedTile(6, 6, new Tile(TileKind.ELBOW, new StartingPosition(2), Direction.LEFT));
        builder.addFixedTile(6, 0, new Tile(TileKind.ELBOW, new StartingPosition(3), Direction.UP));

        // les autres tuiles fixes avec des trésors (comme sur le dessin du TP)
        // Ligne 0
        builder.addFixedTile(0, 2, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.RIGHT));
        builder.addFixedTile(0, 4, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.RIGHT));
        // Ligne 2
        builder.addFixedTile(2, 0, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.DOWN));
        builder.addFixedTile(2, 2, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.DOWN));
        builder.addFixedTile(2, 4, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.RIGHT));
        builder.addFixedTile(2, 6, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.UP));
        // Ligne 4
        builder.addFixedTile(4, 0, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.DOWN));
        builder.addFixedTile(4, 2, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.LEFT));
        builder.addFixedTile(4, 4, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.UP));
        builder.addFixedTile(4, 6, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.UP));
        // Ligne 6
        builder.addFixedTile(6, 2, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.LEFT));
        builder.addFixedTile(6, 4, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.LEFT));

        // LES TUILES QUI VONT BOUGER (34 tuiles)
        // des couloirs tout simples
        for (int i = 0; i < 13; i++) {
            builder.addFreeTile(new Tile(TileKind.CORRIDOR, new None()));
        }
        // des coudes (quelques uns avec trésors)
        for (int i = 0; i < 15; i++) {
            Content content = (i < 6) ? treasures.get(treasureIndex++) : new None();
            builder.addFreeTile(new Tile(TileKind.ELBOW, content));
        }
        // et des intersections en T avec des trésors
        for (int i = 0; i < 6; i++) {
            builder.addFreeTile(new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++)));
        }

        return builder.build();
    }

    public static Maze buildDemoMaze() {
        MazeBuilder builder = new MazeBuilder(4, 4);

        // 2 trésors pour la démo
        List<Treasure> treasures = List.of(new Treasure(0), new Treasure(1));
        int treasureIndex = 0;

        // TUILES FIXES (quelques unes pour la démo)
        // 2 coins avec positions de départ
        builder.addFixedTile(0, 0, new Tile(TileKind.ELBOW, new StartingPosition(0), Direction.RIGHT));
        builder.addFixedTile(3, 3, new Tile(TileKind.ELBOW, new StartingPosition(1), Direction.LEFT));

        // 2 T-cross avec trésors
        builder.addFixedTile(0, 2, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.RIGHT));
        builder.addFixedTile(3, 1, new Tile(TileKind.T_CROSS, treasures.get(treasureIndex++), Direction.LEFT));

        // TUILES LIBRES (pour remplir le reste de la grille de 4x4, soit 12 emplacements + 1 extra = 13 tuiles)
        // On a déjà placé 4 tuiles fixes. Il reste 12 emplacements dans la grille + 1 tuile supplémentaire = 13 tuiles libres à ajouter.
        for (int i = 0; i < 5; i++) {
            builder.addFreeTile(new Tile(TileKind.CORRIDOR, new None()));
        }
        for (int i = 0; i < 5; i++) {
            builder.addFreeTile(new Tile(TileKind.ELBOW, new None()));
        }
        for (int i = 0; i < 3; i++) {
            builder.addFreeTile(new Tile(TileKind.T_CROSS, new None()));
        }

        return builder.build();
    }
}