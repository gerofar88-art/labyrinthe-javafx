package labyrinth.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

public class TileTest {

    @Test
    public void testTileConstructor() {
        // Test des différents constructeurs
        Tile tile1 = new Tile(TileKind.CORRIDOR);
        assertEquals(TileKind.CORRIDOR, tile1.getKind());
        assertTrue(tile1.getContent() instanceof None);
        assertEquals(Direction.UP, tile1.getOrientation());

        Tile tile2 = new Tile(TileKind.ELBOW, new Treasure(1));
        assertEquals(TileKind.ELBOW, tile2.getKind());
        assertTrue(tile2.getContent() instanceof Treasure);
        assertEquals(Direction.UP, tile2.getOrientation());

        Tile tile3 = new Tile(TileKind.T_CROSS, new StartingPosition(0), Direction.RIGHT);
        assertEquals(TileKind.T_CROSS, tile3.getKind());
        assertTrue(tile3.getContent() instanceof StartingPosition);
        assertEquals(Direction.RIGHT, tile3.getOrientation());
    }

    @Test
    public void testCorridorExits() {
        // Couloir orienté UP (par défaut)
        Tile corridorUp = new Tile(TileKind.CORRIDOR, new None(), Direction.UP);
        Set<Direction> expectedUp = Set.of(Direction.UP, Direction.DOWN);
        assertEquals(expectedUp, corridorUp.getExits());

        // Couloir tourné à droite
        Tile corridorRight = new Tile(TileKind.CORRIDOR, new None(), Direction.RIGHT);
        Set<Direction> expectedRight = Set.of(Direction.RIGHT, Direction.LEFT);
        assertEquals(expectedRight, corridorRight.getExits());

        // Couloir tourné en bas
        Tile corridorDown = new Tile(TileKind.CORRIDOR, new None(), Direction.DOWN);
        Set<Direction> expectedDown = Set.of(Direction.DOWN, Direction.UP);
        assertEquals(expectedDown, corridorDown.getExits());

        // Couloir tourné à gauche
        Tile corridorLeft = new Tile(TileKind.CORRIDOR, new None(), Direction.LEFT);
        Set<Direction> expectedLeft = Set.of(Direction.LEFT, Direction.RIGHT);
        assertEquals(expectedLeft, corridorLeft.getExits());
    }

    @Test
    public void testElbowExits() {
        // Coude orienté UP
        Tile elbowUp = new Tile(TileKind.ELBOW, new None(), Direction.UP);
        Set<Direction> expectedUp = Set.of(Direction.UP, Direction.RIGHT);
        assertEquals(expectedUp, elbowUp.getExits());

        // Coude tourné à droite
        Tile elbowRight = new Tile(TileKind.ELBOW, new None(), Direction.RIGHT);
        Set<Direction> expectedRight = Set.of(Direction.RIGHT, Direction.DOWN);
        assertEquals(expectedRight, elbowRight.getExits());

        // Coude tourné en bas
        Tile elbowDown = new Tile(TileKind.ELBOW, new None(), Direction.DOWN);
        Set<Direction> expectedDown = Set.of(Direction.DOWN, Direction.LEFT);
        assertEquals(expectedDown, elbowDown.getExits());

        // Coude tourné à gauche
        Tile elbowLeft = new Tile(TileKind.ELBOW, new None(), Direction.LEFT);
        Set<Direction> expectedLeft = Set.of(Direction.LEFT, Direction.UP);
        assertEquals(expectedLeft, elbowLeft.getExits());
    }

    @Test
    public void testTCrossExits() {
        // Intersection T orientée UP
        Tile tCrossUp = new Tile(TileKind.T_CROSS, new None(), Direction.UP);
        Set<Direction> expectedUp = Set.of(Direction.UP, Direction.RIGHT, Direction.DOWN);
        assertEquals(expectedUp, tCrossUp.getExits());

        // Intersection T tournée à droite
        Tile tCrossRight = new Tile(TileKind.T_CROSS, new None(), Direction.RIGHT);
        Set<Direction> expectedRight = Set.of(Direction.RIGHT, Direction.DOWN, Direction.LEFT);
        assertEquals(expectedRight, tCrossRight.getExits());

        // Intersection T tournée en bas
        Tile tCrossDown = new Tile(TileKind.T_CROSS, new None(), Direction.DOWN);
        Set<Direction> expectedDown = Set.of(Direction.DOWN, Direction.LEFT, Direction.UP);
        assertEquals(expectedDown, tCrossDown.getExits());

        // Intersection T tournée à gauche
        Tile tCrossLeft = new Tile(TileKind.T_CROSS, new None(), Direction.LEFT);
        Set<Direction> expectedLeft = Set.of(Direction.LEFT, Direction.UP, Direction.RIGHT);
        assertEquals(expectedLeft, tCrossLeft.getExits());
    }

}
