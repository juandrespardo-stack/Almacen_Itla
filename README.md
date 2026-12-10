# Sistema de Gestión de Productos de Almacén

Java 17 + Swing + JDBC + MySQL (Aiven).

## Abrir y ejecutar en Eclipse
1. Descomprimir el proyecto.
2. File > Import > Maven > Existing Maven Projects, y elegir la carpeta `AlmacenITLA`.
3. Esperar a que descargue el conector de MySQL (necesita internet).
4. Clic derecho en `src/main/java/almacen/app/Main.java` > Run As > Java Application.

La conexión se configura en `config.properties`, en la raíz del proyecto.
Ese archivo no se sube a GitHub; quien clone el repositorio debe copiar
`config.example.properties` como `config.properties` y poner la contraseña.

## Patrones de diseño
| Patrón | Dónde |
|---|---|
| Singleton | `config/ConexionBD` |
| DAO | `dao/CrudDAO`, `AbstractDAO`, `UsuarioDAO`, `ProductoDAO` |
| MVC | paquetes `modelo`, `vista`, `controlador` |
| Template Method | `vista/base/FormularioBase` |
| Observer | `vista/base/DatosListener` |

## Pilares POO
| Pilar | Ejemplo |
|---|---|
| Abstracción | `Entidad`, `CrudDAO`, `VentanaListado`, `FormularioBase` |
| Encapsulamiento | atributos privados en `Usuario`, `Producto`, `ConexionBD` |
| Herencia | `Usuario extends Entidad`, `ProductosVista extends VentanaListado` |
| Polimorfismo | `mapear()`, `aFila()`, `persistir()`, `dibujar()` |

En el código, buscar `[PILAR POO` y `[PATRÓN`.
