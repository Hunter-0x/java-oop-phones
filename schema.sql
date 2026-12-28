CREATE TABLE IF NOT EXISTS phones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    brand VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    price DOUBLE PRECISION NOT NULL,
    battery_mah INT NOT NULL,
    color VARCHAR(30) NOT NULL,
    os_name VARCHAR(50),
    storage_gb INT,
    camera_mp INT,
    refresh_rate_hz INT,
    has_active_cooling BOOLEAN,
    sim_count INT,
    has_flashlight BOOLEAN,
    ip_rating VARCHAR(20),
    drop_height_meters DOUBLE PRECISION
);
