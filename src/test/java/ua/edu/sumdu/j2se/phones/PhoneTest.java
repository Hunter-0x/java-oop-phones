package ua.edu.sumdu.j2se.phones;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Test
    void shouldCreatePhoneWithAggregationAndEnum() {
        int before = Phone.getCreatedCount();
        Manufacturer samsung = new Manufacturer("Samsung", "Південна Корея");
        Phone phone = new Phone(samsung, "Galaxy S24", 34999.0, 256, 4000, PhoneColor.TITANIUM);

        assertEquals("Samsung", phone.getManufacturer().getName());
        assertEquals(PhoneColor.TITANIUM, phone.getColor());
        assertEquals(before + 1, Phone.getCreatedCount());
    }

    @Test
    void shouldCopyPhoneIndependently() {
        int before = Phone.getCreatedCount();
        Manufacturer apple = new Manufacturer("Apple", "США");
        Phone original = new Phone(apple, "iPhone 15", 38499.0, 128, 3349, PhoneColor.BLUE);
        Phone copy = new Phone(original);

        assertEquals(original, copy);
        assertNotSame(original, copy);
        assertEquals(before + 2, Phone.getCreatedCount());
    }

    @Test
    void shouldThrowOnInvalidValues() {
        Manufacturer xiaomi = new Manufacturer("Xiaomi", "Китай");
        Phone phone = new Phone(xiaomi, "Redmi Note 13", 9999.0, 128, 5000, PhoneColor.BLACK);

        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(-1.0));
        assertThrows(IllegalArgumentException.class, () -> phone.setColor(null));
        assertThrows(IllegalArgumentException.class, () -> phone.setManufacturer(null));
        assertThrows(IllegalArgumentException.class, () -> new Phone(null));
    }
}
