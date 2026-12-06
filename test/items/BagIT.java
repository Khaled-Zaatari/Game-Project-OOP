package items;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BagIT {

    private Bag bag;
    private Item rope;
    private Item chest;

    @Before
    public void setUp() {
        bag = new Bag("backpack", "A backpack.", 0, 5);
        rope = new Item("rope", "A rope.", 3);
        chest = new Item("chest", "A heavy chest.", 3);
    }

    @Test
    public void testAdd() {
        assertTrue(bag.add(rope));
        assertSame(rope, bag.find("rope"));
    }

    @Test
    public void testAddTooBig() {
        assertTrue(bag.add(rope));
        assertFalse(bag.add(chest));
        assertNull(bag.find("chest"));
    }

    @Test
    public void testAddExactlyTheCapacity() {
        Item block = new Item("block", "A block.", 5);
        assertTrue(bag.add(block));
        assertEquals(0, bag.freeVolume());
    }

    @Test
    public void testAddBiggerThanTheCapacity() {
        Item block = new Item("block", "A block.", 6);
        assertFalse(bag.add(block));
        assertEquals(0, bag.usedVolume());
    }

    @Test
    public void testVolumes() {
        assertEquals(0, bag.usedVolume());
        assertEquals(5, bag.freeVolume());
        bag.add(rope);
        assertEquals(3, bag.usedVolume());
        assertEquals(2, bag.freeVolume());
    }

    @Test
    public void testFindIgnoresCase() {
        bag.add(rope);
        assertSame(rope, bag.find("ROPE"));
    }

    @Test
    public void testFindAbsent() {
        assertNull(bag.find("rope"));
    }

    @Test
    public void testRemove() {
        bag.add(rope);
        assertTrue(bag.remove(rope));
        assertEquals(0, bag.usedVolume());
    }

    @Test
    public void testRemoveAbsent() {
        assertFalse(bag.remove(rope));
    }

    @Test
    public void testTheBagIsAnItem() {
        Item asItem = bag;
        assertEquals("backpack", asItem.getName());
        assertEquals(5, bag.getCapacity());
    }
}
