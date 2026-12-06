package spells;

import characters.Hero;
import characters.Monster;
import items.Bag;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class CommandSpellIT {

    private Hero hero;

    @Before
    public void setUp() {
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), new Location("room", "A room."));
    }

    @Test
    public void testSpellAddsACommand() {
        CommandSpell learn = new CommandSpell("learn", "use", true);
        learn.applyTo(hero);
        assertTrue(hero.canDo("use"));
    }

    @Test
    public void testSpellRemovesACommand() {
        hero.addCommand("use");
        CommandSpell forget = new CommandSpell("forget", "use", false);
        forget.applyTo(hero);
        assertFalse(hero.canDo("use"));
    }

    @Test
    public void testApplySpellThroughTheTarget() {
        hero.applySpell(new CommandSpell("learn", "use", true));
        assertTrue(hero.canDo("use"));
    }

    @Test
    public void testNothingHappensToATargetThatIsNotTheHero() {
        Monster rat = new Monster("rat", 10, 1);
        new CommandSpell("learn", "use", true).applyTo(rat);
        assertEquals(10, rat.getHealthPoints());
        assertFalse(hero.canDo("use"));
    }

    @Test
    public void testGetName() {
        assertEquals("learn", new CommandSpell("learn", "use", true).getName());
    }
}
