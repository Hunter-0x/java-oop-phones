package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Test
    void shouldSortPhonesUsingComparable() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        list.add(new GamingPhone("ASUS", "ROG Phone 8", 44999.0, 5500, PhoneColor.BLACK, "Android", 512, 50, 165, true));
        list.add(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));
        list.add(new RuggedPhone("Sigma", "X-treme PQ38", 5499.0, 8000, PhoneColor.GREEN, 2, true, "IP68", 2.0));

        Collections.sort(list);

        assertEquals("ASUS", list.get(0).getBrand());
        assertEquals("Nokia", list.get(1).getBrand());
        assertEquals("Samsung", list.get(2).getBrand());
        assertEquals("Sigma", list.get(3).getBrand());
    }

    @Test
    void shouldHandleEmptyAndSingleElementSort() {
        ArrayList<Phone> empty = new ArrayList<>();
        Collections.sort(empty);
        assertTrue(empty.isEmpty());

        ArrayList<Phone> single = new ArrayList<>();
        single.add(new KeypadPhone("Nokia", "105", 900.0, 1000, PhoneColor.BLACK, 1, true));
        Collections.sort(single);
        assertEquals(1, single.size());
    }

    @Test
    void shouldSortByAllThreeComparators() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        list.add(new GamingPhone("ASUS", "ROG Phone 8", 44999.0, 5500, PhoneColor.BLACK, "Android", 512, 50, 165, true));
        list.add(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));
        list.add(new RuggedPhone("Sigma", "X-treme PQ38", 5499.0, 8000, PhoneColor.GREEN, 2, true, "IP68", 2.0));

        Collections.sort(list, PhoneApp.getPriceAscComparator());
        assertEquals("3310", list.get(0).getModel());
        assertEquals("ROG Phone 8", list.get(3).getModel());

        Collections.sort(list, PhoneApp.getBatteryDescComparator());
        assertEquals(8000, list.get(0).getBatteryMah());
        assertEquals(1200, list.get(3).getBatteryMah());

        Collections.sort(list, PhoneApp.getBrandModelComparator());
        assertEquals("ASUS", list.get(0).getBrand());
        assertEquals("Sigma", list.get(3).getBrand());
    }
}
