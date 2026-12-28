package ua.edu.sumdu.j2se.phones;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class PhoneStorageTest {

    @TempDir
    Path tempDir;

    private ArrayList<Phone> samplePhones() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(new Phone("Nokia", "Classic", 1500.0, 1200, PhoneColor.BLACK));
        list.add(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        list.add(new GamingPhone("ASUS", "ROG Phone 8", 44999.0, 5500, PhoneColor.BLACK, "Android", 512, 50, 165, true));
        list.add(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));
        list.add(new RuggedPhone("Sigma", "X-treme PQ38", 5499.0, 8000, PhoneColor.GREEN, 2, true, "IP68", 2.0));
        return list;
    }

    @Test
    void shouldSaveAndLoadTxtRoundTrip() {
        File txtFile = tempDir.resolve("test_input.txt").toFile();
        ArrayList<Phone> original = samplePhones();

        PhoneFileStorage.saveToFile(original, txtFile.getAbsolutePath());
        ArrayList<Phone> loaded = PhoneFileStorage.loadFromFile(txtFile.getAbsolutePath());

        assertEquals(original, loaded);
        assertEquals(GamingPhone.class, loaded.get(2).getClass());
        assertEquals(RuggedPhone.class, loaded.get(4).getClass());
    }

    @Test
    void shouldSkipCorruptedLinesInTxt() throws Exception {
        File txtFile = tempDir.resolve("bad_input.txt").toFile();
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(txtFile), StandardCharsets.UTF_8)) {
            w.write("PHONE;Nokia;Classic;1500.0;1200;BLACK\n");
            w.write("BROKEN;LINE\n");
            w.write("SMART;Samsung;S24;-100;4000;BLACK;Android;128;50\n");
        }

        ArrayList<Phone> loaded = PhoneFileStorage.loadFromFile(txtFile.getAbsolutePath());
        assertEquals(1, loaded.size());
        assertEquals("Nokia", loaded.get(0).getBrand());
    }

    @Test
    void shouldSaveAndLoadJsonRoundTrip() {
        File jsonFile = tempDir.resolve("test_input.json").toFile();
        ArrayList<Phone> original = samplePhones();

        PhoneJsonStorage.saveToJson(original, jsonFile.getAbsolutePath());
        ArrayList<Phone> loaded = PhoneJsonStorage.loadFromJson(jsonFile.getAbsolutePath());

        assertEquals(original, loaded);
        assertEquals(SmartPhone.class, loaded.get(1).getClass());
        assertEquals(GamingPhone.class, loaded.get(2).getClass());
        assertEquals(KeypadPhone.class, loaded.get(3).getClass());
        assertEquals(RuggedPhone.class, loaded.get(4).getClass());
    }
}
