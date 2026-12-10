package almacen.vista;

import almacen.controlador.UsuarioControlador;
import almacen.controlador.ValidacionException;
import almacen.modelo.Usuario;
import almacen.vista.base.DatosListener;
import almacen.vista.base.FormularioBase;
import java.awt.Window;
import java.sql.SQLException;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/** [PILAR POO: HERENCIA] formulario para registrar o actualizar usuarios. */
public class FormularioUsuario extends FormularioBase {
    private static final long serialVersionUID = 1L;

    private final transient UsuarioControlador controlador = new UsuarioControlador();
    private final transient Usuario usuario; // null = nuevo

    private final JTextField userName = new JTextField(20);
    private final JTextField nombre = new JTextField(20);
    private final JTextField apellido = new JTextField(20);
    private final JTextField telefono = new JTextField(20);
    private final JTextField email = new JTextField(20);
    private final JPasswordField clave = new JPasswordField(20);
    private final JPasswordField confirmacion = new JPasswordField(20);

    public FormularioUsuario(Window padre, Usuario usuario, DatosListener observador) {
        super(padre, usuario == null ? "Registro de usuario" : "Actualizar usuario", observador);
        this.usuario = usuario;

        agregarCampo("Nombre de usuario:", userName);
        agregarCampo("Nombre:", nombre);
        agregarCampo("Apellido:", apellido);
        agregarCampo("Teléfono:", telefono);
        agregarCampo("Correo electrónico:", email);
        agregarCampo(usuario == null ? "Contraseña:" : "Nueva contraseña (opcional):", clave);
        agregarCampo("Confirmar contraseña:", confirmacion);

        if (usuario != null) {
            userName.setText(usuario.getUserName());
            nombre.setText(usuario.getNombre());
            apellido.setText(usuario.getApellido());
            telefono.setText(usuario.getTelefono());
            email.setText(usuario.getEmail());
        }
        construir();
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected String textoGuardar() {
        return usuario == null ? "Registrar" : "Guardar";
    }

    @Override // [PILAR POO: POLIMORFISMO] paso del Template Method
    protected void persistir() throws ValidacionException, SQLException {
        controlador.guardar(usuario, userName.getText(), nombre.getText(), apellido.getText(),
                telefono.getText(), email.getText(),
                new String(clave.getPassword()), new String(confirmacion.getPassword()));
    }
}
