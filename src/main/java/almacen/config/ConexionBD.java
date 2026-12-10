package almacen.config;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Conexión a la base de datos remota MySQL (Aiven) mediante JDBC.
 *
 * [PATRÓN DE DISEÑO: SINGLETON]
 * Solo existe una instancia de ConexionBD y toda la aplicación comparte
 * la misma conexión. El constructor es privado para impedir otros "new".
 *
 * [PILAR POO: ENCAPSULAMIENTO]
 * Las credenciales y el objeto Connection son privados.
 */
public final class ConexionBD {

    private static ConexionBD instancia;
    private Connection conexion;

    private ConexionBD() { }

    public static synchronized ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    /** Devuelve la conexión abierta; si se cayó, la vuelve a abrir. */
    public synchronized Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed() || !conexion.isValid(5)) {
            Properties p = leerConfiguracion();
            conexion = DriverManager.getConnection(
                    p.getProperty("db.url"),
                    p.getProperty("db.usuario"),
                    p.getProperty("db.password"));
        }
        return conexion;
    }

    private Properties leerConfiguracion() throws SQLException {
        Path archivo = Path.of("config.properties");
        try (Reader lector = new InputStreamReader(Files.newInputStream(archivo), StandardCharsets.UTF_8)) {
            Properties p = new Properties();
            p.load(lector);
            return p;
        } catch (IOException e) {
            throw new SQLException("No se pudo leer config.properties en " + archivo.toAbsolutePath(), e);
        }
    }
}
