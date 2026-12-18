package labyrinth.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class DirectionTest {

    @Test
    public void testRotationPositive() {
        //sssss
        assertEquals(Direction.RIGHT, Direction.UP.rotated(1));
        assertEquals(Direction.DOWN, Direction.UP.rotated(2));
        assertEquals(Direction.LEFT, Direction.UP.rotated(3));
        assertEquals(Direction.UP, Direction.UP.rotated(4)); // 360°

        // Test avec d'autres directions de départ
        assertEquals(Direction.DOWN, Direction.RIGHT.rotated(1));
        assertEquals(Direction.LEFT, Direction.RIGHT.rotated(2));
        assertEquals(Direction.UP, Direction.RIGHT.rotated(3));
    }

    @Test
    public void testRotationNegative() {
        // Test rotation négative
        assertEquals(Direction.LEFT, Direction.UP.rotated(-1));
        assertEquals(Direction.DOWN, Direction.UP.rotated(-2));
        assertEquals(Direction.RIGHT, Direction.UP.rotated(-3));
        assertEquals(Direction.UP, Direction.UP.rotated(-4)); // -360°

        // Test avec d'autres directions
        assertEquals(Direction.UP, Direction.RIGHT.rotated(-1));
        assertEquals(Direction.LEFT, Direction.RIGHT.rotated(-2));
        assertEquals(Direction.DOWN, Direction.RIGHT.rotated(-3));
    }

    @Test
    public void testRotationMultipleTurns() {
        // Tests avec plusieurs tours complets
        assertEquals(Direction.UP, Direction.UP.rotated(8));     // 2 tours
        assertEquals(Direction.UP, Direction.UP.rotated(-8));    // -2 tours
        assertEquals(Direction.RIGHT, Direction.UP.rotated(9));  // 2 tours + 90°
        assertEquals(Direction.LEFT, Direction.UP.rotated(-9));  // -2 tours - 90°
    }
}