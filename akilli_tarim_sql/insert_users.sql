-- Kullanıcı ekleme (güvenli - hashli password)

INSERT INTO users (full_name, email, password, role, phone_number)
VALUES (
    'İlayda Erdoğan',
    'ilayda@test.com',
    '$2a$10$examplehashedpassword1234567890abcdef',
    'ADMIN',
    '05550000000'
);