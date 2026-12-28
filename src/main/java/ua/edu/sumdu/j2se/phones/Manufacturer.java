package ua.edu.sumdu.j2se.phones;

import java.util.Objects;

/**
 * Виробник телефону (клас для агрегації в Phone).
 */
public class Manufacturer {

    private String name;
    private String country;

    /**
     * Створює виробника із перевіркою полів.
     */
    public Manufacturer(String name, String country) {
        setName(name);
        setCountry(country);
    }

    /**
     * Конструктор копіювання.
     */
    public Manufacturer(Manufacturer other) {
        if (other == null) {
            throw new IllegalArgumentException("Виробник для копіювання не може бути null.");
        }
        this.name = other.name;
        this.country = other.country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва виробника не може бути порожньою.");
        }
        this.name = name.trim();
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Країна виробника не може бути порожньою.");
        }
        this.country = country.trim();
    }

    @Override
    public String toString() {
        return name + " (" + country + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Manufacturer that = (Manufacturer) o;
        return Objects.equals(name, that.name) && Objects.equals(country, that.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, country);
    }
}
