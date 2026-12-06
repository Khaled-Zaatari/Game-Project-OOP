package characters;

import items.Bag;
import items.Item;
import items.Weapon;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Exit;
import world.LockedExit;
import world.Location;
import world.SimpleExit;

public class HeroIT {

    private Location hall;
    private Location kitchen;
    private Location library;
    private Hero hero;
    private Monster rat;

    @Before
    public void setUp() {
        hall = new Location("hall", "A hall.");
        kitchen = new Location("kitchen", "A kitchen.");
        library = new Location("library", "A library.");
        hall.addExit("kitchen", new SimpleExit(kitchen));
        hall.addExit("library", new LockedExit(library, 1));
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), hall);
        rat = new Monster("rat", 50, 3);
    }

    @Test
    public void testGetters() {
        assertEquals("hero", hero.getName());
        assertEquals(100, hero.getHealthPoints());
        assertSame(hall, hero.getLocation());
        assertEquals("backpack", hero.getBackpack().getName());
    }

    @Test
    public void testSetLocation() {
        hero.setLocation(kitchen);
        assertSame(kitchen, hero.getLocation());
    }

    @Test
    public void testGoThroughAnOpenExit() {
        assertTrue(hero.go("kitchen"));
        assertSame(kitchen, hero.getLocation());
    }

    @Test
    public void testGoThroughAClosedExit() {
        assertFalse(hero.go("library"));
        assertSame(hall, hero.getLocation());
    }

    @Test
    public void testGoToAnUnknownPlace() {
        assertFalse(hero.go("nowhere"));
        assertSame(hall, hero.getLocation());
    }

    @Test
    public void testTakeMovesTheItemToTheBackpack() {
        Item lamp = new Item("lamp", "A lamp.", 1);
        hall.addItem(lamp);
        assertTrue(hero.take(lamp));
        assertSame(lamp, hero.getBackpack().find("lamp"));
        assertNull(hall.findItem("lamp"));
    }

    @Test
    public void testTakeAnItemThatIsTooBig() {
        Item chest = new Item("chest", "A huge chest.", 50);
        hall.addItem(chest);
        assertFalse(hero.take(chest));
        assertSame(chest, hall.findItem("chest"));
        assertNull(hero.getBackpack().find("chest"));
    }

    @Test
    public void testCommands() {
        assertFalse(hero.canDo("use"));
        hero.addCommand("use");
        assertTrue(hero.canDo("use"));
        assertTrue(hero.getCommands().contains("use"));
        hero.removeCommand("use");
        assertFalse(hero.canDo("use"));
    }

    @Test
    public void testRemoveACommandThatWasNeverAdded() {
        hero.removeCommand("fly");
        assertFalse(hero.canDo("fly"));
    }

    @Test
    public void testAttackWithoutWeapon() {
        hero.attack(rat);
        assertEquals(45, rat.getHealthPoints());
    }

    @Test
    public void testAttackWithAWeaponInTheBackpack() {
        hero.getBackpack().add(new Weapon("knife", "A knife.", 1, 5));
        hero.attack(rat);
        assertEquals(40, rat.getHealthPoints());
    }

    @Test
    public void testAnItemThatIsNotAWeaponAddsNothing() {
        hero.getBackpack().add(new Item("lamp", "A lamp.", 1));
        hero.attack(rat);
        assertEquals(45, rat.getHealthPoints());
    }

    @Test
    public void testAWeaponLyingOnTheGroundAddsNothing() {
        hall.addItem(new Weapon("knife", "A knife.", 1, 5));
        hero.attack(rat);
        assertEquals(45, rat.getHealthPoints());
    }
}
