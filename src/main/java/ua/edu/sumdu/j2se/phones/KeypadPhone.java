package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Кнопковий телефон — похідний клас від Phone.
 */
public class KeypadPhone extends Phone {

    private int simCount;
    private boolean hasFlashlight;

    /**
     * Створює кнопковий телефон із перевіркою параметрів.
     */
    public KeypadPhone(String brand, String model, double price, int batteryMah,
                       PhoneColor color, int simCount, boolean hasFlashlight) {
        super(brand, model, price, batteryMah, color);
        setSimCount(simCount);
        this.hasFlashlight = hasFlashlight;
    }

    @Override
    public String getDeviceType() {
        return "Кнопковий телефон";
    }

    public int getSimCount() {
        return simCount;
    }

    public void setSimCount(int simCount) {
        if (simCount < 1 || simCount > 4) {
            throw new IllegalArgumentException("Кількість SIM-карт має бути від 1 до 4.");
        }
        this.simCount = simCount;
    }

    public boolean isHasFlashlight() {
        return hasFlashlight;
    }

    public void setHasFlashlight(boolean hasFlashlight) {
        this.hasFlashlight = hasFlashlight;
    }

    @Override
    public String toString() {
        return super.toString() + " [SIM=" + simCount
                + ", ліхтарик=" + (hasFlashlight ? "так" : "ні") + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof KeypadPhone) || !super.equals(o)) {
            return false;
        }
        KeypadPhone that = (KeypadPhone) o;
        return simCount == that.simCount && hasFlashlight == that.hasFlashlight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), simCount, hasFlashlight);
    }
}
