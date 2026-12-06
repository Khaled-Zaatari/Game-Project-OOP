package items;

import org.junit.Test;
import static org.junit.Assert.*;

public class WeaponIT {

    @Test
    public void testGetDamage() {
        Weapon knife = new Weapon("knife", "A knife.", 1, 5);
        assertEquals(5, knife.getDamage());
        assertEquals("knife", knife.getName());
    }
}
