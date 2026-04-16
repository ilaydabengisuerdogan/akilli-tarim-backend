-- Akıllı Tarım Sera Yönetim Sistemi
-- Örnek veri ekleme scripti

-- USERS
INSERT INTO users (full_name, email, password, role, phone_number)
VALUES
('Admin User', 'admin2@example.com', '123456', 'ADMIN', '05000000001'),
('İlayda Erdoğan', 'ilayda2@test.com', '123456', 'FARMER', '05550000000');

-- GREENHOUSES
INSERT INTO greenhouses (user_id, greenhouse_name, location, area, description)
VALUES
(2, 'Sera 1', 'Tekirdağ', 120.50, 'Domates serası');

-- SENSORS
INSERT INTO sensors (greenhouse_id, sensor_type, sensor_name)
VALUES
(1, 'temperature', 'Sıcaklık Sensörü'),
(1, 'humidity', 'Nem Sensörü'),
(1, 'soil_moisture', 'Toprak Nemi Sensörü');

-- SENSOR DATA
INSERT INTO sensor_data (temperature, humidity, soil_moisture, recorded_at, greenhouse_id)
VALUES
(24.5, 60.0, 28.0, NOW(), 1);

-- CROP PLANS
INSERT INTO crop_plans (crop_name, planting_date, harvest_date, notes, greenhouse_id)
VALUES
('Domates', '2026-04-16', '2026-07-20', 'İlkbahar ekimi', 1);

-- TREATMENT RECORDS
INSERT INTO treatment_records (treatment_type, product_name, amount, note, applied_at, greenhouse_id)
VALUES
('FERTILIZER', 'NPK', '2kg', 'İlk uygulama', NOW(), 1);