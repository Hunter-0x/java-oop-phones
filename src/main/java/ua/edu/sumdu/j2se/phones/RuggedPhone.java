package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Захищений кнопковий телефон — похідний клас від KeypadPhone.
 */
public class RuggedPhone extends KeypadPhone {

    private String ipRating;
    private double dropHeightMeters;

    /**
     * Створює захищений телефон із перевіркою параметрів.
     */
    public RuggedPhone(String brand, String model, double price, int batteryMah,
                       PhoneColor color, int simCount, boolean hasFlashlight,
                       String ipRating, double dropHeightMeters) {
        super(brand, model, price, batteryMah, color, simCount, hasFlashlight);
        setIpRating(ipRating);
        setDropHeightMeters(dropHeightMeters);
    }

    @Override
    public String getDeviceType() {
        return "Захищений телефон";
    }

    public String getIpRating() {
        return ipRating;
    }

    public void setIpRating(String ipRating) {
        if (ipRating == null || ipRating.trim().isEmpty()) {
            throw new IllegalArgumentException("Ступінь захисту IP не може бути порожнім.");
        }
        this.ipRating = ipRating.trim().toUpperCase();
    }

    public double getDropHeightMeters() {
        return dropHeightMeters;
    }

    public void setDropHeightMeters(double dropHeightMeters) {
        if (dropHeightMeters <= 0 || dropHeightMeters > 10) {
            throw new IllegalArgumentException("Висота падіння має бути в межах (0; 10] м.");
        }
        this.dropHeightMeters = dropHeightMeters;
    }

    @Override
    public String toString() {
        return super.toString() + " [захист=" + ipRating
                + ", падіння до " + dropHeightMeters + " м]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RuggedPhone) || !super.equals(o)) {
            return false;
        }
        RuggedPhone that = (RuggedPhone) o;
        return Double.compare(that.dropHeightMeters, dropHeightMeters) == 0
                && Objects.equals(ipRating, that.ipRating);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), ipRating, dropHeightMeters);
    }
}
