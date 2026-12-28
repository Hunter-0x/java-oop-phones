package ua.edu.sumdu.j2se.phones;

import java.util.Objects;
import java.util.UUID;

/**
 * Абстрактний базовий клас для всіх телефонів із Comparable та Identifiable (UUID).
 */
public abstract class Phone implements Comparable<Phone>, Identifiable {

    private final UUID uuid;
    private String brand;
    private String model;
    private double price;
    private int batteryMah;
    private PhoneColor color;

    public Phone(String brand, String model, double price, int batteryMah, PhoneColor color) {
        this.uuid = UUID.randomUUID();
        setBrand(brand);
        setModel(model);
        setPrice(price);
        setBatteryMah(batteryMah);
        setColor(color);
    }

    public Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Об'єкт для копіювання не може бути null.");
        }
        this.uuid = UUID.randomUUID();
        this.brand = other.brand;
        this.model = other.model;
        this.price = other.price;
        this.batteryMah = other.batteryMah;
        this.color = other.color;
    }

    @Override
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Короткий формат відображення для списку GUI (тип, назва, UUID).
     */
    public String toShortString() {
        return getClass().getSimpleName() + ": " + brand + " " + model + " | UUID: " + uuid;
    }

    /**
     * Повертає тип пристрою (реалізується у кожному конкретному підкласі).
     */
    public abstract String getDeviceType();

    @Override
    public int compareTo(Phone other) {
        if (other == null) {
            return 1;
        }
        int brandCmp = this.brand.compareToIgnoreCase(other.brand);
        if (brandCmp != 0) {
            return brandCmp;
        }
        int modelCmp = this.model.compareToIgnoreCase(other.model);
        if (modelCmp != 0) {
            return modelCmp;
        }
        return Double.compare(this.price, other.price);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidFieldValueException("Бренд не може бути порожнім.");
        }
        this.brand = brand.trim();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new InvalidFieldValueException("Модель не може бути порожньою.");
        }
        this.model = model.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new InvalidFieldValueException("Ціна має бути додатним числом.");
        }
        this.price = price;
    }

    public int getBatteryMah() {
        return batteryMah;
    }

    public void setBatteryMah(int batteryMah) {
        if (batteryMah < 500) {
            throw new InvalidFieldValueException("Ємність батареї має бути не менше 500 мА·год.");
        }
        this.batteryMah = batteryMah;
    }

    public PhoneColor getColor() {
        return color;
    }

    public void setColor(PhoneColor color) {
        if (color == null) {
            throw new InvalidFieldValueException("Колір не може бути null.");
        }
        this.color = color;
    }

    @Override
    public String toString() {
        return getDeviceType() + " {uuid=" + uuid + ", brand='" + brand + "', model='" + model
                + "', color=" + color + ", price=" + price
                + " грн, battery=" + batteryMah + " мА·год}";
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
                && batteryMah == phone.batteryMah
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model)
                && color == phone.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, price, batteryMah, color);
    }
}
