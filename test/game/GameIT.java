package game;

import commands.Command;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class GameIT {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    private boolean run(String command, String... words) {
        List<String> args = Arrays.asList(words);
        return game.getCommands().get(command).execute(game, args);
    }

    /** A new command, written only to check that adding a command is easy. */
    private static class PingCommand extends Command {

        public PingCommand() {
            super("ping", "ping : a test command");
        }

        @Override
        public boolean execute(Game g, List<String> args) {
            return true;
        }
    }

    // ----- set up of the game -----

    @Test
    public void testTheGameStartsRunning() {
        assertEquals(GameStatus.RUNNING, game.getStatus());
    }

    @Test
    public void testTheHeroStartsInTheFirstLocation() {
        assertNotNull(game.getStart());
        assertSame(game.getStart(), game.getHero().getLocation());
    }

    @Test
    public void testTheHeroHasLifePointsAndABackpack() {
        assertTrue(game.getHero().getHealthPoints() > 0);
        assertNotNull(game.getHero().getBackpack());
    }

    @Test
    public void testTheMandatoryCommandsExist() {
        String[] mandatory = {"go", "help", "look", "attack", "take", "use", "quit"};
        for (String name : mandatory) {
            assertNotNull(name, game.getCommands().get(name));
        }
    }

    @Test
    public void testTheHeroStartsWithoutTheUseCommand() {
        assertFalse(game.getHero().canDo("use"));
        assertTrue(game.getHero().canDo("go"));
    }

    // ----- adding a command -----

    @Test
    public void testRegisterANewCommand() {
        game.registerCommand(new PingCommand());
        assertNotNull(game.getCommands().get("ping"));
        game.getHero().addCommand("ping");
        assertTrue(game.getHero().canDo("ping"));
        assertTrue(run("ping"));
    }

    // ----- end of the game -----

    @Test
    public void testEnd() {
        game.end(GameStatus.WON);
        assertEquals(GameStatus.WON, game.getStatus());
    }

    @Test
    public void testCheckEndWhileTheHeroIsAliveAndNotAtTheGoal() {
        game.checkEnd();
        assertEquals(GameStatus.RUNNING, game.getStatus());
    }

    @Test
    public void testCheckEndWhenTheHeroIsDead() {
        game.getHero().takeDamage(1000);
        game.checkEnd();
        assertEquals(GameStatus.LOST, game.getStatus());
    }

    @Test
    public void testCheckEndDoesNotChangeAFinishedGame() {
        game.end(GameStatus.WON);
        game.getHero().takeDamage(1000);
        game.checkEnd();
        assertEquals(GameStatus.WON, game.getStatus());
    }

    // ----- whole scenarios (black box: only the commands of the player are used) -----

    @Test
    public void testScenarioTheHeroWins() {
        run("go", "kitchen");
        run("take", "key");
        run("go", "hall");
        run("go", "library");
        run("go", "dungeon");
        game.checkEnd();
        assertEquals(GameStatus.RUNNING, game.getStatus());
        run("go", "vault", "1234");
        game.checkEnd();
        assertEquals(GameStatus.WON, game.getStatus());
    }

    @Test
    public void testScenarioTheHeroCannotWinWithoutTheKey() {
        assertFalse(run("go", "library"));
        game.checkEnd();
        assertEquals(GameStatus.RUNNING, game.getStatus());
    }

    @Test
    public void testScenarioTheHeroDiesInTheDungeon() {
        run("go", "kitchen");
        run("take", "key");
        run("go", "hall");
        run("go", "library");
        run("go", "dungeon");
        int rounds = 0;
        while (game.getStatus() == GameStatus.RUNNING && rounds < 50) {
            run("attack", "goblin");
            game.checkEnd();
            rounds++;
        }
        assertEquals(GameStatus.LOST, game.getStatus());
    }

    @Test
    public void testScenarioTheHeroLearnsACommand() {
        run("go", "kitchen");
        assertFalse(game.getHero().canDo("use"));
        run("talk", "chef");
        assertTrue(game.getHero().canDo("use"));
        run("take", "apple");
        assertTrue(run("use", "apple"));
    }

    @Test
    public void testScenarioQuit() {
        run("quit");
        assertEquals(GameStatus.LOST, game.getStatus());
    }

    @Test
    public void testGetLocationByName() {
        Location start = game.getStart();
        assertSame(start, game.getLocation(start.getName()));
        assertNull(game.getLocation("nowhere"));
    }
}
