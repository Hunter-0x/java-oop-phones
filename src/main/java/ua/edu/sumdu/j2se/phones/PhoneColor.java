package ua.edu.sumdu.j2se.phones;

/**
 * Доступні кольори корпусу телефону.
 */
public enum PhoneColor {
    BLACK("Чорний"),
    WHITE("Білий"),
    BLUE("Синій"),
    GREEN("Зелений"),
    TITANIUM("Титан");

    private final String title;

    PhoneColor(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title;
    }
}
