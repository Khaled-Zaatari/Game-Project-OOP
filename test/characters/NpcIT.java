package characters;

import items.Bag;
import org.junit.Before;
import org.junit.Test;
import spells.CommandSpell;
import spells.Spell;
import static org.junit.Assert.*;
import world.Location;

public class NpcIT {

    private Hero hero;
    private Spell spell;
    private Npc wizard;

    @Before
    public void setUp() {
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), new Location("room", "A room."));
        spell = new CommandSpell("learn", "use", true);
        wizard = new Npc("wizard", 30, "Hello, traveller.", spell);
    }

    @Test
    public void testGetters() {
        assertEquals("wizard", wizard.getName());
        assertEquals("Hello, traveller.", wizard.getDialogue());
        assertSame(spell, wizard.getSpell());
    }

    @Test
    public void testTalkReturnsTheDialogue() {
        assertEquals("Hello, traveller.", wizard.talk());
    }

    @Test
    public void testCastAppliesTheSpellToTheTarget() {
        assertFalse(hero.canDo("use"));
        wizard.cast(spell, hero);
        assertTrue(hero.canDo("use"));
    }

    @Test
    public void testNpcWithoutSpell() {
        Npc guard = new Npc("guard", 100, "Halt!", null);
        assertNull(guard.getSpell());
    }

    @Test
    public void testAnNpcRefusesToFight() {
        wizard.attack(hero);
        assertEquals(100, hero.getHealthPoints());
    }
}
