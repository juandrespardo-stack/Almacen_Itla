-- Solo de referencia: estructura real de la base almacenitlafinal.
CREATE TABLE IF NOT EXISTS usuarios (
  id INT AUTO_INCREMENT PRIMARY KEY,
  usuario VARCHAR(140), nombre VARCHAR(140), apellido VARCHAR(140),
  telefono VARCHAR(140), correo VARCHAR(140), `password` VARCHAR(255),
  created_at TIMESTAMP NULL, updated_at TIMESTAMP NULL, deleted_at TIMESTAMP NULL
);
CREATE TABLE IF NOT EXISTS productos (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(140), marca VARCHAR(140), categoria VARCHAR(140),
  precio INT, cantidad INT,
  created_at TIMESTAMP NULL, updated_at TIMESTAMP NULL, deleted_at TIMESTAMP NULL
);
