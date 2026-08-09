CREATE DATABASE IF NOT EXISTS inventario;
USE inventario;

CREATE TABLE IF NOT EXISTS productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    cantidad INT NOT NULL DEFAULT 0,
    precio DECIMAL(10,2) NOT NULL DEFAULT 0
);

INSERT INTO productos (nombre, descripcion, cantidad, precio)
SELECT 'Harina', 'Harina de trigo', 20, 3500
WHERE NOT EXISTS (SELECT 1 FROM productos WHERE nombre='Harina');

INSERT INTO productos (nombre, descripcion, cantidad, precio)
SELECT 'Azúcar', 'Azúcar blanca', 15, 4200
WHERE NOT EXISTS (SELECT 1 FROM productos WHERE nombre='Azúcar');
