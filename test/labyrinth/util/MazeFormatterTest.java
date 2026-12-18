/*package labyrinth.util;

import labyrinth.model.*;
import labyrinth.util.collection.ArrayGrid;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

public class MazeFormatterTest {

    @Test
    public void testFormatTileCorridor() {
        Tile corridor = new Tile(TileKind.CORRIDOR);
        String result = MazeFormatter.formatTile(corridor);

        String[] lines = result.split("\n");
        assertEquals(5, lines.length);
        assertTrue(lines[0].contains("   "));
        assertTrue(lines[4].contains("   "));
    }

    @Test
    public void testFormatTileElbow() {
        Tile elbow = new Tile(TileKind.ELBOW, new Content.Treasure(0), Direction.RIGHT);
        String result = MazeFormatter.formatTile(elbow);
        assertTrue(result.contains(" A "));
    }

    @Test
    public void testFormatTileWithStartingPosition() {
        Tile startTile = new Tile(TileKind.T_CROSS, new Content.StartingPosition(3));
        String result = MazeFormatter.formatTile(startTile);
        assertTrue(result.contains(" 3 "));
    }

    @Test
    public void testFormatTileNoneContent() {
        Tile tile = new Tile(TileKind.CORRIDOR, new Content.None());
        String result = MazeFormatter.formatTile(tile);
        assertTrue(result.contains("   "));
    }

    @Test
    public void testFormatMaze1x2() {
        ArrayGrid<Tile> grid = new ArrayGrid<>(2, 1); // height=2, width=1
        grid.set(0, 0, new Tile(TileKind.CORRIDOR));
        grid.set(1, 0, new Tile(TileKind.ELBOW, new Content.Treasure(1))); // Trésor B

        System.err.println("Test 1x2: Création ArrayGrid<>(2, 1)");
        System.err.println("grid.getHeight() = " + grid.getHeight());
        System.err.println("grid.getWidth() = " + grid.getWidth());

        Maze maze = new Maze(grid,
                new Tile(TileKind.CORRIDOR),
                Set.of(),
                Set.of());

        String result = MazeFormatter.formatMaze(maze);
        assertNotNull(result);
    }

    @Test
    public void testFormatMazeSimple() {
        ArrayGrid<Tile> grid = new ArrayGrid<>(1, 1); // 1x1
        grid.set(0, 0, new Tile(TileKind.CORRIDOR, new Content.Treasure(0))); // A

        Maze maze = new Maze(grid,
                new Tile(TileKind.ELBOW),
                Set.of(),
                Set.of());

        String result = MazeFormatter.formatMaze(maze);
        assertNotNull(result);
        assertTrue(result.contains(" A "));

        // 1 tuile = 5 lignes
        String[] lines = result.split("\n");
        assertEquals(5, lines.length);
    }

    @Test
    public void testFormatMaze2x2Working() {
        // Créons une grille 2x2 qui marche
        // Si ArrayGrid(2,2) donne height=2, width=2
        ArrayGrid<Tile> grid = new ArrayGrid<>(2, 2);
        System.err.println("Test 2x2: ArrayGrid<>(2,2)");
        System.err.println("grid.getHeight() = " + grid.getHeight());
        System.err.println("grid.getWidth() = " + grid.getWidth());

        // Remplir les 4 cases (0,0), (0,1), (1,0), (1,1)
        grid.set(0, 0, new Tile(TileKind.CORRIDOR));
        grid.set(0, 1, new Tile(TileKind.ELBOW, new Content.Treasure(0))); // A
        grid.set(1, 0, new Tile(TileKind.T_CROSS, new Content.StartingPosition(1))); // 1
        grid.set(1, 1, new Tile(TileKind.CORRIDOR, new Content.None(), Direction.RIGHT));

        Maze maze = new Maze(grid,
                new Tile(TileKind.ELBOW),
                Set.of(0),
                Set.of(1));

        String result = MazeFormatter.formatMaze(maze);
        assertNotNull(result);

        // 2x2 tuiles = 10 lignes
        String[] lines = result.split("\n");
        assertEquals(10, lines.length);
    }

    @Test
    public void testFormatContentBoundaries() {
        Tile tile = new Tile(TileKind.CORRIDOR, new Content.Treasure(30));
        String result = MazeFormatter.formatTile(tile);
        assertTrue(result.contains(" ? "));
    }
}*/