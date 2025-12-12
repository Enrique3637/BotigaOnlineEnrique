-- Script per crear la base de dades i totes les taules necessaries

CREATE DATABASE IF NOT EXISTS botiga;
USE botiga;

-- Taula Clients
CREATE TABLE Clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    correu VARCHAR(100)
);

-- Taula Productes
CREATE TABLE Productes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    preu DOUBLE,
    estoc INT
);

-- Taula Comandes
CREATE TABLE Comandes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT,
    data TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total DOUBLE,
    FOREIGN KEY (client_id) REFERENCES Clients(id)
);

-- Taula LiniesComanda
CREATE TABLE LiniesComanda (
    id INT AUTO_INCREMENT PRIMARY KEY,
    comanda_id INT,
    producte_id INT,
    quantitat INT,
    preuUnitari DOUBLE,
    FOREIGN KEY (comanda_id) REFERENCES Comandes(id),
    FOREIGN KEY (producte_id) REFERENCES Productes(id)
);

-- Taula Descomptes
CREATE TABLE Descomptes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    producte_id INT,
    tipus VARCHAR(20),
    valor DOUBLE,
    FOREIGN KEY (producte_id) REFERENCES Productes(id)
);
