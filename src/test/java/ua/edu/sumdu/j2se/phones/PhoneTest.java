package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Test
    void shouldStoreAllFiveHierarchyTypesInSingleList() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new Phone("Nokia", "Classic", 1500.0, 1200, PhoneColor.BLACK));
        list.add(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        list.add(new GamingPhone("ASUS", "ROG Phone 8", 44999.0, 5500, PhoneColor.BLACK, "Android", 512, 50, 165, true));
        list.add(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));
        list.add(new RuggedPhone("Sigma", "X-treme PQ38", 5499.0, 8000, PhoneColor.GREEN, 2, true, "IP68", 2.0));

        assertEquals(5, list.size());
        assertEquals("Ігровий смартфон", list.get(2).getDeviceType());
        assertEquals("Захищений телефон", list.get(4).getDeviceType());
        assertTrue(list.get(2).toString().contains("165 Гц"));
        assertTrue(list.get(4).toString().contains("IP68"));
    }

    @Test
    void shouldValidateExtendedHierarchyFields() {
        assertThrows(IllegalArgumentException.class,
                () -> new GamingPhone("ASUS", "ROG", 40000.0, 5000, PhoneColor.BLACK, "Android", 256, 50, 30, true));
        assertThrows(IllegalArgumentException.class,
                () -> new RuggedPhone("CAT", "B40", 3500.0, 1800, PhoneColor.BLACK, 2, true, "", 1.5));
        assertThrows(IllegalArgumentException.class,
                () -> new RuggedPhone("CAT", "B40", 3500.0, 1800, PhoneColor.BLACK, 2, true, "IP68", 15.0));
    }
}
