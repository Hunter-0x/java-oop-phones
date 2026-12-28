package ua.edu.sumdu.j2se.phones;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Test
    void shouldCreateValidPhone() {
        Phone phone = new Phone("Samsung", "Galaxy S24", 34999.0, 256, 4000);
        assertEquals("Samsung", phone.getBrand());
        assertEquals("Galaxy S24", phone.getModel());
        assertEquals(34999.0, phone.getPrice());
        assertEquals(256, phone.getStorageGb());
        assertEquals(4000, phone.getBatteryMah());
    }

    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        Phone phone = new Phone("Apple", "iPhone 15", 38499.0, 128, 3349);

        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(-100.0));
        assertThrows(IllegalArgumentException.class, () -> phone.setStorageGb(0));
        assertThrows(IllegalArgumentException.class, () -> phone.setBatteryMah(200));
        assertThrows(IllegalArgumentException.class, () -> phone.setBrand("   "));
    }

    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("", "Model", 10000.0, 128, 4000));
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("Xiaomi", null, 10000.0, 128, 4000));
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("Xiaomi", "Redmi", -500.0, 128, 4000));
    }
}
