package ua.edu.sumdu.j2se.phones;

/**
 * Власний виняток для некоректних значень полів об'єктів.
 */
public class InvalidFieldValueException extends IllegalArgumentException {

    public InvalidFieldValueException(String message) {
        super(message);
    }
}
