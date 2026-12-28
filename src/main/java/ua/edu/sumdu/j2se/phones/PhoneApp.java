package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Консольний драйвер із завантаженням даних із файлу на старті та збереженням при виході.
 */
public class PhoneApp {

    private static final String TXT_FILE = "input.txt";
    private static final String JSON_FILE = "input.json";

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("Практична робота №9 — Збереження ієрархії у файлах");
        System.out.println("Виконав: Свистюр Дмитро Сергійович, група ІН-42/2");
        System.out.println("====================================================");

        ArrayList<Phone> phones = PhoneFileStorage.loadFromFile(TXT_FILE);
        System.out.println("Завантажено об'єктів з " + TXT_FILE + ": " + phones.size());

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleCreateSubmenu(scanner, phones);
                    break;
                case "2":
                    printPhones(phones);
                    break;
                case "3":
                    phones = PhoneJsonStorage.loadFromJson(JSON_FILE);
                    System.out.println("Завантажено об'єктів з " + JSON_FILE + ": " + phones.size());
                    break;
                case "4":
                    PhoneFileStorage.saveToFile(phones, TXT_FILE);
                    PhoneJsonStorage.saveToJson(phones, JSON_FILE);
                    System.out.println("Дані збережено у " + TXT_FILE + " та " + JSON_FILE + ". Роботу завершено.");
                    running = false;
                    break;
                default:
                    System.out.println("Невідомий пункт меню. Оберіть 1–4.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\nГоловне меню:");
        System.out.println("1. Створити новий об'єкт");
        System.out.println("2. Вивести інформацію про всі об'єкти");
        System.out.println("3. Перезавантажити колекцію з input.json");
        System.out.println("4. Зберегти дані (input.txt + input.json) і вийти");
        System.out.print("Ваш вибір: ");
    }

    private static void handleCreateSubmenu(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\nОберіть тип об'єкта:");
        System.out.println("1. Звичайний телефон (Phone)");
        System.out.println("2. Смартфон (SmartPhone)");
        System.out.println("3. Ігровий смартфон (GamingPhone)");
        System.out.println("4. Кнопковий телефон (KeypadPhone)");
        System.out.println("5. Захищений телефон (RuggedPhone)");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");

        String typeChoice = scanner.nextLine().trim();
        if (typeChoice.equals("0")) {
            return;
        }

        try {
            Phone created = createByType(typeChoice, scanner);
            if (created != null) {
                phones.add(created);
                System.out.println("Додано: " + created);
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка створення об'єкта: " + ex.getMessage());
        }
    }

    private static Phone createByType(String typeChoice, Scanner scanner) {
        if (!typeChoice.equals("1") && !typeChoice.equals("2") && !typeChoice.equals("3")
                && !typeChoice.equals("4") && !typeChoice.equals("5")) {
            System.out.println("Невідомий тип пристрою.");
            return null;
        }

        String brand = readLine(scanner, "Бренд: ");
        String model = readLine(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна (грн): ");
        int battery = readInt(scanner, "Батарея (мА·год): ");
        PhoneColor color = readColor(scanner);

        switch (typeChoice) {
            case "1":
                return new Phone(brand, model, price, battery, color);
            case "2": {
                String os = readLine(scanner, "ОС: ");
                int storage = readInt(scanner, "Пам'ять (ГБ): ");
                int camera = readInt(scanner, "Камера (МП): ");
                return new SmartPhone(brand, model, price, battery, color, os, storage, camera);
            }
            case "3": {
                String os = readLine(scanner, "ОС: ");
                int storage = readInt(scanner, "Пам'ять (ГБ): ");
                int camera = readInt(scanner, "Камера (МП): ");
                int hz = readInt(scanner, "Частота екрана (60-240 Гц): ");
                boolean cooling = readBoolean(scanner, "Активне охолодження? (y/n): ");
                return new GamingPhone(brand, model, price, battery, color, os, storage, camera, hz, cooling);
            }
            case "4": {
                int sim = readInt(scanner, "Кількість SIM (1-4): ");
                boolean flashlight = readBoolean(scanner, "Є ліхтарик? (y/n): ");
                return new KeypadPhone(brand, model, price, battery, color, sim, flashlight);
            }
            case "5": {
                int sim = readInt(scanner, "Кількість SIM (1-4): ");
                boolean flashlight = readBoolean(scanner, "Є ліхтарик? (y/n): ");
                String ip = readLine(scanner, "Ступінь захисту (напр. IP68): ");
                double drop = readDouble(scanner, "Висота падіння (м): ");
                return new RuggedPhone(brand, model, price, battery, color, sim, flashlight, ip, drop);
            }
            default:
                return null;
        }
    }

    private static void printPhones(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Колекція порожня.");
            return;
        }
        System.out.println("\nУсі пристрої (" + phones.size() + " шт.):");
        for (int i = 0; i < phones.size(); i++) {
            Phone item = phones.get(i);
            System.out.println((i + 1) + ". " + item.toString());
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
