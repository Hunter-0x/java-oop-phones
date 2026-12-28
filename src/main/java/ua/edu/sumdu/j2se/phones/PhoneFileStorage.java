package ua.edu.sumdu.j2se.phones;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Читання та запис ієрархії телефонів у текстовий файл (input.txt).
 */
public class PhoneFileStorage {

    private static final String SEP = ";";

    /**
     * Завантажує список телефонів із текстового файлу.
     */
    public static ArrayList<Phone> loadFromFile(String fileName) {
        ArrayList<Phone> phones = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Файл " + fileName + " не знайдено. Колекція порожня.");
            return phones;
        }

        int lineNumber = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (!trimmed.isEmpty() && trimmed.charAt(0) == '\uFEFF') {
                    trimmed = trimmed.substring(1);
                }
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                try {
                    Phone phone = parseLine(trimmed);
                    phones.add(phone);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Помилка у рядку " + lineNumber + " (" + fileName + "): " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.out.println("Помилка читання файлу " + fileName + ": " + ex.getMessage());
        }

        return phones;
    }

    /**
     * Завантажує телефони та їх кількість із файлу у магазин Store.
     */
    public static void loadIntoStore(Store store, String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        int lineNumber = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (!trimmed.isEmpty() && trimmed.charAt(0) == '\uFEFF') {
                    trimmed = trimmed.substring(1);
                }
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                try {
                    String[] parts = trimmed.split(SEP);
                    int qty = 1;
                    int expectedBase = expectedFieldCount(parts[0].trim().toUpperCase());
                    if (expectedBase > 0 && parts.length > expectedBase) {
                        qty = Integer.parseInt(parts[expectedBase].trim());
                    }
                    Phone phone = parseLine(trimmed);
                    store.addNewPhone(phone, qty);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Помилка у рядку " + lineNumber + " (" + fileName + "): " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.out.println("Помилка читання файлу " + fileName + ": " + ex.getMessage());
        }
    }

    /**
     * Зберігає вміст магазину Store (телефони + кількість) у текстовий файл.
     */
    public static void saveStore(Store store, String fileName) {
        ArrayList<Phone> list = store.getPhones();
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            for (int i = 0; i < list.size(); i++) {
                writer.write(formatLine(list.get(i)) + SEP + store.getQuantityAt(i));
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Помилка запису у файл " + fileName + ": " + ex.getMessage());
        }
    }

    private static int expectedFieldCount(String type) {
        switch (type) {
            case "PHONE":
                return 6;
            case "SMART":
                return 9;
            case "GAMING":
                return 11;
            case "KEYPAD":
                return 8;
            case "RUGGED":
                return 10;
            default:
                return -1;
        }
    }

    /**
     * Зберігає список телефонів у текстовий файл.
     */
    public static void saveToFile(ArrayList<Phone> phones, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            for (int i = 0; i < phones.size(); i++) {
                writer.write(formatLine(phones.get(i)));
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Помилка запису у файл " + fileName + ": " + ex.getMessage());
        }
    }

    private static String formatLine(Phone phone) {
        if (phone instanceof GamingPhone) {
            GamingPhone g = (GamingPhone) phone;
            return "GAMING" + SEP + g.getBrand() + SEP + g.getModel() + SEP + g.getPrice()
                    + SEP + g.getBatteryMah() + SEP + g.getColor().name()
                    + SEP + g.getOsName() + SEP + g.getStorageGb() + SEP + g.getCameraMp()
                    + SEP + g.getRefreshRateHz() + SEP + g.isHasActiveCooling();
        }
        if (phone instanceof SmartPhone) {
            SmartPhone s = (SmartPhone) phone;
            return "SMART" + SEP + s.getBrand() + SEP + s.getModel() + SEP + s.getPrice()
                    + SEP + s.getBatteryMah() + SEP + s.getColor().name()
                    + SEP + s.getOsName() + SEP + s.getStorageGb() + SEP + s.getCameraMp();
        }
        if (phone instanceof RuggedPhone) {
            RuggedPhone r = (RuggedPhone) phone;
            return "RUGGED" + SEP + r.getBrand() + SEP + r.getModel() + SEP + r.getPrice()
                    + SEP + r.getBatteryMah() + SEP + r.getColor().name()
                    + SEP + r.getSimCount() + SEP + r.isHasFlashlight()
                    + SEP + r.getIpRating() + SEP + r.getDropHeightMeters();
        }
        if (phone instanceof KeypadPhone) {
            KeypadPhone k = (KeypadPhone) phone;
            return "KEYPAD" + SEP + k.getBrand() + SEP + k.getModel() + SEP + k.getPrice()
                    + SEP + k.getBatteryMah() + SEP + k.getColor().name()
                    + SEP + k.getSimCount() + SEP + k.isHasFlashlight();
        }
        return "PHONE" + SEP + phone.getBrand() + SEP + phone.getModel() + SEP + phone.getPrice()
                + SEP + phone.getBatteryMah() + SEP + phone.getColor().name();
    }

    private static Phone parseLine(String line) {
        String[] parts = line.split(SEP);
        if (parts.length < 6) {
            throw new IllegalArgumentException("недостатньо полів.");
        }
        String type = parts[0].trim().toUpperCase();
        String brand = parts[1].trim();
        String model = parts[2].trim();
        double price = Double.parseDouble(parts[3].trim());
        int battery = Integer.parseInt(parts[4].trim());
        PhoneColor color = PhoneColor.valueOf(parts[5].trim().toUpperCase());

        switch (type) {
            case "PHONE":
                return new Phone(brand, model, price, battery, color);
            case "SMART":
                if (parts.length < 9) {
                    throw new IllegalArgumentException("для SMART потрібно 9 полів.");
                }
                return new SmartPhone(brand, model, price, battery, color,
                        parts[6].trim(), Integer.parseInt(parts[7].trim()), Integer.parseInt(parts[8].trim()));
            case "GAMING":
                if (parts.length < 11) {
                    throw new IllegalArgumentException("для GAMING потрібно 11 полів.");
                }
                return new GamingPhone(brand, model, price, battery, color,
                        parts[6].trim(), Integer.parseInt(parts[7].trim()), Integer.parseInt(parts[8].trim()),
                        Integer.parseInt(parts[9].trim()), Boolean.parseBoolean(parts[10].trim()));
            case "KEYPAD":
                if (parts.length < 8) {
                    throw new IllegalArgumentException("для KEYPAD потрібно 8 полів.");
                }
                return new KeypadPhone(brand, model, price, battery, color,
                        Integer.parseInt(parts[6].trim()), Boolean.parseBoolean(parts[7].trim()));
            case "RUGGED":
                if (parts.length < 10) {
                    throw new IllegalArgumentException("для RUGGED потрібно 10 полів.");
                }
                return new RuggedPhone(brand, model, price, battery, color,
                        Integer.parseInt(parts[6].trim()), Boolean.parseBoolean(parts[7].trim()),
                        parts[8].trim(), Double.parseDouble(parts[9].trim()));
            default:
                throw new IllegalArgumentException("невідомий тип '" + type + "'.");
        }
    }
}
