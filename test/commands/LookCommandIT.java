package commands;

import game.Game;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LookCommandIT {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    private boolean run(String... words) {
        List<String> args = Arrays.asList(words);
        return game.getCommands().get("look").execute(game, args);
    }

    @Test
    public void testLookAtTheLocation() {
        assertTrue(run());
    }

    @Test
    public void testLookAtACharacter() {
        assertTrue(run("guard"));
    }

    @Test
    public void testLookAtSeveralThings() {
        assertTrue(run("guard", "rat", "ghost"));
    }

    @Test
    public void testLookAtTheBackpack() {
        assertTrue(run("backpack"));
    }

    @Test
    public void testLookDoesNotChangeAnything() {
        run();
        run("guard", "rat");
        assertSame(game.getStart(), game.getHero().getLocation());
        assertEquals(100, game.getHero().getHealthPoints());
    }
}
