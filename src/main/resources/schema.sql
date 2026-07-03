CREATE DATABASE IF NOT EXISTS bibliobonsomi CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bibliobonsomi;

CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    disponible BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom_etudiant VARCHAR(255) NOT NULL,
    classe VARCHAR(100) NOT NULL,
    book_id INT NOT NULL,
    statut VARCHAR(20) NOT NULL DEFAULT 'EN_ATTENTE',
    CONSTRAINT fk_requests_book FOREIGN KEY (book_id) REFERENCES books(id)
);

CREATE TABLE IF NOT EXISTS admin (
    id VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL
);

INSERT INTO admin (id, password)
VALUES ('Bonsomi', 'BiblioBonsomi')
ON DUPLICATE KEY UPDATE password = VALUES(password);

INSERT INTO books (titre, disponible) VALUES
('Mathématiques 1', TRUE),
('Français 2', TRUE),
('Science de la vie', TRUE),
('Histoire du Congo', TRUE)
ON DUPLICATE KEY UPDATE titre = VALUES(titre);
