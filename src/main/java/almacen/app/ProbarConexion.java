package almacen.app;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

/** Herramienta de diagnóstico: prueba los servidores de config.properties. */
public class ProbarConexion {

    public static void main(String[] args) throws IOException {
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(Path.of("config.properties"), StandardCharsets.UTF_8)) {
            p.load(r);
        }
        probar(p, "db");
        probar(p, "db2");
    }

    private static void probar(Properties p, String prefijo) {
        String url = p.getProperty(prefijo + ".url");
        if (url == null) {
            return;
        }
        System.out.println("\n== " + prefijo + ": " + url.split("\\?")[0]);
        try (Connection con = DriverManager.getConnection(url,
                p.getProperty(prefijo + ".usuario"), p.getProperty(prefijo + ".password"))) {
            System.out.println("CONECTA");
            DatabaseMetaData datos = con.getMetaData();
            for (String tabla : new String[] {"usuarios", "productos"}) {
                StringBuilder columnas = new StringBuilder();
                try (ResultSet rs = datos.getColumns(con.getCatalog(), null, tabla, "%")) {
                    while (rs.next()) {
                        columnas.append(" [").append(rs.getString("COLUMN_NAME")).append(']');
                    }
                }
                System.out.println(tabla + ":" + (columnas.length() == 0 ? " NO EXISTE" : columnas));
            }
        } catch (SQLException e) {
            System.out.println("FALLA: " + e.getMessage());
        }
    }
}
