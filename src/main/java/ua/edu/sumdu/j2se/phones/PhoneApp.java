package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Консольний драйвер із сортуванням через лямбда-вирази Comparator (Лабораторна робота №15).
 */
public class PhoneApp {

    private static final String TXT_FILE = "input.txt";
    private static final String JSON_FILE = "input.json";

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("Лабораторна робота №15 — Lambda Comparator");
        System.out.println("Виконав: Свистюр Дмитро Сергійович, група ІН-42/2");
        System.out.println("====================================================");

        Store store = new Store("TechStore Sumy", "вул. Соборна, 15");
        PhoneFileStorage.loadIntoStore(store, TXT_FILE);
        System.out.println("Завантажено позицій з " + TXT_FILE + ": " + store.getUniqueCount());

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleSearchSubmenu(scanner, store);
                    break;
                case "2":
                    handleCreateSubmenu(scanner, store);
                    break;
                case "3":
                    printStore(store);
                    break;
                case "4":
                    handleSortSubmenu(scanner, store);
                    break;
                case "5":
                    PhoneFileStorage.saveStore(store, TXT_FILE);
                    PhoneJsonStorage.saveToJson(store.getPhones(), JSON_FILE);
                    System.out.println("Дані магазину збережено. Роботу завершено.");
                    running = false;
                    break;
                default:
                    System.out.println("Невідомий пункт меню. Оберіть 1–5.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\nГоловне меню:");
        System.out.println("1. Пошук об'єкта");
        System.out.println("2. Додати телефон у магазин");
        System.out.println("3. Вивести всі товари магазину");
        System.out.println("4. Вивести відсортовану інформацію про всі телефони");
        System.out.println("5. Зберегти дані і вийти");
        System.out.print("Ваш вибір: ");
    }

    private static void handleSortSubmenu(Scanner scanner, Store store) {
        ArrayList<Phone> sorted = store.getPhones();
        if (sorted.isEmpty()) {
            System.out.println("Список порожній — нічого сортувати.");
            return;
        }

        System.out.println("\nОберіть критерій сортування:");
        System.out.println("1. За ціною (зростання)");
        System.out.println("2. За ємністю батареї (спадання)");
        System.out.println("3. За брендом і моделлю (А–Я)");
        System.out.println("0. Повернутися в головне меню");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine().trim();
        Comparator<Phone> comparator;

        switch (choice) {
            case "1":
                comparator = getPriceAscComparator();
                break;
            case "2":
                comparator = getBatteryDescComparator();
                break;
            case "3":
                comparator = getBrandModelComparator();
                break;
            case "0":
                return;
            default:
                System.out.println("Невідомий критерій сортування.");
                return;
        }

        Collections.sort(sorted, comparator);
        System.out.println("\nВідсортований список:");
        for (int i = 0; i < sorted.size(); i++) {
            Phone item = sorted.get(i);
            System.out.println((i + 1) + ". " + item + " | Кількість: " + store.getQuantityOf(item));
        }
    }

    /**
     * Лямбда-компаратор для сортування за ціною (зростання).
     */
    public static Comparator<Phone> getPriceAscComparator() {
        return (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice());
    }

    /**
     * Лямбда-компаратор для сортування за батареєю (спадання).
     */
    public static Comparator<Phone> getBatteryDescComparator() {
        return (o1, o2) -> Integer.compare(o2.getBatteryMah(), o1.getBatteryMah());
    }

    /**
     * Лямбда-компаратор для сортування за брендом і моделлю.
     */
    public static Comparator<Phone> getBrandModelComparator() {
        return (o1, o2) -> {
            int brandCmp = o1.getBrand().compareToIgnoreCase(o2.getBrand());
            if (brandCmp != 0) {
                return brandCmp;
            }
            return o1.getModel().compareToIgnoreCase(o2.getModel());
        };
    }

    private static void handleSearchSubmenu(Scanner scanner, Store store) {
        System.out.println("\nПошук у магазині:");
        System.out.println("1. Пошук за брендом");
        System.out.println("2. Пошук за діапазоном цін");
        System.out.println("3. Пошук за кольором");
        System.out.println("4. Пошук за UUID");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                printSearchResults(store.searchByBrand(readLine(scanner, "Введіть бренд: ")), store);
                break;
            case "2": {
                double minPrice = readDouble(scanner, "Мінімальна ціна (грн): ");
                double maxPrice = readDouble(scanner, "Максимальна ціна (грн): ");
                printSearchResults(store.searchByPriceRange(minPrice, maxPrice), store);
                break;
            }
            case "3":
                printSearchResults(store.searchByColor(readColor(scanner)), store);
                break;
            case "4": {
                String uuidStr = readLine(scanner, "Введіть UUID: ");
                try {
                    Phone found = store.findByUuid(uuidStr);
                    if (found == null) {
                        System.out.println("Об'єкт із таким UUID не знайдено.");
                    } else {
                        System.out.println("Знайдено: " + found);
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Помилка: некоректний формат UUID.");
                }
                break;
            }
            case "0":
                return;
            default:
                System.out.println("Невідомий критерій пошуку.");
                break;
        }
    }

    private static void printSearchResults(ArrayList<Phone> found, Store store) {
        if (found.isEmpty()) {
            System.out.println("Жоден об'єкт не відповідає умовам пошуку.");
            return;
        }
        for (int i = 0; i < found.size(); i++) {
            Phone item = found.get(i);
            System.out.println((i + 1) + ". " + item + " | Кількість: " + store.getQuantityOf(item));
        }
    }

    private static void handleCreateSubmenu(Scanner scanner, Store store) {
        System.out.println("\nОберіть тип телефону:");
        System.out.println("1. Смартфон (SmartPhone)");
        System.out.println("2. Ігровий смартфон (GamingPhone)");
        System.out.println("3. Кнопковий телефон (KeypadPhone)");
        System.out.println("4. Захищений телефон (RuggedPhone)");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");

        String typeChoice = scanner.nextLine().trim();
        if (typeChoice.equals("0")) {
            return;
        }

        try {
            Phone created = createByType(typeChoice, scanner);
            if (created != null) {
                int quantity = readInt(scanner, "Кількість на складі: ");
                store.addNewPhone(created, quantity);
                System.out.println("Додано: " + created);
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Помилка: " + ex.getMessage());
        }
    }

    private static Phone createByType(String typeChoice, Scanner scanner) {
        if (!typeChoice.equals("1") && !typeChoice.equals("2")
                && !typeChoice.equals("3") && !typeChoice.equals("4")) {
            System.out.println("Невідомий тип пристрою.");
            return null;
        }

        String brand = readLine(scanner, "Бренд: ");
        String model = readLine(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна (грн): ");
        int battery = readInt(scanner, "Батарея (мА·год): ");
        PhoneColor color = readColor(scanner);

        switch (typeChoice) {
            case "1": {
                String os = readLine(scanner, "ОС: ");
                int storage = readInt(scanner, "Пам'ять (ГБ): ");
                int camera = readInt(scanner, "Камера (МП): ");
                return new SmartPhone(brand, model, price, battery, color, os, storage, camera);
            }
            case "2": {
                String os = readLine(scanner, "ОС: ");
                int storage = readInt(scanner, "Пам'ять (ГБ): ");
                int camera = readInt(scanner, "Камера (МП): ");
                int hz = readInt(scanner, "Частота екрана (60-240 Гц): ");
                boolean cooling = readBoolean(scanner, "Активне охолодження? (y/n): ");
                return new GamingPhone(brand, model, price, battery, color, os, storage, camera, hz, cooling);
            }
            case "3": {
                int sim = readInt(scanner, "Кількість SIM (1-4): ");
                boolean flashlight = readBoolean(scanner, "Є ліхтарик? (y/n): ");
                return new KeypadPhone(brand, model, price, battery, color, sim, flashlight);
            }
            case "4": {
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

    private static void printStore(Store store) {
        ArrayList<Phone> phones = store.getPhones();
        if (phones.isEmpty()) {
            System.out.println("Магазин порожній.");
            return;
        }
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i) + " | Кількість: " + store.getQuantityAt(i));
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
