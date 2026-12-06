package world;

import characters.Hero;
import items.Bag;
import items.Item;
import items.Key;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LockedExitIT {

    private Location hall;
    private Location library;
    private Hero hero;
    private Exit exit;

    @Before
    public void setUp() {
        hall = new Location("hall", "A hall.");
        library = new Location("library", "A library.");
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), hall);
        exit = new LockedExit(library, 7);
    }

    @Test
    public void testGetRequiredKeyId() {
        assertEquals(7, ((LockedExit) exit).getRequiredKeyId());
    }

    @Test
    public void testClosedWithAnEmptyBackpack() {
        assertFalse(exit.canCross(hero));
    }

    @Test
    public void testClosedWithAnItemThatIsNotAKey() {
        hero.getBackpack().add(new Item("lamp", "A lamp.", 1));
        assertFalse(exit.canCross(hero));
    }

    @Test
    public void testClosedWithTheWrongKey() {
        hero.getBackpack().add(new Key("key", "A key.", 1, 3));
        assertFalse(exit.canCross(hero));
    }

    @Test
    public void testOpenWithTheRightKey() {
        hero.getBackpack().add(new Key("key", "A key.", 1, 7));
        assertTrue(exit.canCross(hero));
    }

    @Test
    public void testOpenWhenTheRightKeyIsAmongOtherItems() {
        hero.getBackpack().add(new Item("lamp", "A lamp.", 1));
        hero.getBackpack().add(new Key("badkey", "A key.", 1, 3));
        hero.getBackpack().add(new Key("goodkey", "A key.", 1, 7));
        assertTrue(exit.canCross(hero));
    }

    @Test
    public void testCrossWithoutKeyLeavesTheHeroWhereHeIs() {
        assertFalse(exit.cross(hero));
        assertSame(hall, hero.getLocation());
    }

    @Test
    public void testCrossWithKeyMovesTheHero() {
        hero.getBackpack().add(new Key("key", "A key.", 1, 7));
        assertTrue(exit.cross(hero));
        assertSame(library, hero.getLocation());
    }
}
