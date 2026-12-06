package characters;

import items.Bag;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class MonsterIT {

    private Monster goblin;
    private Hero hero;

    @Before
    public void setUp() {
        goblin = new Monster("goblin", 40, 20);
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), new Location("room", "A room."));
    }

    @Test
    public void testGetters() {
        assertEquals("goblin", goblin.getName());
        assertEquals(40, goblin.getHealthPoints());
        assertEquals(20, goblin.getDamage());
    }

    @Test
    public void testAttackHurtsTheTarget() {
        goblin.attack(hero);
        assertEquals(80, hero.getHealthPoints());
    }

    @Test
    public void testTakeDamage() {
        goblin.takeDamage(15);
        assertEquals(25, goblin.getHealthPoints());
        assertTrue(goblin.isAlive());
    }

    @Test
    public void testLifePointsNeverGoBelowZero() {
        goblin.takeDamage(1000);
        assertEquals(0, goblin.getHealthPoints());
        assertFalse(goblin.isAlive());
    }

    @Test
    public void testExactlyZeroLifePointsMeansDead() {
        goblin.takeDamage(40);
        assertFalse(goblin.isAlive());
    }

    @Test
    public void testHeal() {
        goblin.takeDamage(30);
        goblin.heal(10);
        assertEquals(20, goblin.getHealthPoints());
    }
}
