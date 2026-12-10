CREATE DATABASE IF NOT EXISTS tecnostore_db;
USE tecnostore_db;

CREATE TABLE cliente (
    rut VARCHAR(12) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    correo VARCHAR(100) NOT NULL
);

CREATE TABLE producto_electronico (
    codigo_producto VARCHAR(8) PRIMARY KEY,
    rut_cliente VARCHAR(12) NOT NULL,
    tipo_producto VARCHAR(20) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    precio_base DECIMAL(10, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    ram_gb INT NULL,
    tipo_computador VARCHAR(20) NULL,
    almacenamiento_gb INT NULL,
    tiene_5g BOOLEAN NULL,
    tipo_conexion VARCHAR(20) NULL,
    meses_garantia INT NULL,
    CONSTRAINT fk_producto_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
);

INSERT INTO cliente VALUES ('12345678-9', 'Camila Rojas', '987654321', 'camila.rojas@correo.cl');
INSERT INTO producto_electronico VALUES
('PRD-1001', '12345678-9', 'COMPUTADOR', 'Lenovo', 'ThinkPad T14', 850000, 'REGISTRADO', 32, 'Notebook', NULL, NULL, NULL, NULL),
('PRD-1002', '12345678-9', 'SMARTPHONE', 'Samsung', 'Galaxy S24', 720000, 'EN_PREPARACION', NULL, NULL, 256, TRUE, NULL, NULL);