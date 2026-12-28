package ua.edu.sumdu.j2se.phones;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class DatabaseManagerTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldInsertHierarchyObjectsAndSelectTable() throws Exception {
        File props = tempDir.resolve("test_db.properties").toFile();
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(props), StandardCharsets.UTF_8)) {
            w.write("db.url=jdbc:h2:mem:phones_test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1\n");
            w.write("db.user=sa\n");
            w.write("db.password=\n");
        }

        DatabaseManager db = new DatabaseManager(props.getAbsolutePath());
        db.initSchema("schema.sql");
        db.insertPhone(new SmartPhone("Samsung", "Galaxy S24", 34999.0, 4000, PhoneColor.TITANIUM, "Android", 256, 50));
        db.insertPhone(new GamingPhone("ASUS", "ROG Phone 8", 44999.0, 5500, PhoneColor.BLACK, "Android", 512, 50, 165, true));
        db.insertPhone(new KeypadPhone("Nokia", "3310", 1999.0, 1200, PhoneColor.BLUE, 2, true));
        db.insertPhone(new RuggedPhone("Sigma", "X-treme PQ38", 5499.0, 8000, PhoneColor.GREEN, 2, true, "IP68", 2.0));

        String table = db.formatTableContents();
        System.out.println(table);
        assertTrue(table.contains("SmartPhone"));
        assertTrue(table.contains("GamingPhone"));
        assertTrue(table.contains("KeypadPhone"));
        assertTrue(table.contains("RuggedPhone"));
    }
}
