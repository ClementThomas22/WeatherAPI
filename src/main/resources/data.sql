DROP TABLE IF EXISTS city;

CREATE TABLE city (
                      id INT PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      country VARCHAR(255) NOT NULL,
                      department INT,
                      region VARCHAR(255) NOT NULL,
                      altitude VARCHAR(255) NOT NULL,
                      latitude REAL,
                      longitude REAL,
                      zipCode VARCHAR(255) NOT NULL
);

INSERT INTO city (id,name, country, department, region, altitude, latitude, longitude, zipCode)
VALUES
    (1,'Paris', 'France', 75, 'Île-de-France', '35 m', 48.8566, 2.3522, '75000'),
    (2,'Lyon', 'France', 69, 'Auvergne-Rhône-Alpes', '162 m', 45.7640, 4.8357, '69000'),
    (3,'Marseille', 'France', 13, 'Provence-Alpes-Côte Azur', '28 m', 43.2965, 5.3698, '13000'),
(4,'Brest', 'France', 29, 'Bretagne', '49 m', 48.3904, -4.4861, '29200'),
(5,'Toulouse', 'France', 31, 'Occitanie', '146 m', 43.6045, 1.4442, '31000');

DROP TABLE IF EXISTS weather;

CREATE TABLE weather (
    id INT PRIMARY KEY AUTO_INCREMENT,
    temperature INT,
    humidity DECIMAL(5,2),
    unity VARCHAR(50),
    visibility VARCHAR(50),
    city_id INT NOT NULL,
    date DATE,
    FOREIGN KEY (city_id) REFERENCES city(id)
);

INSERT INTO weather (temperature, humidity, unity, visibility, city_id, date)
VALUES
    (20, 65.5, 'CELSIUS', 'GOOD', 1, '2025-10-24'),
    (18, 70.0, 'CELSIUS', 'MODERATE', 2, '2025-10-24'),
    (22, 60.0, 'CELSIUS', 'GOOD', 3, '2025-10-24'),
    (15, 80.0, 'CELSIUS', 'POOR', 4, '2025-10-24'),
    (21, 55.0, 'CELSIUS', 'GOOD', 5, '2025-10-24');

