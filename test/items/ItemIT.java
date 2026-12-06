package items;

import characters.Hero;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class ItemIT {

    private Item lamp;
    private Hero hero;

    @Before
    public void setUp() {
        lamp = new Item("lamp", "An old lamp.", 2);
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), new Location("room", "A room."));
    }

    @Test
    public void testGetters() {
        assertEquals("lamp", lamp.getName());
        assertEquals("An old lamp.", lamp.getDescription());
        assertEquals(2, lamp.getVolume());
    }

    @Test
    public void testUseDoesNothingByDefault() {
        assertFalse(lamp.use(hero, null));
        assertEquals(100, hero.getHealthPoints());
    }

    @Test
    public void testToString() {
        assertEquals("lamp", lamp.toString());
    }
}
