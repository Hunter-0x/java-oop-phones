package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneSearchTest {

    private ArrayList<Phone> sample() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new Phone("Nokia", "Classic", 1500.0, 1200, PhoneColor.BLACK));
        list.add(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        list.add(new GamingPhone("ASUS", "ROG Phone 8", 44999.0, 5500, PhoneColor.BLACK, "Android", 512, 50, 165, true));
        list.add(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));
        return list;
    }

    @Test
    void shouldSearchByBrandWithoutModifyingList() {
        ArrayList<Phone> list = sample();
        ArrayList<Phone> found = PhoneApp.searchByBrand(list, "nokia");
        assertEquals(2, found.size());
        assertEquals(4, list.size());
    }

    @Test
    void shouldSearchByPriceRange() {
        ArrayList<Phone> list = sample();
        ArrayList<Phone> found = PhoneApp.searchByPriceRange(list, 1000.0, 5000.0);
        assertEquals(2, found.size());
        assertTrue(PhoneApp.searchByPriceRange(list, 90000.0, 100000.0).isEmpty());
    }

    @Test
    void shouldSearchByColor() {
        ArrayList<Phone> list = sample();
        ArrayList<Phone> found = PhoneApp.searchByColor(list, PhoneColor.BLACK);
        assertEquals(2, found.size());
        assertTrue(PhoneApp.searchByColor(list, PhoneColor.GREEN).isEmpty());
    }
}
