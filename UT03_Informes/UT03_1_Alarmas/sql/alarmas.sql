-- Parte 1: base de datos alarmas
-- alarmas.csv tiene que estar en la carpeta que indica: SHOW VARIABLES LIKE 'secure_file_priv';
-- En Ubuntu: sudo cp alarmas.csv /var/lib/mysql-files/

CREATE DATABASE IF NOT EXISTS alarmas;

CREATE TABLE IF NOT EXISTS alarmas.alarmas (
    CLIENT_ID VARCHAR(5) PRIMARY KEY,
    FECHA_ALTA DATE,
    FECHA_BAJA VARCHAR(20),
    UNIDADES INT,
    GENERO ENUM('M','F'),
    EDAD INT,
    PROPIETARIO ENUM('TRUE','FALSE'),
    ESTADO_CIVIL ENUM('C','S'),
    REGION VARCHAR(50)
);

LOAD DATA INFILE '/var/lib/mysql-files/alarmas.csv'
INTO TABLE alarmas.alarmas
CHARACTER SET utf8mb4
FIELDS TERMINATED BY ',' ENCLOSED BY '"'
IGNORE 1 LINES;

SELECT * FROM alarmas.alarmas LIMIT 10;
