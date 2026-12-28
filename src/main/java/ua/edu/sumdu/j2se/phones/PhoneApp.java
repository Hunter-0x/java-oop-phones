package ua.edu.sumdu.j2se.phones;

import java.util.ArrayList;
import java.util.Scanner;

public class PhoneApp {

    public static void main(String[] args) {
        ArrayList<Phone> phones = new ArrayList<>();

        phones.add(new Phone("Samsung", "Galaxy S24", 34999.0));
        phones.add(new Phone("Apple", "iPhone 15", 38499.0));
        phones.add(new Phone("Xiaomi", "Redmi Note 13", 9999.0));
        phones.add(new Phone("Google", "Pixel 8", 27500.0));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть дані для 5-го телефону:");

        String brand = readNonEmpty(scanner, "Бренд: ");
        String model = readNonEmpty(scanner, "Модель: ");
        double price = readPositiveDouble(scanner, "Ціна (грн): ");

        phones.add(new Phone(brand, model, price));

        System.out.println("\nСписок телефонів (" + phones.size() + " шт.):");
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i).toString());
        }

        Phone duplicate = new Phone("Samsung", "Galaxy S24", 34999.0);
        System.out.println("\nПеревірка equals (1-й телефон == новий Samsung Galaxy S24): "
                + phones.get(0).equals(duplicate));

        scanner.close();
    }

    private static String readNonEmpty(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Помилка: поле не може бути порожнім.");
        }
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                double value = Double.parseDouble(line);
                if (value > 0) {
                    return value;
                }
                System.out.println("Помилка: ціна має бути більшою за 0.");
            } catch (NumberFormatException ex) {
                System.out.println("Помилка: введіть коректне число.");
            }
        }
    }
}
