package world;

import characters.GameCharacter;
import characters.Monster;
import items.Item;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LocationIT {

    private Location hall;
    private Location kitchen;
    private Item lamp;

    @Before
    public void setUp() {
        hall = new Location("hall", "A big hall.");
        kitchen = new Location("kitchen", "A small kitchen.");
        lamp = new Item("lamp", "A lamp.", 1);
    }

    @Test
    public void testGetters() {
        assertEquals("hall", hall.getName());
        assertEquals("A big hall.", hall.getDescription());
    }

    @Test
    public void testExitIsFoundByTheNameOfTheNeighbour() {
        Exit exit = new SimpleExit(kitchen);
        hall.addExit("kitchen", exit);
        assertSame(exit, hall.getExit("kitchen"));
        assertSame(kitchen, hall.getExit("kitchen").getDestination());
    }

    @Test
    public void testUnknownExit() {
        assertNull(hall.getExit("nowhere"));
    }

    @Test
    public void testOneWayExit() {
        hall.addExit("kitchen", new SimpleExit(kitchen));
        assertNull(kitchen.getExit("hall"));
    }

    @Test
    public void testAddAndFindItem() {
        hall.addItem(lamp);
        assertSame(lamp, hall.findItem("lamp"));
    }

    @Test
    public void testFindItemIgnoresCase() {
        hall.addItem(lamp);
        assertSame(lamp, hall.findItem("LAMP"));
    }

    @Test
    public void testFindAbsentItem() {
        assertNull(hall.findItem("lamp"));
    }

    @Test
    public void testRemoveItem() {
        hall.addItem(lamp);
        assertTrue(hall.removeItem(lamp));
        assertNull(hall.findItem("lamp"));
    }

    @Test
    public void testRemoveAbsentItem() {
        assertFalse(hall.removeItem(lamp));
    }

    @Test
    public void testCharacters() {
        GameCharacter rat = new Monster("rat", 10, 1);
        hall.addCharacter(rat);
        assertSame(rat, hall.findCharacter("RAT"));
        assertTrue(hall.removeCharacter(rat));
        assertNull(hall.findCharacter("rat"));
    }

    @Test
    public void testDescribeContainsTheNameTheDescriptionAndTheExits() {
        hall.addExit("kitchen", new SimpleExit(kitchen));
        String text = hall.describe();
        assertTrue(text.contains("hall"));
        assertTrue(text.contains("A big hall."));
        assertTrue(text.contains("kitchen"));
    }

    @Test
    public void testDescribeContainsTheItemsAndTheCharacters() {
        hall.addItem(lamp);
        hall.addCharacter(new Monster("rat", 10, 1));
        String text = hall.describe();
        assertTrue(text.contains("lamp"));
        assertTrue(text.contains("rat"));
    }

    @Test
    public void testDescribeDoesNotMentionAnItemThatWasTaken() {
        hall.addItem(lamp);
        hall.removeItem(lamp);
        assertFalse(hall.describe().contains("lamp"));
    }
}
