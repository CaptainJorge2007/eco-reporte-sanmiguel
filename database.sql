CREATE DATABASE IF NOT EXISTS eco_reporte_sm;
USE eco_reporte_sm;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol ENUM('ciudadano', 'admin') DEFAULT 'ciudadano',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS reportes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    latitud DECIMAL(10, 8) NOT NULL,
    longitud DECIMAL(11, 8) NOT NULL,
    descripcion TEXT,
    foto_url VARCHAR(255),
    estado ENUM('pendiente', 'en_proceso', 'atendido') DEFAULT 'pendiente',
    fecha_reporte TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);

INSERT INTO usuarios (nombre, correo, password, rol) VALUES
('Juan Pérez', 'juan@correo.com', '123456', 'ciudadano'),
('Admin San Miguel', 'admin@sanmiguel.gob.pe', 'admin123', 'admin');

INSERT INTO reportes (id_usuario, latitud, longitud, descripcion, estado) VALUES
(1, -12.0761, -77.0857, 'Acumulación de basura en Av. La Marina', 'pendiente'),
(1, -12.0789, -77.0821, 'Residuos sólidos en malecón de Pedro de Gálvez Egúsquiza', 'en_proceso'),
(1, -12.0745, -77.0890, 'Basura en paradero de la Panamericana', 'atendido');
