package labyrinth.model;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GameStateTest {
    @Test
    public void testInitialState(){
        Game game = new Game();
        assertEquals(GameState.SETUP,game.getState());
    }
}
