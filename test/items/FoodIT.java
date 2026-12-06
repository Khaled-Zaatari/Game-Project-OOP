package items;

import characters.Hero;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import world.Location;

public class FoodIT {

    private Food apple;
    private Hero hero;

    @Before
    public void setUp() {
        apple = new Food("apple", "An apple.", 1, 10);
        hero = new Hero("hero", 100, new Bag("backpack", "A backpack.", 0, 10), new Location("room", "A room."));
        hero.takeDamage(40);
        hero.getBackpack().add(apple);
    }

    @Test
    public void testGetHealPoints() {
        assertEquals(10, apple.getHealPoints());
    }

    @Test
    public void testUseHealsTheHero() {
        assertTrue(apple.use(hero, null));
        assertEquals(70, hero.getHealthPoints());
    }

    @Test
    public void testUseRemovesTheFoodFromTheBackpack() {
        apple.use(hero, null);
        assertNull(hero.getBackpack().find("apple"));
    }
}
