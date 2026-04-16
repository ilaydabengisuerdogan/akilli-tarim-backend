-- =========================================
-- Eksik tabloların eklenmesi
-- =========================================

-- 1. SENSORS
CREATE TABLE IF NOT EXISTS sensors (
    id SERIAL PRIMARY KEY,
    greenhouse_id INT NOT NULL,
    sensor_type VARCHAR(50),
    sensor_name VARCHAR(100),

    FOREIGN KEY (greenhouse_id) REFERENCES greenhsouses(id) ON DELETE CASCADE
);


-- 2. IRRIGATION RECORDS
CREATE TABLE IF NOT EXISTS irrigation_records (
    id SERIAL PRIMARY KEY,
    greenhouse_id INT NOT NULL,
    started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ended_at TIMESTAMP,
    status VARCHAR(50),
    triggered_by VARCHAR(50),
    note VARCHAR(255),

    FOREIGN KEY (greenhouse_id) REFERENCES greenhouses(id) ON DELETE CASCADE
);


-- 3. TREATMENT RECORDS
CREATE TABLE IF NOT EXISTS treatment_records (
    id SERIAL PRIMARY KEY,
    greenhouse_id INT NOT NULL,
    treatment_type VARCHAR(50),
    product_name VARCHAR(100),
    amount VARCHAR(50),
    note VARCHAR(255),
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (greenhouse_id) REFERENCES greenhouses(id) ON DELETE CASCADE
);


-- 4. ALERTS
CREATE TABLE IF NOT EXISTS alerts (
    id SERIAL PRIMARY KEY,
    greenhouse_id INT NOT NULL,
    alert_type VARCHAR(50),
    message TEXT,
    level VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (greenhouse_id) REFERENCES greenhouses(id) ON DELETE CASCADE
);