package items;

import org.junit.Test;
import static org.junit.Assert.*;

public class KeyIT {

    @Test
    public void testGetKeyId() {
        Key key = new Key("key", "A key.", 1, 7);
        assertEquals(7, key.getKeyId());
        assertEquals("key", key.getName());
    }
}
