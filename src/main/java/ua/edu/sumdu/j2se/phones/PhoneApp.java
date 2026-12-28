package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Консольний драйвер для роботи зі списком телефонів.
 */
public class PhoneApp {

    /**
     * Точка входу в програму.
     */
    public static void main(String[] args) {
        ArrayList<Phone> phones = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Облік телефонів (Практична робота №5)");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createPhone(scanner, phones);
                    break;
                case "2":
                    printPhones(phones);
                    break;
                case "3":
                    running = false;
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Невідомий пункт меню. Оберіть 1, 2 або 3.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nМеню:");
        System.out.println("1. Створити новий об'єкт");
        System.out.println("2. Вивести інформацію про всі об'єкти");
        System.out.println("3. Завершити роботу");
        System.out.print("Ваш вибір: ");
    }

    private static void createPhone(Scanner scanner, ArrayList<Phone> phones) {
        try {
            String brand = readLine(scanner, "Бренд: ");
            String model = readLine(scanner, "Модель: ");
            double price = readDouble(scanner, "Ціна (грн): ");
            int storageGb = readInt(scanner, "Пам'ять (ГБ): ");
            int batteryMah = readInt(scanner, "Батарея (мА·год): ");

            Phone phone = new Phone(brand, model, price, storageGb, batteryMah);
            phones.add(phone);
            System.out.println("Додано: " + phone);
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка створення об'єкта: " + ex.getMessage());
        }
    }

    private static void printPhones(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список телефонів порожній.");
            return;
        }
        System.out.println("\nУсього телефонів: " + phones.size());
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i));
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
            if (line.isEmpty()) {
                System.out.println("Помилка: рядок порожній. Спробуйте ще раз.");
                continue;
            }
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Помилка: '" + line + "' не є числом.");
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Помилка: рядок порожній. Спробуйте ще раз.");
                continue;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Помилка: '" + line + "' не є цілим числом.");
            }
        }
    }
}
