package ua.edu.sumdu.j2se.phones;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Збереження та завантаження ієрархії телефонів у форматі JSON (Gson).
 */
public class PhoneJsonStorage {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Записує колекцію телефонів у JSON-файл із полем type для кожного об'єкта.
     */
    public static void saveToJson(ArrayList<Phone> phones, String fileName) {
        JsonArray array = new JsonArray();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            JsonObject obj = GSON.toJsonTree(phone).getAsJsonObject();
            obj.addProperty("type", phone.getClass().getSimpleName());
            array.add(obj);
        }

        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(fileName), StandardCharsets.UTF_8)) {
            GSON.toJson(array, writer);
        } catch (IOException ex) {
            System.out.println("Помилка запису JSON (" + fileName + "): " + ex.getMessage());
        }
    }

    /**
     * Зчитує колекцію телефонів із JSON-файлу та відновлює конкретні типи класів.
     */
    public static ArrayList<Phone> loadFromJson(String fileName) {
        ArrayList<Phone> phones = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            return phones;
        }

        try (InputStreamReader reader = new InputStreamReader(
                new FileInputStream(file), StandardCharsets.UTF_8)) {
            JsonElement root = JsonParser.parseReader(reader);
            if (!root.isJsonArray()) {
                System.out.println("Помилка JSON: очікувався масив об'єктів.");
                return phones;
            }
            JsonArray array = root.getAsJsonArray();
            for (int i = 0; i < array.size(); i++) {
                try {
                    JsonObject obj = array.get(i).getAsJsonObject();
                    Phone phone = parseObject(obj);
                    phones.add(phone);
                } catch (Exception ex) {
                    System.out.println("Помилка елемента JSON #" + (i + 1) + ": " + ex.getMessage());
                }
            }
        } catch (Exception ex) {
            System.out.println("Помилка читання JSON (" + fileName + "): " + ex.getMessage());
        }

        return phones;
    }

    private static Phone parseObject(JsonObject obj) {
        String type = obj.has("type") ? obj.get("type").getAsString() : "Phone";
        String brand = obj.get("brand").getAsString();
        String model = obj.get("model").getAsString();
        double price = obj.get("price").getAsDouble();
        int battery = obj.get("batteryMah").getAsInt();
        PhoneColor color = PhoneColor.valueOf(obj.get("color").getAsString());

        switch (type) {
            case "SmartPhone":
                return new SmartPhone(brand, model, price, battery, color,
                        obj.get("osName").getAsString(),
                        obj.get("storageGb").getAsInt(),
                        obj.get("cameraMp").getAsInt());
            case "GamingPhone":
                return new GamingPhone(brand, model, price, battery, color,
                        obj.get("osName").getAsString(),
                        obj.get("storageGb").getAsInt(),
                        obj.get("cameraMp").getAsInt(),
                        obj.get("refreshRateHz").getAsInt(),
                        obj.get("hasActiveCooling").getAsBoolean());
            case "KeypadPhone":
                return new KeypadPhone(brand, model, price, battery, color,
                        obj.get("simCount").getAsInt(),
                        obj.get("hasFlashlight").getAsBoolean());
            case "RuggedPhone":
                return new RuggedPhone(brand, model, price, battery, color,
                        obj.get("simCount").getAsInt(),
                        obj.get("hasFlashlight").getAsBoolean(),
                        obj.get("ipRating").getAsString(),
                        obj.get("dropHeightMeters").getAsDouble());
            case "Phone":
                return new Phone(brand, model, price, battery, color);
            default:
                throw new IllegalArgumentException("Невідомий тип JSON: " + type);
        }
    }
}
