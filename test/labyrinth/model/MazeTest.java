package labyrinth.model;

import org.junit.jupiter.api.Test;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.Grid;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MazeTest {

    @Test
    public void testGetPosition() {
        Grid<Tile> grid = new ArrayGrid<>(3, 3);
        Tile target = new Tile(TileKind.T_CROSS, new Treasure(1));
        Tile extra = new Tile(TileKind.ELBOW, new StartingPosition(0));

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid.set(col, row, new Tile(TileKind.CORRIDOR));
            }
        }
        grid.set(1, 2, target); // Place la tuile cible à x=1, y=2

        Maze maze = new Maze(grid,
                extra,
                Set.of(),
                Set.of());

        Position pos = maze.getPosition(target);
        assertEquals(new Position(1, 2), pos);
    }

    @Test
    public void testGetPositionNotFound() {
        Grid<Tile> grid = new ArrayGrid<>(2, 2);
        Tile extra = new Tile(TileKind.ELBOW, new StartingPosition(0));

        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                grid.set(col, row, new Tile(TileKind.CORRIDOR));
            }
        }

        Maze maze = new Maze(grid,
                extra,
                Set.of(),
                Set.of());

        Tile notInGrid = new Tile(TileKind.T_CROSS, new Treasure(99));
        assertNull(maze.getPosition(notInGrid));
    }

    @Test
    public void testFixedRowsAndColumns() {
        Grid<Tile> grid = new ArrayGrid<>(4, 4);
        Tile extra = new Tile(TileKind.ELBOW, new StartingPosition(0));

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                grid.set(col, row, new Tile(TileKind.CORRIDOR));
            }
        }

        Maze maze = new Maze(grid,
                extra,
                Set.of(0, 3),
                Set.of(1, 2));

        assertEquals(Set.of(0, 3), maze.getFixedRows());
        assertEquals(Set.of(1, 2), maze.getFixedColumns());
    }

    @Test
    public void testValidations() {
        Grid<Tile> grid = new ArrayGrid<>(2, 2);
        Tile t1 = new Tile(TileKind.CORRIDOR);
        Tile t2 = new Tile(TileKind.CORRIDOR);
        Tile t3 = new Tile(TileKind.CORRIDOR);
        Tile t4 = new Tile(TileKind.ELBOW, new StartingPosition(0));
        Tile extra = new Tile(TileKind.ELBOW, new Treasure(1));

        grid.set(0, 0, t1);
        grid.set(1, 0, t2);
        grid.set(0, 1, t3);
        grid.set(1, 1, t4);

        // Devrait passer
        new Maze(grid, extra, Set.of(), Set.of());

        // Null param
        assertThrows(NullPointerException.class, () -> new Maze(null, extra, Set.of(), Set.of()));

        // Null tile in grid
        grid.set(0, 0, null);
        assertThrows(NullPointerException.class, () -> new Maze(grid, extra, Set.of(), Set.of()));
        grid.set(0, 0, t1);

        // Duplicate tile
        grid.set(0, 0, t2);
        assertThrows(IllegalArgumentException.class, () -> new Maze(grid, extra, Set.of(), Set.of()));
        grid.set(0, 0, t1);

        // Extra tile in grid
        assertThrows(IllegalArgumentException.class, () -> new Maze(grid, t1, Set.of(), Set.of()));

        // Duplicate starting position
        grid.set(0, 0, new Tile(TileKind.ELBOW, new StartingPosition(0)));
        assertThrows(IllegalArgumentException.class, () -> new Maze(grid, extra, Set.of(), Set.of()));
        grid.set(0, 0, t1);

        // Duplicate treasure (one in grid, one extra)
        Tile extraWithDuplicateTreasure = new Tile(TileKind.ELBOW, new Treasure(1));
        grid.set(0, 0, new Tile(TileKind.ELBOW, new Treasure(1)));
        assertThrows(IllegalArgumentException.class, () -> new Maze(grid, extraWithDuplicateTreasure, Set.of(), Set.of()));
    }
}