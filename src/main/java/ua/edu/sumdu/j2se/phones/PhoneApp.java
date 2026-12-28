package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Консольний драйвер для демонстрації успадкування та поліморфізму.
 */
public class PhoneApp {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("Практична робота №7 — Успадкування та поліморфізм");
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
                    createBasePhone(scanner, phones);
                    break;
                case "2":
                    createSmartPhone(scanner, phones);
                    break;
                case "3":
                    createKeypadPhone(scanner, phones);
                    break;
                case "4":
                    printPhones(phones);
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
        System.out.println("1. Додати звичайний телефон (Phone)");
        System.out.println("2. Додати смартфон (SmartPhone)");
        System.out.println("3. Додати кнопковий телефон (KeypadPhone)");
        System.out.println("4. Вивести всі пристрої (поліморфізм)");
        System.out.println("5. Завершити роботу");
        System.out.print("Ваш вибір: ");
    }

    private static void createBasePhone(Scanner scanner, ArrayList<Phone> phones) {
        try {
            String brand = readLine(scanner, "Бренд: ");
            String model = readLine(scanner, "Модель: ");
            double price = readDouble(scanner, "Ціна (грн): ");
            int battery = readInt(scanner, "Батарея (мА·год): ");
            PhoneColor color = readColor(scanner);

            Phone phone = new Phone(brand, model, price, battery, color);
            phones.add(phone);
            System.out.println("Додано: " + phone);
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка: " + ex.getMessage());
        }
    }

    private static void createSmartPhone(Scanner scanner, ArrayList<Phone> phones) {
        try {
            String brand = readLine(scanner, "Бренд: ");
            String model = readLine(scanner, "Модель: ");
            double price = readDouble(scanner, "Ціна (грн): ");
            int battery = readInt(scanner, "Батарея (мА·год): ");
            PhoneColor color = readColor(scanner);
            String osName = readLine(scanner, "ОС (Android/iOS): ");
            int storageGb = readInt(scanner, "Пам'ять (ГБ): ");
            int cameraMp = readInt(scanner, "Камера (МП): ");

            Phone phone = new SmartPhone(brand, model, price, battery, color, osName, storageGb, cameraMp);
            phones.add(phone);
            System.out.println("Додано: " + phone);
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка: " + ex.getMessage());
        }
    }

    private static void createKeypadPhone(Scanner scanner, ArrayList<Phone> phones) {
        try {
            String brand = readLine(scanner, "Бренд: ");
            String model = readLine(scanner, "Модель: ");
            double price = readDouble(scanner, "Ціна (грн): ");
            int battery = readInt(scanner, "Батарея (мА·год): ");
            PhoneColor color = readColor(scanner);
            int simCount = readInt(scanner, "Кількість SIM (1-4): ");
            boolean flashlight = readBoolean(scanner, "Є ліхтарик? (y/n): ");

            Phone phone = new KeypadPhone(brand, model, price, battery, color, simCount, flashlight);
            phones.add(phone);
            System.out.println("Додано: " + phone);
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка: " + ex.getMessage());
        }
    }

    private static void printPhones(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Колекція порожня.");
            return;
        }
        System.out.println("\nУсі пристрої в колекції (" + phones.size() + " шт.):");
        for (int i = 0; i < phones.size(); i++) {
            Phone item = phones.get(i);
            System.out.println((i + 1) + ". [" + item.getDeviceType() + "] " + item.toString());
        }
    }

    private static PhoneColor readColor(Scanner scanner) {
        PhoneColor[] values = PhoneColor.values();
        while (true) {
            System.out.print("Колір (1-Чорний, 2-Білий, 3-Синій, 4-Зелений, 5-Титан): ");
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

    private static boolean readBoolean(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim().toLowerCase();
        return line.equals("y") || line.equals("yes") || line.equals("т") || line.equals("так");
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
