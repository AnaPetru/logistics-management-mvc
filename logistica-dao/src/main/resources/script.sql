-- SCRIPT:
DROP DATABASE IF EXISTS logistica;
CREATE DATABASE logistica;
USE logistica;

-- DESTINOS
CREATE TABLE Destino (
                         id INT PRIMARY KEY AUTO_INCREMENT,
                         nombre VARCHAR(50) UNIQUE NOT NULL
);

-- TABLA DE CATEGORIAS (Para el camion y las toneladas)
CREATE TABLE CategoriaChofer (
                                 id INT PRIMARY KEY AUTO_INCREMENT,
                                 nombre VARCHAR(10) UNIQUE NOT NULL,
                                 toneladas_maximas DOUBLE NOT NULL -- Max que puede transportar
);

-- (Para Login)
CREATE TABLE Usuario (
                         id INT PRIMARY KEY AUTO_INCREMENT,
                         username VARCHAR(50) UNIQUE NOT NULL,
                         password VARCHAR(100) NOT NULL,
                         perfil VARCHAR(10) NOT NULL
);

CREATE TABLE Chofer (
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        dni VARCHAR(20) UNIQUE NOT NULL,
                        nombre VARCHAR(50) NOT NULL,
                        apellido VARCHAR(50) NOT NULL,
                        fecha_nacimiento DATE,
                        categoria_id INT,
                        telefono VARCHAR(20),
                        usuario_id INT UNIQUE,
                        FOREIGN KEY (categoria_id) REFERENCES CategoriaChofer(id),
                        FOREIGN KEY (usuario_id) REFERENCES Usuario(id) ON DELETE CASCADE
);


CREATE TABLE Camion (
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        dominio VARCHAR(10) UNIQUE NOT NULL,
                        marca VARCHAR(50),
                        modelo VARCHAR(50),
                        toneladas_maximas DOUBLE,
                        capacidad_nafta INT,
                        consumo_por_km DOUBLE
);

CREATE TABLE ChoferCamion (
                              id INT PRIMARY KEY AUTO_INCREMENT,
                              chofer_id INT NOT NULL,
                              camion_id INT NOT NULL,
                              UNIQUE KEY uk_chofer_camion (chofer_id, camion_id),
                              FOREIGN KEY (chofer_id) REFERENCES Chofer(id) ON DELETE CASCADE,
                              FOREIGN KEY (camion_id) REFERENCES Camion(id) ON DELETE CASCADE
);

-- TABLA DE DISTANCIAS (para guardar la matriz)
CREATE TABLE Distancia (
                           id INT PRIMARY KEY AUTO_INCREMENT,
                           origen_id INT NOT NULL,
                           destino_id INT NOT NULL,
                           kilometros INT NOT NULL,
                           UNIQUE KEY uk_origen_destino (origen_id, destino_id),
                           FOREIGN KEY (origen_id) REFERENCES Destino(id),
                           FOREIGN KEY (destino_id) REFERENCES Destino(id)
);

CREATE TABLE Viaje (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       chofer_id INT NOT NULL,
                       camion_id INT NOT NULL,
                       origen_id INT NOT NULL,
                       destino_id INT NOT NULL,
                       distancia_km INT,
                       tiempo_estimado_dias DOUBLE,
                       tanques_a_llenar INT,
                       estado VARCHAR(10) DEFAULT 'Pendiente',
                       FOREIGN KEY (chofer_id) REFERENCES Chofer(id),
                       FOREIGN KEY (camion_id) REFERENCES Camion(id),
                       FOREIGN KEY (origen_id) REFERENCES Destino(id),
                       FOREIGN KEY (destino_id) REFERENCES Destino(id)
);

-- carga de destinos
INSERT INTO Destino (nombre) VALUES
                                 ('CABA'), ('Córdoba'), ('Corrientes'), ('Formosa'), ('La Plata'),
                                 ('La Rioja'), ('Mendoza'), ('Neuquén');

-- carga de categoria para el chofer --> las saque de internet
INSERT INTO CategoriaChofer (nombre, toneladas_maximas) VALUES
                                                            ('C1', 7.5),   -- Permite camiones hasta 7.5 toneladas
                                                            ('C2', 15.0),  -- Permite camiones hasta 15.0 toneladas
                                                            ('E', 45.0),   -- Categoria profesional para cargas pesadas/articuladas
                                                            ('B1', 3.5);   -- Categoria ligera/comercial

-- carga de distancias
INSERT INTO Distancia (origen_id, destino_id, kilometros)
SELECT
    (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'Córdoba'), 646
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'Corrientes'), 792
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'Formosa'), 933
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'La Plata'), 53
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'La Rioja'), 986
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'Mendoza'), 985
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'CABA'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 989
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Córdoba'), (SELECT id FROM Destino WHERE nombre = 'Corrientes'), 677
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Córdoba'), (SELECT id FROM Destino WHERE nombre = 'Formosa'), 824
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Córdoba'), (SELECT id FROM Destino WHERE nombre = 'La Plata'), 698
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Córdoba'), (SELECT id FROM Destino WHERE nombre = 'La Rioja'), 340
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Córdoba'), (SELECT id FROM Destino WHERE nombre = 'Mendoza'), 466
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Córdoba'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 907
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Corrientes'), (SELECT id FROM Destino WHERE nombre = 'Formosa'), 157
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Corrientes'), (SELECT id FROM Destino WHERE nombre = 'La Plata'), 830
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Corrientes'), (SELECT id FROM Destino WHERE nombre = 'La Rioja'), 814
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Corrientes'), (SELECT id FROM Destino WHERE nombre = 'Mendoza'), 1131
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Corrientes'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 1534
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Formosa'), (SELECT id FROM Destino WHERE nombre = 'La Plata'), 968
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Formosa'), (SELECT id FROM Destino WHERE nombre = 'La Rioja'), 927
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Formosa'), (SELECT id FROM Destino WHERE nombre = 'Mendoza'), 1269
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Formosa'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 1690
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'La Plata'), (SELECT id FROM Destino WHERE nombre = 'La Rioja'), 1038
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'La Plata'), (SELECT id FROM Destino WHERE nombre = 'Mendoza'), 1029
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'La Plata'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 1005
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'La Rioja'), (SELECT id FROM Destino WHERE nombre = 'Mendoza'), 427
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'La Rioja'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 1063
UNION ALL SELECT (SELECT id FROM Destino WHERE nombre = 'Mendoza'), (SELECT id FROM Destino WHERE nombre = 'Neuquén'), 676;
-- invierte los destinos para las distancias
INSERT INTO Distancia (origen_id, destino_id, kilometros)
SELECT d2.destino_id, d2.origen_id, d2.kilometros
FROM Distancia d2
WHERE NOT EXISTS (
    SELECT 1 FROM Distancia d1
    WHERE d1.origen_id = d2.destino_id
      AND d1.destino_id = d2.origen_id
);

-- STORED PROCEDURE: obtenerChoferPorDni (CORREGIDO)
DELIMITER //
CREATE PROCEDURE obtenerChoferPorDni (IN p_dni VARCHAR(20))
BEGIN
SELECT
    c.id,
    c.dni,
    c.nombre,
    c.apellido,
    c.fecha_nacimiento,
    c.telefono,

    -- Datos de Categoria
    cat.id AS categoria_id,
    cat.nombre AS categoria_nombre,
    cat.toneladas_maximas,

    -- DATOS DE USUARIO
    u.id AS usuario_id,
    u.username AS usuario_username,
    u.password,
    u.perfil AS usuario_perfil
FROM
    Chofer c
        JOIN
    CategoriaChofer cat ON c.categoria_id = cat.id
        JOIN
    Usuario u ON c.usuario_id = u.id
WHERE
    c.dni = p_dni;
END //
DELIMITER ;
-- usuario admin para prueba
INSERT INTO Usuario (username, password, perfil)
VALUES ('admin', 'admin', 'ADMIN');

