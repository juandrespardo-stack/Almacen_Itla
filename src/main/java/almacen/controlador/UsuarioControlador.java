package almacen.controlador;

import almacen.dao.UsuarioDAO;
import almacen.modelo.Usuario;
import almacen.seguridad.Password;
import java.sql.SQLException;
import java.util.List;

/**
 * [PATRÓN DE DISEÑO: MVC] Controlador: recibe los datos de la Vista,
 * los valida y usa el Modelo y el DAO.
 */
public class UsuarioControlador {

    public static final String MENSAJE_LOGIN_VACIO =
            "debe ingresar su usuario y contraseña, si no está registrado debe registrarse";

    private final UsuarioDAO dao = new UsuarioDAO();

    public Usuario iniciarSesion(String userName, String clave)
            throws ValidacionException, SQLException {
        if (userName.trim().isEmpty() || clave.isEmpty()) {
            throw new ValidacionException(MENSAJE_LOGIN_VACIO);
        }
        Usuario u = dao.buscarPorUserName(userName.trim());
        if (u == null || !Password.verificar(clave, u.getPassword())) {
            throw new ValidacionException("Usuario o contraseña incorrectos.");
        }
        // Cuenta antigua sin cifrar: se cifra al entrar.
        if (!Password.estaCifrada(u.getPassword())) {
            u.setPassword(Password.cifrar(clave));
            dao.actualizar(u);
        }
        return u;
    }

    public List<Usuario> listar() throws SQLException {
        return dao.listar();
    }

    /**
     * Crea (actual == null) o actualiza un usuario.
     * Al actualizar, la contraseña vacía significa "no cambiarla".
     */
    public void guardar(Usuario actual, String userName, String nombre, String apellido,
                        String telefono, String email, String clave, String confirmacion)
            throws ValidacionException, SQLException {
        userName = Validar.obligatorio(userName, "Nombre de usuario");
        nombre = Validar.obligatorio(nombre, "Nombre");
        apellido = Validar.obligatorio(apellido, "Apellido");
        telefono = Validar.obligatorio(telefono, "Teléfono");
        email = Validar.obligatorio(email, "Correo electrónico");

        boolean cambiaClave = actual == null || !clave.isEmpty() || !confirmacion.isEmpty();
        if (cambiaClave) {
            if (clave.isEmpty()) {
                throw new ValidacionException("Falta el campo: Contraseña");
            }
            if (confirmacion.isEmpty()) {
                throw new ValidacionException("Falta el campo: Confirmar contraseña");
            }
            if (!clave.equals(confirmacion)) {
                throw new ValidacionException("Las contraseñas no coinciden.");
            }
        }
        if (!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new ValidacionException("El correo electrónico no es válido.");
        }

        int id = actual == null ? 0 : actual.getId();
        Usuario repetido = dao.buscarPorUserName(userName);
        if (repetido != null && repetido.getId() != id) {
            throw new ValidacionException("Ese nombre de usuario ya está registrado.");
        }

        String password = cambiaClave ? Password.cifrar(clave) : actual.getPassword();
        Usuario nuevo = new Usuario(id, userName, nombre, apellido, telefono, email, password);
        if (nuevo.esNueva()) {
            dao.insertar(nuevo);
        } else {
            dao.actualizar(nuevo);
        }
    }

    public void eliminar(Usuario usuario) throws SQLException {
        dao.eliminar(usuario.getId());
    }
}
