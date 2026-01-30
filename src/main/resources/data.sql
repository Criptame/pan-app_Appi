-- Primero eliminar datos existentes si hay
DELETE FROM productos;

-- Luego insertar productos de repostería

INSERT INTO productos (id,nombre, descripcion, precio, cantidad) VALUES (1,'Pan de Trigo', 'Pan integral recién horneado', 2.50, 30);
INSERT INTO productos (id,nombre, descripcion, precio, cantidad) VALUES (2,'Croissant', 'Croissant de mantequilla francés', 1.80, 25);
INSERT INTO productos (id,nombre, descripcion, precio, cantidad) VALUES (3,'Donas Glaseadas', 'Donas con glaseado de azúcar', 1.20, 40);
INSERT INTO productos (id,nombre, descripcion, precio, cantidad) VALUES (4,'Pastel de Chocolate', 'Torta de chocolate belga', 15.99, 8);
INSERT INTO productos (id,nombre, descripcion, precio, cantidad) VALUES (5,'Galletas de Avena', 'Galletas con pasas y nueces', 3.75, 50);