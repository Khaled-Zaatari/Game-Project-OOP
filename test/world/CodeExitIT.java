package world;

import characters.Hero;
import items.Bag;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CodeExitIT {

    private Location hall;
    private Location vault;
    private Hero hero;
    private CodeExit exit;

    @Before
    public void setUp() {
        hall = new Location("hall", "A hall.");
        vault = new Location("vault", "A vault.");
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), hall);
        exit = new CodeExit(vault, "1234");
    }

    @Test
    public void testClosedAtFirst() {
        assertFalse(exit.canCross(hero));
    }

    @Test
    public void testWrongCode() {
        assertFalse(exit.tryCode("0000"));
        assertFalse(exit.canCross(hero));
    }

    @Test
    public void testRightCode() {
        assertTrue(exit.tryCode("1234"));
        assertTrue(exit.canCross(hero));
    }

    @Test
    public void testStaysOpenOnceUnlocked() {
        exit.tryCode("1234");
        exit.tryCode("0000");
        assertTrue(exit.canCross(hero));
    }

    @Test
    public void testCrossBeforeAndAfterTheCode() {
        assertFalse(exit.cross(hero));
        assertSame(hall, hero.getLocation());
        exit.tryCode("1234");
        assertTrue(exit.cross(hero));
        assertSame(vault, hero.getLocation());
    }
}
