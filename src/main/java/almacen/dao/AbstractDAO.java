package almacen.dao;

import almacen.config.ConexionBD;
import almacen.modelo.Entidad;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Código SQL común a todas las tablas.
 *
 * [PILAR POO: HERENCIA] UsuarioDAO y ProductoDAO reutilizan estos métodos.
 * [PILAR POO: POLIMORFISMO] cada hijo implementa mapear() y valores().
 */
public abstract class AbstractDAO<T extends Entidad> implements CrudDAO<T> {

    private final String tabla;
    private final String columnaId;
    private final String[] columnas;

    // Nombres reales de las columnas, leídos de la base de datos.
    private final Map<String, String> reales = new HashMap<>();
    private boolean idAutomatico;

    protected AbstractDAO(String tabla, String columnaId, String... columnas) {
        this.tabla = tabla;
        this.columnaId = columnaId;
        this.columnas = columnas;
    }

    /** Convierte una fila de la tabla en un objeto. */
    protected abstract T mapear(ResultSet fila) throws SQLException;

    /** Valores del objeto, en el mismo orden que las columnas. */
    protected abstract Object[] valores(T entidad);

    @Override
    public List<T> listar() throws SQLException {
        Connection con = conectar();
        String sql = "SELECT * FROM " + tabla + " WHERE 1 = 1" + filtroActivo()
                + " ORDER BY " + col(columnaId);
        try (PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<T> lista = new ArrayList<>();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return lista;
        }
    }

    @Override
    public void insertar(T entidad) throws SQLException {
        Connection con = conectar();
        StringBuilder nombres = new StringBuilder();
        StringBuilder marcas = new StringBuilder();
        for (String c : columnas) {
            if (nombres.length() > 0) {
                nombres.append(", ");
                marcas.append(", ");
            }
            nombres.append(col(c));
            marcas.append('?');
        }
        // Si el id no es AUTO_INCREMENT, se calcula el siguiente.
        if (!idAutomatico) {
            nombres.append(", ").append(col(columnaId));
            marcas.append(", ?");
        }
        for (String fecha : new String[] {"created_at", "updated_at"}) {
            if (tiene(fecha)) {
                nombres.append(", ").append(col(fecha));
                marcas.append(", NOW()");
            }
        }
        String sql = "INSERT INTO " + tabla + " (" + nombres + ") VALUES (" + marcas + ")";
        int idManual = idAutomatico ? 0 : siguienteId(con);
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            int i = asignar(ps, valores(entidad));
            if (!idAutomatico) {
                ps.setInt(i, idManual);
            }
            ps.executeUpdate();
            if (idAutomatico) {
                try (ResultSet claves = ps.getGeneratedKeys()) {
                    if (claves.next()) {
                        entidad.setId(claves.getInt(1));
                    }
                }
            } else {
                entidad.setId(idManual);
            }
        }
    }

    @Override
    public void actualizar(T entidad) throws SQLException {
        Connection con = conectar();
        StringBuilder cambios = new StringBuilder();
        for (String c : columnas) {
            if (cambios.length() > 0) {
                cambios.append(", ");
            }
            cambios.append(col(c)).append(" = ?");
        }
        if (tiene("updated_at")) {
            cambios.append(", ").append(col("updated_at")).append(" = NOW()");
        }
        String sql = "UPDATE " + tabla + " SET " + cambios + " WHERE " + col(columnaId) + " = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            int i = asignar(ps, valores(entidad));
            ps.setInt(i, entidad.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        Connection con = conectar();
        // Si la tabla tiene deleted_at, el registro se marca como eliminado (borrado lógico).
        String sql = tiene("deleted_at")
                ? "UPDATE " + tabla + " SET " + col("deleted_at") + " = NOW() WHERE " + col(columnaId) + " = ?"
                : "DELETE FROM " + tabla + " WHERE " + col(columnaId) + " = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    protected int leerId(ResultSet fila) throws SQLException {
        return fila.getInt(real(columnaId));
    }

    protected String texto(ResultSet fila, String columna) throws SQLException {
        String valor = fila.getString(real(columna));
        return valor == null ? "" : valor;
    }

    protected int entero(ResultSet fila, String columna) throws SQLException {
        return fila.getInt(real(columna));
    }

    /** true si la tabla tiene esa columna (se usa después de conectar()). */
    protected boolean tiene(String columna) {
        return reales.containsKey(normalizar(columna));
    }

    /** Condición SQL para ignorar los registros eliminados (borrado lógico). */
    protected String filtroActivo() throws SQLException {
        return tiene("deleted_at") ? " AND " + col("deleted_at") + " IS NULL" : "";
    }

    private int asignar(PreparedStatement ps, Object[] datos) throws SQLException {
        int i = 1;
        for (Object dato : datos) {
            ps.setObject(i++, dato);
        }
        return i;
    }

    private int siguienteId(Connection con) throws SQLException {
        String sql = "SELECT COALESCE(MAX(" + col(columnaId) + "), 0) + 1 FROM " + tabla;
        try (PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    /**
     * Abre la conexión y, la primera vez, lee los nombres reales de las columnas.
     * Así funciona igual con "Nombre Producto" que con "NombreProducto".
     */
    protected Connection conectar() throws SQLException {
        Connection con = ConexionBD.getInstancia().getConexion();
        if (reales.isEmpty()) {
            try (ResultSet rs = con.getMetaData().getColumns(con.getCatalog(), null, tabla, "%")) {
                while (rs.next()) {
                    String nombre = rs.getString("COLUMN_NAME");
                    reales.put(normalizar(nombre), nombre);
                    if (normalizar(nombre).equals(normalizar(columnaId))) {
                        idAutomatico = "YES".equalsIgnoreCase(rs.getString("IS_AUTOINCREMENT"));
                    }
                }
            }
            if (reales.isEmpty()) {
                throw new SQLException("No existe la tabla '" + tabla + "' en la base de datos.");
            }
        }
        return con;
    }

    private String real(String columna) throws SQLException {
        String nombre = reales.get(normalizar(columna));
        if (nombre == null) {
            throw new SQLException("La tabla '" + tabla + "' no tiene la columna '" + columna + "'.");
        }
        return nombre;
    }

    /** Nombre real entre comillas invertidas, listo para usar en SQL. */
    protected String col(String columna) throws SQLException {
        return "`" + real(columna) + "`";
    }

    private static String normalizar(String nombre) {
        return nombre.replace(" ", "").replace("_", "").toLowerCase();
    }
}
