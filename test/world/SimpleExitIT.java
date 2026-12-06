package world;

import characters.Hero;
import items.Bag;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SimpleExitIT {

    private Location hall;
    private Location kitchen;
    private Hero hero;
    private Exit exit;

    @Before
    public void setUp() {
        hall = new Location("hall", "A hall.");
        kitchen = new Location("kitchen", "A kitchen.");
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), hall);
        exit = new SimpleExit(kitchen);
    }

    @Test
    public void testGetDestination() {
        assertSame(kitchen, exit.getDestination());
    }

    @Test
    public void testCanCross() {
        assertTrue(exit.canCross(hero));
    }

    @Test
    public void testCrossMovesTheHero() {
        assertTrue(exit.cross(hero));
        assertSame(kitchen, hero.getLocation());
    }
}
