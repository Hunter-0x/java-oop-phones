package ua.edu.sumdu.j2se.phones;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StoreTest {

    @Test
    void shouldIncrementQuantityWhenAddingExistingPhone() {
        Store store = new Store("TechStore", "Суми");
        Phone s24 = new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50);
        Phone s24Same = new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50);

        store.addNewPhone(s24, 3);
        store.addNewPhone(s24Same, 2);

        assertEquals(1, store.getUniqueCount());
        assertEquals(5, store.getQuantityOf(s24));
    }

    @Test
    void shouldSearchInsideStore() {
        Store store = new Store("TechStore", "Суми");
        store.addNewPhone(new Phone("Nokia", "Classic", 1500.0, 1200, PhoneColor.BLACK), 4);
        store.addNewPhone(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50), 2);
        store.addNewPhone(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true), 5);

        assertEquals(2, store.searchByBrand("Nokia").size());
        assertEquals(1, store.searchByPriceRange(30000.0, 40000.0).size());
        assertEquals(1, store.searchByColor(PhoneColor.BLUE).size());
    }
}
