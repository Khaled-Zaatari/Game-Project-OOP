package commands;

import game.Game;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class GoCommandIT {

    private Game game;
    private Location start;

    @Before
    public void setUp() {
        game = new Game();
        start = game.getStart();
    }

    private List<String> args(String... words) {
        return Arrays.asList(words);
    }

    private boolean run(String command, String... words) {
        return game.getCommands().get(command).execute(game, args(words));
    }

    @Test
    public void testNoArgument() {
        assertFalse(run("go"));
        assertSame(start, game.getHero().getLocation());
    }

    @Test
    public void testUnknownPlace() {
        assertFalse(run("go", "nowhere"));
        assertSame(start, game.getHero().getLocation());
    }

    @Test
    public void testOpenExit() {
        Location kitchen = start.getExit("kitchen").getDestination();
        assertTrue(run("go", "kitchen"));
        assertSame(kitchen, game.getHero().getLocation());
    }

    @Test
    public void testComeBack() {
        run("go", "kitchen");
        assertTrue(run("go", "hall"));
        assertSame(start, game.getHero().getLocation());
    }

    @Test
    public void testLockedExitWithoutTheKey() {
        assertFalse(run("go", "library"));
        assertSame(start, game.getHero().getLocation());
    }

    @Test
    public void testLockedExitWithTheKey() {
        Location library = start.getExit("library").getDestination();
        run("go", "kitchen");
        run("take", "key");
        run("go", "hall");
        assertTrue(run("go", "library"));
        assertSame(library, game.getHero().getLocation());
    }

    @Test
    public void testCodeExit() {
        run("go", "kitchen");
        run("take", "key");
        run("go", "hall");
        run("go", "library");
        run("go", "dungeon");
        Location dungeon = game.getHero().getLocation();
        assertFalse(run("go", "vault"));
        assertSame(dungeon, game.getHero().getLocation());
        assertFalse(run("go", "vault", "0000"));
        assertSame(dungeon, game.getHero().getLocation());
        assertTrue(run("go", "vault", "1234"));
        assertNotSame(dungeon, game.getHero().getLocation());
    }

    @Test
    public void testOneWayExit() {
        run("go", "kitchen");
        run("take", "key");
        run("go", "hall");
        run("go", "library");
        run("go", "dungeon");
        run("go", "vault", "1234");
        Location vault = game.getHero().getLocation();
        assertFalse(run("go", "dungeon"));
        assertSame(vault, game.getHero().getLocation());
    }
}
