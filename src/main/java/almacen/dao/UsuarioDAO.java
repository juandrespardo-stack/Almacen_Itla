package almacen.dao;

import almacen.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** [PATRÓN DAO] y [PILAR POO: HERENCIA] SQL de la tabla usuarios. */
public class UsuarioDAO extends AbstractDAO<Usuario> {

    public UsuarioDAO() {
        super("usuarios", "id",
                "usuario", "nombre", "apellido", "telefono", "correo", "password");
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected Usuario mapear(ResultSet f) throws SQLException {
        return new Usuario(leerId(f), texto(f, "usuario"), texto(f, "nombre"),
                texto(f, "apellido"), texto(f, "telefono"), texto(f, "correo"),
                texto(f, "password"));
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected Object[] valores(Usuario u) {
        return new Object[] {u.getUserName(), u.getNombre(), u.getApellido(),
                u.getTelefono(), u.getEmail(), u.getPassword()};
    }

    /** Devuelve el usuario con ese nombre de usuario, o null si no existe. */
    public Usuario buscarPorUserName(String userName) throws SQLException {
        Connection con = conectar();
        String sql = "SELECT * FROM usuarios WHERE " + col("usuario") + " = ?" + filtroActivo() + " LIMIT 1";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userName);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }
}
