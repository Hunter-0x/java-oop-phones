package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Модель мобільного телефону з перевіркою вхідних даних.
 */
public class Phone {

    private static int createdCount = 0;

    private String brand;
    private String model;
    private double price;
    private int storageGb;
    private int batteryMah;

    /**
     * Створює телефон і перевіряє коректність параметрів.
     *
     * @throws IllegalArgumentException якщо будь-який параметр некоректний
     */
    public Phone(String brand, String model, double price, int storageGb, int batteryMah) {
        setBrand(brand);
        setModel(model);
        setPrice(price);
        setStorageGb(storageGb);
        setBatteryMah(batteryMah);
        createdCount++;
    }

    /**
     * Конструктор копіювання.
     */
    public Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Об'єкт для копіювання не може бути null.");
        }
        this.brand = other.brand;
        this.model = other.model;
        this.price = other.price;
        this.storageGb = other.storageGb;
        this.batteryMah = other.batteryMah;
        createdCount++;
    }

    /**
     * Повертає кількість створених об'єктів Phone.
     */
    public static int getCreatedCount() {
        return createdCount;
    }

    public String getBrand() {
        return brand;
    }

    /**
     * Задає бренд телефону.
     */
    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Бренд не може бути порожнім.");
        }
        this.brand = brand.trim();
    }

    public String getModel() {
        return model;
    }

    /**
     * Задає модель телефону.
     */
    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Модель не може бути порожньою.");
        }
        this.model = model.trim();
    }

    public double getPrice() {
        return price;
    }

    /**
     * Задає ціну телефону (має бути більше 0).
     */
    public void setPrice(double price) {
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Ціна має бути додатним числом.");
        }
        this.price = price;
    }

    public int getStorageGb() {
        return storageGb;
    }

    /**
     * Задає обсяг пам'яті в ГБ (має бути більше 0).
     */
    public void setStorageGb(int storageGb) {
        if (storageGb <= 0) {
            throw new IllegalArgumentException("Обсяг пам'яті має бути більшим за 0 ГБ.");
        }
        this.storageGb = storageGb;
    }

    public int getBatteryMah() {
        return batteryMah;
    }

    /**
     * Задає ємність акумулятора в мА·год (не менше 500).
     */
    public void setBatteryMah(int batteryMah) {
        if (batteryMah < 500) {
            throw new IllegalArgumentException("Ємність батареї має бути не менше 500 мА·год.");
        }
        this.batteryMah = batteryMah;
    }

    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model
                + "', price=" + price + " грн, storage=" + storageGb
                + " ГБ, battery=" + batteryMah + " мА·год}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Phone phone = (Phone) o;
        return Double.compare(phone.price, price) == 0
                && storageGb == phone.storageGb
                && batteryMah == phone.batteryMah
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, price, storageGb, batteryMah);
    }
}
