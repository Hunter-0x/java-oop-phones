package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Модель мобільного телефону.
 */
public class Phone {

    private String brand;
    private String model;
    private double price;
    private int storageGb;
    private int batteryMah;

    /**
     * Створює телефон із заданими параметрами.
     */
    public Phone(String brand, String model, double price, int storageGb, int batteryMah) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.storageGb = storageGb;
        this.batteryMah = batteryMah;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public void setStorageGb(int storageGb) {
        this.storageGb = storageGb;
    }

    public int getBatteryMah() {
        return batteryMah;
    }

    public void setBatteryMah(int batteryMah) {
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
