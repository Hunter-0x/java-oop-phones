package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Модель мобільного телефону з агрегацією виробника, кольором enum та лічильником екземплярів.
 */
public class Phone {

    private static int createdCount = 0;

    private Manufacturer manufacturer;
    private String model;
    private double price;
    private int storageGb;
    private int batteryMah;
    private PhoneColor color;

    /**
     * Створює телефон і перевіряє коректність параметрів.
     */
    public Phone(Manufacturer manufacturer, String model, double price,
                 int storageGb, int batteryMah, PhoneColor color) {
        setManufacturer(manufacturer);
        setModel(model);
        setPrice(price);
        setStorageGb(storageGb);
        setBatteryMah(batteryMah);
        setColor(color);
        createdCount++;
    }

    /**
     * Конструктор копіювання.
     */
    public Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Об'єкт для копіювання не може бути null.");
        }
        this.manufacturer = new Manufacturer(other.manufacturer);
        this.model = other.model;
        this.price = other.price;
        this.storageGb = other.storageGb;
        this.batteryMah = other.batteryMah;
        this.color = other.color;
        createdCount++;
    }

    /**
     * Повертає кількість створених об'єктів Phone.
     */
    public static int getCreatedCount() {
        return createdCount;
    }

    public Manufacturer getManufacturer() {
        return new Manufacturer(manufacturer);
    }

    public void setManufacturer(Manufacturer manufacturer) {
        if (manufacturer == null) {
            throw new IllegalArgumentException("Виробник не може бути null.");
        }
        this.manufacturer = new Manufacturer(manufacturer);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Модель не може бути порожньою.");
        }
        this.model = model.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Ціна має бути додатним числом.");
        }
        this.price = price;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public void setStorageGb(int storageGb) {
        if (storageGb <= 0) {
            throw new IllegalArgumentException("Обсяг пам'яті має бути більшим за 0 ГБ.");
        }
        this.storageGb = storageGb;
    }

    public int getBatteryMah() {
        return batteryMah;
    }

    public void setBatteryMah(int batteryMah) {
        if (batteryMah < 500) {
            throw new IllegalArgumentException("Ємність батареї має бути не менше 500 мА·год.");
        }
        this.batteryMah = batteryMah;
    }

    public PhoneColor getColor() {
        return color;
    }

    public void setColor(PhoneColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Колір не може бути null.");
        }
        this.color = color;
    }

    @Override
    public String toString() {
        return "Phone{manufacturer=" + manufacturer + ", model='" + model
                + "', color=" + color + ", price=" + price
                + " грн, storage=" + storageGb + " ГБ, battery=" + batteryMah + " мА·год}";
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
                && Objects.equals(manufacturer, phone.manufacturer)
                && Objects.equals(model, phone.model)
                && color == phone.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(manufacturer, model, price, storageGb, batteryMah, color);
    }
}
