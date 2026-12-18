package labyrinth.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

public class TileKindTest {

    @Test
    public void testCorridorExits() {
        Set<Direction> exits = TileKind.CORRIDOR.getExits();
        assertEquals(2, exits.size());
        assertTrue(exits.contains(Direction.UP));
        assertTrue(exits.contains(Direction.DOWN));
        // Vérifier que ce sont bien des sorties opposées
        assertFalse(exits.contains(Direction.LEFT));
        assertFalse(exits.contains(Direction.RIGHT));
    }

    @Test
    public void testElbowExits() {
        Set<Direction> exits = TileKind.ELBOW.getExits();
        assertEquals(2, exits.size());
        assertTrue(exits.contains(Direction.UP));
        assertTrue(exits.contains(Direction.RIGHT));
        assertFalse(exits.contains(Direction.DOWN));
        assertFalse(exits.contains(Direction.LEFT));
    }

    @Test
    public void testTCrossExits() {
        Set<Direction> exits = TileKind.T_CROSS.getExits();
        assertEquals(3, exits.size());
        assertTrue(exits.contains(Direction.UP));
        assertTrue(exits.contains(Direction.RIGHT));
        assertTrue(exits.contains(Direction.DOWN));
        assertFalse(exits.contains(Direction.LEFT));
    }
}