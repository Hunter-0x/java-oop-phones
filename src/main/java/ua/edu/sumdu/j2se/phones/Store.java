package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.UUID;

/**
 * Магазин телефонів: агрегує колекцію Phone та обліковує кількість через Integer.
 */
public class Store {

    private String name;
    private String address;
    private final ArrayList<Phone> phones;
    private final ArrayList<Integer> quantities;

    public Store(String name, String address) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва магазину не може бути порожньою.");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Адреса магазину не може бути порожньою.");
        }
        this.name = name.trim();
        this.address = address.trim();
        this.phones = new ArrayList<>();
        this.quantities = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getUniqueCount() {
        return phones.size();
    }

    public ArrayList<Phone> getPhones() {
        return new ArrayList<>(phones);
    }

    public int getQuantityAt(int index) {
        return quantities.get(index).intValue();
    }

    public int getQuantityOf(Phone ph) {
        int idx = phones.indexOf(ph);
        if (idx == -1) {
            return 0;
        }
        return quantities.get(idx).intValue();
    }

    /**
     * Додає телефон із кількістю. Якщо такий телефон уже є — збільшує його кількість.
     */
    public void addNewPhone(Phone ph, int quantity) {
        if (ph == null) {
            throw new InvalidFieldValueException("Об'єкт Phone не може бути null.");
        }
        if (quantity <= 0) {
            throw new InvalidFieldValueException("Кількість має бути більшою за 0.");
        }

        int existingIndex = phones.indexOf(ph);
        if (existingIndex >= 0) {
            Integer current = quantities.get(existingIndex);
            quantities.set(existingIndex, Integer.valueOf(current.intValue() + quantity));
        } else {
            phones.add(ph);
            quantities.add(Integer.valueOf(quantity));
        }
    }

    /**
     * Пошук за брендом без зміни колекції магазину.
     */
    public ArrayList<Phone> searchByBrand(String brand) {
        ArrayList<Phone> result = new ArrayList<>();
        if (brand == null || brand.trim().isEmpty()) {
            return result;
        }
        String target = brand.trim().toLowerCase();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getBrand().toLowerCase().contains(target)) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Пошук за діапазоном цін без зміни колекції магазину.
     */
    public ArrayList<Phone> searchByPriceRange(double minPrice, double maxPrice) {
        ArrayList<Phone> result = new ArrayList<>();
        if (minPrice > maxPrice) {
            return result;
        }
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getPrice() >= minPrice && phone.getPrice() <= maxPrice) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Пошук за кольором без зміни колекції магазину.
     */
    public ArrayList<Phone> searchByColor(PhoneColor color) {
        ArrayList<Phone> result = new ArrayList<>();
        if (color == null) {
            return result;
        }
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getColor() == color) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Шукає об'єкт у колекції за рядковим UUID. Кидає IllegalArgumentException при некоректному форматі UUID.
     */
    public Phone findByUuid(String uuidText) {
        if (uuidText == null || uuidText.trim().isEmpty()) {
            throw new IllegalArgumentException("UUID не може бути порожнім.");
        }
        UUID target = UUID.fromString(uuidText.trim());
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (target.equals(phone.getUuid())) {
                return phone;
            }
        }
        return null;
    }

    /**
     * Замінює існуючий об'єкт у колекції на оновлений (зберігаючи кількість).
     * Кидає ObjectNotFoundException, якщо об'єкт відсутній у магазині.
     */
    public boolean update(Phone existingObject, Phone newObject) {
        if (existingObject == null || newObject == null) {
            throw new InvalidFieldValueException("Об'єкти для оновлення не можуть бути null.");
        }
        int index = phones.indexOf(existingObject);
        if (index < 0) {
            throw new ObjectNotFoundException("Об'єкт для оновлення не знайдено у магазині: " + existingObject.toShortString());
        }
        phones.set(index, newObject);
        return true;
    }

    /**
     * Видаляє об'єкт та його кількість із колекції магазину.
     * Кидає ObjectNotFoundException, якщо об'єкт відсутній у магазині.
     */
    public boolean delete(Phone existingObject) {
        if (existingObject == null) {
            throw new InvalidFieldValueException("Об'єкт для видалення не може бути null.");
        }
        int index = phones.indexOf(existingObject);
        if (index < 0) {
            throw new ObjectNotFoundException("Об'єкт для видалення не знайдено у магазині: " + existingObject.toShortString());
        }
        phones.remove(index);
        quantities.remove(index);
        return true;
    }
}
