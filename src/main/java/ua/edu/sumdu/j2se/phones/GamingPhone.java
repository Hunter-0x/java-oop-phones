package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Ігровий смартфон — похідний клас від SmartPhone.
 */
public class GamingPhone extends SmartPhone {

    private int refreshRateHz;
    private boolean hasActiveCooling;

    /**
     * Створює ігровий смартфон із перевіркою параметрів.
     */
    public GamingPhone(String brand, String model, double price, int batteryMah,
                       PhoneColor color, String osName, int storageGb, int cameraMp,
                       int refreshRateHz, boolean hasActiveCooling) {
        super(brand, model, price, batteryMah, color, osName, storageGb, cameraMp);
        setRefreshRateHz(refreshRateHz);
        this.hasActiveCooling = hasActiveCooling;
    }

    @Override
    public String getDeviceType() {
        return "Ігровий смартфон";
    }

    public int getRefreshRateHz() {
        return refreshRateHz;
    }

    public void setRefreshRateHz(int refreshRateHz) {
        if (refreshRateHz < 60 || refreshRateHz > 240) {
            throw new IllegalArgumentException("Частота екрана має бути в межах 60..240 Гц.");
        }
        this.refreshRateHz = refreshRateHz;
    }

    public boolean isHasActiveCooling() {
        return hasActiveCooling;
    }

    public void setHasActiveCooling(boolean hasActiveCooling) {
        this.hasActiveCooling = hasActiveCooling;
    }

    @Override
    public String toString() {
        return super.toString() + " [екран=" + refreshRateHz
                + " Гц, активне охолодження=" + (hasActiveCooling ? "так" : "ні") + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GamingPhone) || !super.equals(o)) {
            return false;
        }
        GamingPhone that = (GamingPhone) o;
        return refreshRateHz == that.refreshRateHz && hasActiveCooling == that.hasActiveCooling;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), refreshRateHz, hasActiveCooling);
    }
}
