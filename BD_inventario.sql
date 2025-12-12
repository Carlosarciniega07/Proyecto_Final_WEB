CREATE DATABASE IF NOT EXISTS inventario;
USE inventario;


CREATE TABLE categoria (
    id INT PRIMARY KEY AUTO_INCREMENT, 
    nombre VARCHAR(100) NOT NULL UNIQUE,  
    descripcion VARCHAR(300)
);

CREATE TABLE producto (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL, 
    stock_actual INT NOT NULL DEFAULT 0,
    categoria_id INT NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

CREATE TABLE movimiento_stock (
    id INT PRIMARY KEY AUTO_INCREMENT,
    tipo VARCHAR(20) NOT NULL,          
    cantidad INT NOT NULL,
    fecha DATETIME NOT NULL,
    producto_id INT NOT NULL,          
    FOREIGN KEY (producto_id) REFERENCES producto(id)
);