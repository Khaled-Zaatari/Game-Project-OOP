package commands;

import game.Game;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TalkCommandIT {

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
        assertFalse(run("talk"));
    }

    @Test
    public void testNobodyCalledLikeThat() {
        assertFalse(run("talk", "chef"));
    }

    @Test
    public void testYouCannotTalkToAMonster() {
        assertFalse(run("talk", "rat"));
    }

    @Test
    public void testTalkToAnNpcWithoutSpell() {
        assertTrue(run("talk", "guard"));
        assertFalse(game.getHero().canDo("use"));
    }

    @Test
    public void testTalkToAnNpcThatCastsASpell() {
        run("go", "kitchen");
        assertFalse(game.getHero().canDo("use"));
        assertTrue(run("talk", "chef"));
        assertTrue(game.getHero().canDo("use"));
    }
}
