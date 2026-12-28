package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Консольний драйвер з пошуком у колекції (Практична робота №10).
 */
public class PhoneApp {

    private static final String TXT_FILE = "input.txt";
    private static final String JSON_FILE = "input.json";

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("Практична робота №10 — Пошук у колекціях");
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
                    handleSearchSubmenu(scanner, phones);
                    break;
                case "2":
                    handleCreateSubmenu(scanner, phones);
                    break;
                case "3":
                    printPhones(phones);
                    break;
                case "4":
                    PhoneFileStorage.saveToFile(phones, TXT_FILE);
                    PhoneJsonStorage.saveToJson(phones, JSON_FILE);
                    System.out.println("Дані збережено. Роботу завершено.");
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
        System.out.println("1. Пошук об'єкта");
        System.out.println("2. Створити новий об'єкт");
        System.out.println("3. Вивести інформацію про всі об'єкти");
        System.out.println("4. Зберегти дані і вийти");
        System.out.print("Ваш вибір: ");
    }

    private static void handleSearchSubmenu(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\nПошук об'єкта:");
        System.out.println("1. Пошук за брендом");
        System.out.println("2. Пошук за діапазоном цін");
        System.out.println("3. Пошук за кольором");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine().trim();
        ArrayList<Phone> found;

        switch (choice) {
            case "1": {
                String brand = readLine(scanner, "Введіть бренд: ");
                found = searchByBrand(phones, brand);
                printSearchResults(found);
                break;
            }
            case "2": {
                double minPrice = readDouble(scanner, "Мінімальна ціна (грн): ");
                double maxPrice = readDouble(scanner, "Максимальна ціна (грн): ");
                found = searchByPriceRange(phones, minPrice, maxPrice);
                printSearchResults(found);
                break;
            }
            case "3": {
                PhoneColor color = readColor(scanner);
                found = searchByColor(phones, color);
                printSearchResults(found);
                break;
            }
            case "0":
                return;
            default:
                System.out.println("Невідомий критерій пошуку.");
                break;
        }
    }

    /**
     * Шукає телефони за брендом без зміни вхідної колекції.
     */
    public static ArrayList<Phone> searchByBrand(ArrayList<Phone> phones, String brand) {
        ArrayList<Phone> result = new ArrayList<>();
        if (phones == null || brand == null || brand.trim().isEmpty()) {
            return result;
        }
        String target = brand.trim().toLowerCase();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getBrand().toLowerCase().contains(target)) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Шукає телефони у заданому діапазоні цін без зміни вхідної колекції.
     */
    public static ArrayList<Phone> searchByPriceRange(ArrayList<Phone> phones, double minPrice, double maxPrice) {
        ArrayList<Phone> result = new ArrayList<>();
        if (phones == null || minPrice > maxPrice) {
            return result;
        }
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getPrice() >= minPrice && phone.getPrice() <= maxPrice) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Шукає телефони за кольором корпусу без зміни вхідної колекції.
     */
    public static ArrayList<Phone> searchByColor(ArrayList<Phone> phones, PhoneColor color) {
        ArrayList<Phone> result = new ArrayList<>();
        if (phones == null || color == null) {
            return result;
        }
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getColor() == color) {
                result.add(phone);
            }
        }
        return result;
    }

    private static void printSearchResults(ArrayList<Phone> found) {
        if (found.isEmpty()) {
            System.out.println("Жоден об'єкт не відповідає умовам пошуку.");
            return;
        }
        System.out.println("Знайдено об'єктів: " + found.size());
        for (int i = 0; i < found.size(); i++) {
            System.out.println((i + 1) + ". " + found.get(i));
        }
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
            System.out.println((i + 1) + ". " + phones.get(i));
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
