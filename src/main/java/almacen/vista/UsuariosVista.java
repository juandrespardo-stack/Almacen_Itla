package almacen.vista;

import almacen.controlador.UsuarioControlador;
import almacen.modelo.Usuario;
import almacen.vista.base.Mensajes;
import almacen.vista.base.Tema;
import almacen.vista.base.VentanaListado;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;

/** [PILAR POO: HERENCIA] listado de usuarios. */
public class UsuariosVista extends VentanaListado<Usuario> {
    private static final long serialVersionUID = 1L;

    private final transient UsuarioControlador controlador = new UsuarioControlador();
    private final transient Usuario actual;

    public UsuariosVista(Usuario actual, Runnable alVolver) {
        super("Gestión de usuarios", alVolver);
        this.actual = actual;

        JButton nuevo = Tema.boton("Nuevo", Tema.PRIMARIO);
        nuevo.addActionListener(e -> new FormularioUsuario(this, null, this).setVisible(true));
        JButton actualizar = Tema.boton("Actualizar", Tema.PRIMARIO);
        actualizar.addActionListener(e -> actualizar());
        JButton eliminar = Tema.boton("Eliminar", Tema.PELIGRO);
        eliminar.addActionListener(e -> eliminar());
        acciones.add(nuevo);
        acciones.add(actualizar);
        acciones.add(eliminar);
        construir();
    }

    @Override
    protected String encabezado() {
        return "Usuarios registrados";
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected String[] columnas() {
        return new String[] {"Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario"};
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected Object[] aFila(Usuario u) {
        return new Object[] {u.getNombre(), u.getApellido(), u.getTelefono(),
                u.getEmail(), u.getUserName()};
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected List<Usuario> cargar() throws SQLException {
        return controlador.listar();
    }

    private Usuario seleccionado() {
        Usuario u = elementoEn(tabla.getSelectedRow());
        if (u == null) {
            Mensajes.advertir(this, "Seleccione un usuario de la lista.");
        }
        return u;
    }

    private void actualizar() {
        Usuario u = seleccionado();
        if (u != null) {
            new FormularioUsuario(this, u, this).setVisible(true);
        }
    }

    private void eliminar() {
        Usuario u = seleccionado();
        if (u == null) {
            return;
        }
        if (u.getId() == actual.getId()) {
            Mensajes.advertir(this, "No puede eliminar el usuario con el que inició sesión.");
            return;
        }
        if (!Mensajes.confirmar(this, "¿Seguro que desea eliminar " + u.getDescripcion() + "?")) {
            return;
        }
        try {
            controlador.eliminar(u);
            datosCambiados();
        } catch (SQLException e) {
            Mensajes.errorBD(this, e);
        }
    }
}
