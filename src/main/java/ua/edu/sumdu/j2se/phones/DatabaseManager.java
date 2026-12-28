package ua.edu.sumdu.j2se.phones;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.Properties;

/**
 * Клас для збереження об'єктів Phone у реляційну БД через JDBC (PreparedStatement).
 */
public class DatabaseManager {

    private final String url;
    private final String user;
    private final String password;

    public DatabaseManager(String configPath) throws IOException {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(configPath)) {
            props.load(fis);
        }
        this.url = props.getProperty("db.url");
        this.user = props.getProperty("db.user", "");
        this.password = props.getProperty("db.password", "");
        if (this.url == null || this.url.trim().isEmpty()) {
            throw new IllegalArgumentException("У файлі конфігурації відсутній параметр db.url.");
        }
    }

    public Connection openConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    /**
     * Виконує SQL-скрипт створення таблиці schema.sql.
     */
    public void initSchema(String schemaPath) throws IOException, SQLException {
        String sql = Files.readString(Paths.get(schemaPath), StandardCharsets.UTF_8);
        try (Connection conn = openConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    /**
     * Додає об'єкт ієрархії Phone у таблицю phones через PreparedStatement.
     */
    public void insertPhone(Phone phone) throws SQLException {
        String sql = "INSERT INTO phones ("
                + "type, brand, model, price, battery_mah, color, "
                + "os_name, storage_gb, camera_mp, refresh_rate_hz, has_active_cooling, "
                + "sim_count, has_flashlight, ip_rating, drop_height_meters"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = openConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone.getClass().getSimpleName());
            ps.setString(2, phone.getBrand());
            ps.setString(3, phone.getModel());
            ps.setDouble(4, phone.getPrice());
            ps.setInt(5, phone.getBatteryMah());
            ps.setString(6, phone.getColor().name());

            if (phone instanceof SmartPhone) {
                SmartPhone s = (SmartPhone) phone;
                ps.setString(7, s.getOsName());
                ps.setInt(8, s.getStorageGb());
                ps.setInt(9, s.getCameraMp());
            } else {
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.INTEGER);
            }

            if (phone instanceof GamingPhone) {
                GamingPhone g = (GamingPhone) phone;
                ps.setInt(10, g.getRefreshRateHz());
                ps.setBoolean(11, g.isHasActiveCooling());
            } else {
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
            }

            if (phone instanceof KeypadPhone) {
                KeypadPhone k = (KeypadPhone) phone;
                ps.setInt(12, k.getSimCount());
                ps.setBoolean(13, k.isHasFlashlight());
            } else {
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.BOOLEAN);
            }

            if (phone instanceof RuggedPhone) {
                RuggedPhone r = (RuggedPhone) phone;
                ps.setString(14, r.getIpRating());
                ps.setDouble(15, r.getDropHeightMeters());
            } else {
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.DOUBLE);
            }

            ps.executeUpdate();
        }
    }

    /**
     * Повертає форматований вміст таблиці phones для перегляду результатів INSERT.
     */
    public String formatTableContents() throws SQLException {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-3s | %-12s | %-9s | %-13s | %-9s | %-7s | %-8s%n",
                "id", "type", "brand", "model", "price", "battery", "color"));
        sb.append("----+--------------+-----------+---------------+-----------+---------+---------\n");

        String sql = "SELECT id, type, brand, model, price, battery_mah, color FROM phones ORDER BY id";
        try (Connection conn = openConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                sb.append(String.format("%-3d | %-12s | %-9s | %-13s | %-9.1f | %-7d | %-8s%n",
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getDouble("price"),
                        rs.getInt("battery_mah"),
                        rs.getString("color")));
            }
        }
        return sb.toString();
    }
}
