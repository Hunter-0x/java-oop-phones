package ua.edu.sumdu.j2se.phones;

import java.util.UUID;

/**
 * Контракт для об'єктів, що мають унікальний ідентифікатор UUID.
 */
public interface Identifiable {
    UUID getUuid();
}
