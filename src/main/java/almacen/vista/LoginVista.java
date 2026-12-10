package almacen.vista;

import almacen.controlador.UsuarioControlador;
import almacen.controlador.ValidacionException;
import almacen.modelo.Usuario;
import almacen.vista.base.Mensajes;
import almacen.vista.base.Tema;
import almacen.vista.base.VentanaBase;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/** [PATRÓN MVC] Vista de inicio de sesión. [PILAR POO: HERENCIA] */
public class LoginVista extends VentanaBase {
    private static final long serialVersionUID = 1L;

    private final transient UsuarioControlador controlador = new UsuarioControlador();
    private final JTextField usuario = new JTextField(18);
    private final JPasswordField clave = new JPasswordField(18); // oculta

    public LoginVista() {
        super("Almacén ITLA - Iniciar sesión");

        JButton entrar = Tema.boton("Entrar", Tema.PRIMARIO);
        entrar.addActionListener(e -> entrar());
        JButton registrarse = Tema.boton("Registrarse", Tema.SECUNDARIO);
        registrarse.addActionListener(e ->
                new FormularioUsuario(this, null, () -> Mensajes.informar(this,
                        "Usuario registrado. Ya puede iniciar sesión.")).setVisible(true));

        Tema.campo(usuario);
        Tema.campo(clave);

        JPanel panel = new JPanel(new GridBagLayout());
        poner(panel, new JLabel("Nombre de usuario:"), 0, 0, 1);
        poner(panel, usuario, 1, 0, 1);
        poner(panel, new JLabel("Contraseña:"), 0, 1, 1);
        poner(panel, clave, 1, 1, 1);
        poner(panel, entrar, 0, 2, 2);
        poner(panel, registrarse, 0, 3, 2);
        JPanel pantalla = new JPanel(new BorderLayout());
        pantalla.add(Tema.encabezado("LOGIN"), BorderLayout.NORTH);
        pantalla.add(panel, BorderLayout.CENTER);
        setContentPane(pantalla);

        getRootPane().setDefaultButton(entrar);
        mostrarCentrada(460, 320);
    }

    private void poner(JPanel panel, JComponent c, int x, int y, int ancho) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x;
        g.gridy = y;
        g.gridwidth = ancho;
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;
        panel.add(c, g);
    }

    private void entrar() {
        try {
            Usuario u = controlador.iniciarSesion(usuario.getText(), new String(clave.getPassword()));
            dispose(); // cierra el Login
            new PrincipalVista(u).setVisible(true);
        } catch (ValidacionException e) {
            Mensajes.advertir(this, e.getMessage());
        } catch (SQLException e) {
            Mensajes.errorBD(this, e);
        }
    }
}
