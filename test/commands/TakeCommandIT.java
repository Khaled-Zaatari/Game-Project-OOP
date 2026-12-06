package commands;

import game.Game;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class TakeCommandIT {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    private boolean run(String command, String... words) {
        List<String> args = Arrays.asList(words);
        return game.getCommands().get(command).execute(game, args);
    }

    @Test
    public void testNoArgument() {
        assertFalse(run("take"));
    }

    @Test
    public void testItemThatIsNotHere() {
        assertFalse(run("take", "apple"));
        assertNull(game.getHero().getBackpack().find("apple"));
    }

    @Test
    public void testTakeAnItem() {
        run("go", "kitchen");
        Location kitchen = game.getHero().getLocation();
        assertTrue(run("take", "apple"));
        assertNotNull(game.getHero().getBackpack().find("apple"));
        assertNull(kitchen.findItem("apple"));
    }

    @Test
    public void testTakeIgnoresCase() {
        run("go", "kitchen");
        assertTrue(run("take", "KNIFE"));
        assertNotNull(game.getHero().getBackpack().find("knife"));
    }

    @Test
    public void testTakeTheSameItemTwice() {
        run("go", "kitchen");
        assertTrue(run("take", "apple"));
        assertFalse(run("take", "apple"));
    }
}
