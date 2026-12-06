package commands;

import characters.GameCharacter;
import game.Game;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class AttackCommandIT {

    private Game game;
    private Location hall;

    @Before
    public void setUp() {
        game = new Game();
        hall = game.getStart();
    }

    private boolean run(String command, String... words) {
        List<String> args = Arrays.asList(words);
        return game.getCommands().get(command).execute(game, args);
    }

    @Test
    public void testNoArgument() {
        assertFalse(run("attack"));
    }

    @Test
    public void testNobodyCalledLikeThat() {
        assertFalse(run("attack", "dragon"));
        assertEquals(100, game.getHero().getHealthPoints());
    }

    @Test
    public void testAttackAMonster() {
        GameCharacter rat = hall.findCharacter("rat");
        int before = rat.getHealthPoints();
        assertTrue(run("attack", "rat"));
        assertEquals(before - 5, rat.getHealthPoints());
        assertTrue(game.getHero().getHealthPoints() < 100);
    }

    @Test
    public void testTheMonsterDiesAndDisappears() {
        GameCharacter rat = hall.findCharacter("rat");
        while (rat.isAlive()) {
            assertTrue(run("attack", "rat"));
        }
        assertNull(hall.findCharacter("rat"));
        assertFalse(run("attack", "rat"));
    }

    @Test
    public void testAnNpcDoesNotFightBack() {
        GameCharacter guard = hall.findCharacter("guard");
        int before = guard.getHealthPoints();
        assertTrue(run("attack", "guard"));
        assertEquals(before - 5, guard.getHealthPoints());
        assertEquals(100, game.getHero().getHealthPoints());
    }

    @Test
    public void testAKnifeMakesTheHeroStronger() {
        run("go", "kitchen");
        run("take", "knife");
        run("go", "hall");
        GameCharacter rat = hall.findCharacter("rat");
        int before = rat.getHealthPoints();
        run("attack", "rat");
        assertEquals(before - 10, rat.getHealthPoints());
    }
}
