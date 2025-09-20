-- Crear base de datos
CREATE DATABASE IF NOT EXISTS gestion_usuarios;

-- Usar la base de datos
USE gestion_usuarios;

-- Crear tabla usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    telefono VARCHAR(15),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insertar datos de prueba
INSERT INTO usuarios (nombre, email, telefono) VALUES
('Juan Pérez', 'juan.perez@email.com', '555-0001'),
('María García', 'maria.garcia@email.com', '555-0002'),
('Carlos López', 'carlos.lopez@email.com', '555-0003');

-- Verificar datos
SELECT * FROM usuarios;
