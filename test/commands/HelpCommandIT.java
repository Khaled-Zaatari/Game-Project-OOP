package commands;

import game.Game;
import java.util.Arrays;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class HelpCommandIT {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    @Test
    public void testHelp() {
        assertTrue(game.getCommands().get("help").execute(game, Arrays.asList(new String[0])));
    }

    @Test
    public void testEveryCommandHasADescription() {
        for (Command c : game.getCommands().values()) {
            assertNotNull(c.getName());
            assertFalse(c.getDescription().isEmpty());
        }
    }
}
