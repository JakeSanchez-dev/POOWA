CREATE DATABASE IF NOT EXISTS biblioteca_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE biblioteca_db;

CREATE TABLE IF NOT EXISTS libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(120) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    stock INT NOT NULL
);

INSERT INTO libros (titulo, autor, categoria, anio, stock) VALUES
    ('Cien años de soledad', 'Gabriel García Márquez', 'Novela', 1967, 4),
    ('Breve historia del tiempo', 'Stephen Hawking', 'Ciencia', 1988, 3),
    ('Sapiens', 'Yuval Noah Harari', 'Historia', 2011, 5),
    ('Clean Code', 'Robert C. Martin', 'Tecnología', 2008, 2),
    ('El principito', 'Antoine de Saint-Exupéry', 'Novela', 1943, 6);
