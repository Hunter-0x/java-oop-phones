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
        store.addNewPhone(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50), 2);
        store.addNewPhone(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true), 5);
        store.addNewPhone(new RuggedPhone("Nokia", "XR21", 12999.0, 4800, PhoneColor.GREEN, 2, true, "IP68", 1.8), 1);

        assertEquals(2, store.searchByBrand("Nokia").size());
        assertEquals(1, store.searchByPriceRange(30000.0, 40000.0).size());
        assertEquals(1, store.searchByColor(PhoneColor.BLUE).size());
    }

    @Test
    void shouldFindPhoneByUuidAndHandleInvalidFormat() {
        Store store = new Store("TechStore", "Суми");
        Phone phone = new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50);
        store.addNewPhone(phone, 1);

        assertNotNull(phone.getUuid());
        assertSame(phone, store.findByUuid(phone.getUuid().toString()));
        assertNull(store.findByUuid("00000000-0000-0000-0000-000000000000"));
        assertThrows(IllegalArgumentException.class, () -> store.findByUuid("not-a-uuid"));
    }

    @Test
    void shouldUpdateAndDeletePhonesInStore() {
        Store store = new Store("TechStore", "Суми");
        Phone original = new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50);
        Phone updated = new SmartPhone("Samsung", "Galaxy S24 Ultra", 49999.0, 5000, PhoneColor.BLACK, "Android", 512, 200);
        Phone missing = new KeypadPhone("Nokia", "105", 900.0, 1000, PhoneColor.BLACK, 1, true);

        store.addNewPhone(original, 3);
        assertTrue(store.update(original, updated));
        assertThrows(ObjectNotFoundException.class, () -> store.update(missing, updated));
        assertEquals(3, store.getQuantityOf(updated));

        assertTrue(store.delete(updated));
        assertThrows(ObjectNotFoundException.class, () -> store.delete(updated));
        assertEquals(0, store.getUniqueCount());
    }
}
