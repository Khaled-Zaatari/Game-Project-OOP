package commands;

import game.Game;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class UseCommandIT {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
        run("go", "kitchen");
    }

    private boolean run(String command, String... words) {
        List<String> args = Arrays.asList(words);
        return game.getCommands().get(command).execute(game, args);
    }

    @Test
    public void testNoArgument() {
        assertFalse(run("use"));
    }

    @Test
    public void testItemThatIsNotInTheBackpack() {
        assertFalse(run("use", "apple"));
    }

    @Test
    public void testEatFood() {
        game.getHero().takeDamage(50);
        run("take", "apple");
        assertTrue(run("use", "apple"));
        assertEquals(60, game.getHero().getHealthPoints());
        assertNull(game.getHero().getBackpack().find("apple"));
    }

    @Test
    public void testUseAnItemOnAnotherItemOfTheBackpack() {
        run("take", "apple");
        run("take", "knife");
        assertTrue(run("use", "apple", "knife"));
        assertNull(game.getHero().getBackpack().find("apple"));
    }

    @Test
    public void testUseAnItemOnAnItemLyingOnTheGround() {
        run("take", "apple");
        assertTrue(run("use", "apple", "knife"));
    }

    @Test
    public void testSecondItemThatDoesNotExist() {
        run("take", "apple");
        assertFalse(run("use", "apple", "ghost"));
        assertNotNull(game.getHero().getBackpack().find("apple"));
    }

    @Test
    public void testAnItemWithoutSpecialEffect() {
        run("take", "knife");
        assertFalse(run("use", "knife"));
        assertNotNull(game.getHero().getBackpack().find("knife"));
    }
}
