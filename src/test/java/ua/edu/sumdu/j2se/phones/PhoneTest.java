package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Test
    void shouldSupportPolymorphismInArrayList() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new Phone("Nokia", "Classic", 1500.0, 1200, PhoneColor.BLACK));
        list.add(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        list.add(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));

        assertEquals("Звичайний телефон", list.get(0).getDeviceType());
        assertEquals("Смартфон", list.get(1).getDeviceType());
        assertEquals("Кнопковий телефон", list.get(2).getDeviceType());
        assertTrue(list.get(1).toString().contains("Android"));
        assertTrue(list.get(2).toString().contains("SIM=2"));
    }

    @Test
    void shouldValidateDerivedFields() {
        assertThrows(IllegalArgumentException.class,
                () -> new SmartPhone("Apple", "iPhone", 35000.0, 3300, PhoneColor.WHITE, "", 128, 48));
        assertThrows(IllegalArgumentException.class,
                () -> new KeypadPhone("Nokia", "105", 900.0, 1000, PhoneColor.BLACK, 0, true));
    }
}
