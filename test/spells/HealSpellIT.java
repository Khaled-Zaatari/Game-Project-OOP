package spells;

import characters.Hero;
import items.Bag;
import items.Item;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class HealSpellIT {

    private Hero hero;
    private HealSpell restore;

    @Before
    public void setUp() {
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), new Location("room", "A room."));
        hero.takeDamage(60);
        restore = new HealSpell("restore", 20);
    }

    @Test
    public void testSpellHealsACharacter() {
        restore.applyTo(hero);
        assertEquals(60, hero.getHealthPoints());
    }

    @Test
    public void testApplySpellThroughTheTarget() {
        hero.applySpell(restore);
        assertEquals(60, hero.getHealthPoints());
    }

    @Test
    public void testAnItemIsNotAffected() {
        Item lamp = new Item("lamp", "A lamp.", 1);
        lamp.applySpell(restore);
        assertEquals(40, hero.getHealthPoints());
        assertEquals("lamp", lamp.getName());
    }

    @Test
    public void testGetName() {
        assertEquals("restore", restore.getName());
    }
}
