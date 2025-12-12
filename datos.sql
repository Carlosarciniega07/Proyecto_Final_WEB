USE inventario;

INSERT INTO categoria (nombre, descripcion) VALUES ('Electronica', 'TVs, Computadoras y Celulares');
INSERT INTO categoria (nombre, descripcion) VALUES ('Hogar', 'Muebles y decoracion');
INSERT INTO categoria (nombre, descripcion) VALUES ('Ropa', 'Vestimenta para todas las edades');
INSERT INTO categoria (nombre, descripcion) VALUES ('Alimentos', 'Comida y Bebidas');
INSERT INTO categoria (nombre, descripcion) VALUES ('Deportes', 'Equipamiento y ropa deportiva');

INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Laptop Gamer', 1500.00, 10, 1);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Mouse Inalambrico', 25.50, 50, 1);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Sillon Reclinable', 300.00, 5, 2);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Mesa de Comedor', 2200.00, 3, 2);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Blusa azul', 235.00, 20, 3);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Pantalones Jeans', 120.00, 30, 3);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Cereal Zucaritas', 15.00, 100, 4);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Botella de Agua', 10.00, 75, 4);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Balon de Futbol', 345.00, 40, 5);
INSERT INTO producto (nombre, precio, stock_actual, categoria_id) VALUES ('Raqueta de Tenis', 80.00, 60, 5);