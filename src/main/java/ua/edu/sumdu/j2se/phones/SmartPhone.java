package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Смартфон — похідний клас від Phone.
 */
public class SmartPhone extends Phone {

    private String osName;
    private int storageGb;
    private int cameraMp;

    /**
     * Створює смартфон із перевіркою параметрів.
     */
    public SmartPhone(String brand, String model, double price, int batteryMah,
                      PhoneColor color, String osName, int storageGb, int cameraMp) {
        super(brand, model, price, batteryMah, color);
        setOsName(osName);
        setStorageGb(storageGb);
        setCameraMp(cameraMp);
    }

    @Override
    public String getDeviceType() {
        return "Смартфон";
    }

    public String getOsName() {
        return osName;
    }

    public void setOsName(String osName) {
        if (osName == null || osName.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва ОС не може бути порожньою.");
        }
        this.osName = osName.trim();
    }

    public int getStorageGb() {
        return storageGb;
    }

    public void setStorageGb(int storageGb) {
        if (storageGb <= 0) {
            throw new IllegalArgumentException("Пам'ять має бути більшою за 0 ГБ.");
        }
        this.storageGb = storageGb;
    }

    public int getCameraMp() {
        return cameraMp;
    }

    public void setCameraMp(int cameraMp) {
        if (cameraMp <= 0) {
            throw new IllegalArgumentException("Роздільна здатність камери має бути більшою за 0 МП.");
        }
        this.cameraMp = cameraMp;
    }

    @Override
    public String toString() {
        return super.toString() + " [OS='" + osName + "', storage=" + storageGb
                + " ГБ, camera=" + cameraMp + " МП]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SmartPhone) || !super.equals(o)) {
            return false;
        }
        SmartPhone that = (SmartPhone) o;
        return storageGb == that.storageGb
                && cameraMp == that.cameraMp
                && Objects.equals(osName, that.osName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), osName, storageGb, cameraMp);
    }
}
