package commands;

import game.Game;
import game.GameStatus;
import java.util.Arrays;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class QuitCommandIT {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    @Test
    public void testQuitEndsTheGame() {
        assertEquals(GameStatus.RUNNING, game.getStatus());
        assertTrue(game.getCommands().get("quit").execute(game, Arrays.asList(new String[0])));
        assertEquals(GameStatus.LOST, game.getStatus());
    }
}
