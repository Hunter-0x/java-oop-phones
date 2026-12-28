package ua.edu.sumdu.j2se.phones;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomExceptionsTest {

    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingPhone() {
        Store store = new Store("TechStore", "Суми");
        Phone phone = new KeypadPhone("Nokia", "105", 900.0, 1000, PhoneColor.BLACK, 1, true);

        assertThrows(ObjectNotFoundException.class, () -> store.delete(phone));
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenUpdatingNonExistingPhone() {
        Store store = new Store("TechStore", "Суми");
        Phone existing = new KeypadPhone("Nokia", "105", 900.0, 1000, PhoneColor.BLACK, 1, true);
        Phone updated = new KeypadPhone("Nokia", "110", 1100.0, 1100, PhoneColor.BLUE, 2, true);

        assertThrows(ObjectNotFoundException.class, () -> store.update(existing, updated));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionOnInvalidPhoneData() {
        assertThrows(InvalidFieldValueException.class,
                () -> new SmartPhone("", "Galaxy", 10000.0, 4000, PhoneColor.BLACK, "Android", 128, 50));

        Phone phone = new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.BLACK, "Android", 256, 50);
        assertThrows(InvalidFieldValueException.class, () -> phone.setPrice(-10.0));
        assertThrows(InvalidFieldValueException.class, () -> phone.setBatteryMah(100));
        assertThrows(InvalidFieldValueException.class, () -> phone.setColor(null));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionOnInvalidStoreQuantity() {
        Store store = new Store("TechStore", "Суми");
        Phone phone = new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true);

        assertThrows(InvalidFieldValueException.class, () -> store.addNewPhone(phone, 0));
        assertThrows(InvalidFieldValueException.class, () -> store.addNewPhone(null, 2));
    }
}
