package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер для демонстрації статичних членів, конструктора копіювання, агрегації та enum.
 */
public class PhoneApp {

    /**
     * Точка входу в програму.
     */
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("Практична робота №6 — Варіант 3 (Phone)");
        System.out.println("Виконав: Свистюр Дмитро Сергійович, група ІН-42/2");
        System.out.println("====================================================");

        ArrayList<Phone> phones = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createPhone(scanner, phones);
                    break;
                case "2":
                    copyLastPhone(phones);
                    break;
                case "3":
                    printPhones(phones);
                    break;
                case "4":
                    System.out.println("Усього створено об'єктів Phone (static): " + Phone.getCreatedCount());
                    break;
                case "5":
                    running = false;
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Оберіть пункт від 1 до 5.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nМеню:");
        System.out.println("1. Створити новий телефон");
        System.out.println("2. Створити копію останнього телефону");
        System.out.println("3. Показати всі телефони");
        System.out.println("4. Показати кількість створених об'єктів (static)");
        System.out.println("5. Завершити роботу");
        System.out.print("Ваш вибір: ");
    }

    private static void createPhone(Scanner scanner, ArrayList<Phone> phones) {
        try {
            String makerName = readLine(scanner, "Виробник (назва): ");
            String country = readLine(scanner, "Країна виробника: ");
            Manufacturer manufacturer = new Manufacturer(makerName, country);

            String model = readLine(scanner, "Модель: ");
            double price = readDouble(scanner, "Ціна (грн): ");
            int storageGb = readInt(scanner, "Пам'ять (ГБ): ");
            int batteryMah = readInt(scanner, "Батарея (мА·год): ");
            PhoneColor color = readColor(scanner);

            Phone phone = new Phone(manufacturer, model, price, storageGb, batteryMah, color);
            phones.add(phone);
            System.out.println("Додано: " + phone);
            System.out.println("Лічильник створених Phone: " + Phone.getCreatedCount());
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка: " + ex.getMessage());
        }
    }

    private static void copyLastPhone(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Немає об'єктів для копіювання.");
            return;
        }
        Phone last = phones.get(phones.size() - 1);
        Phone copy = new Phone(last);
        phones.add(copy);
        System.out.println("Створено копію: " + copy);
        System.out.println("equals(оригінал): " + copy.equals(last) + ", різні посилання: " + (copy != last));
        System.out.println("Лічильник створених Phone: " + Phone.getCreatedCount());
    }

    private static void printPhones(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i));
        }
    }

    private static PhoneColor readColor(Scanner scanner) {
        PhoneColor[] values = PhoneColor.values();
        while (true) {
            System.out.println("Оберіть колір:");
            for (int i = 0; i < values.length; i++) {
                System.out.println("  " + (i + 1) + ". " + values[i].name() + " (" + values[i].getTitle() + ")");
            }
            System.out.print("Номер кольору: ");
            String line = scanner.nextLine().trim();
            try {
                int idx = Integer.parseInt(line) - 1;
                if (idx >= 0 && idx < values.length) {
                    return values[idx];
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Помилка: введіть число від 1 до " + values.length + ".");
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Помилка: введіть число.");
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Помилка: введіть ціле число.");
            }
        }
    }
}
