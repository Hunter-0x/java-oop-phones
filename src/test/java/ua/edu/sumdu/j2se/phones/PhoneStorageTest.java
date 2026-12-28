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
    }

    @Test
    void shouldSkipCorruptedLinesInTxt() throws Exception {
        File txtFile = tempDir.resolve("bad_input.txt").toFile();
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(txtFile), StandardCharsets.UTF_8)) {
            w.write("KEYPAD;Nokia;3310;1999.0;1200;BLUE;2;true\n");
            w.write("BROKEN;LINE\n");
        }
        ArrayList<Phone> loaded = PhoneFileStorage.loadFromFile(txtFile.getAbsolutePath());
        assertEquals(1, loaded.size());
    }

    @Test
    void shouldSaveAndLoadJsonRoundTrip() {
        File jsonFile = tempDir.resolve("test_input.json").toFile();
        ArrayList<Phone> original = samplePhones();
        PhoneJsonStorage.saveToJson(original, jsonFile.getAbsolutePath());
        ArrayList<Phone> loaded = PhoneJsonStorage.loadFromJson(jsonFile.getAbsolutePath());
        assertEquals(original, loaded);
    }
}
