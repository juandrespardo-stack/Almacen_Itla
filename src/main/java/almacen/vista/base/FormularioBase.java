package almacen.vista.base;

import almacen.controlador.ValidacionException;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Formulario genérico con botones Guardar, Eliminar y Cancelar.
 *
 * [PATRÓN DE DISEÑO: TEMPLATE METHOD]
 * guardar() y eliminar() fijan los pasos (ejecutar, cerrar, avisar) y las
 * subclases solo completan persistir() y borrar().
 *
 * [PILAR POO: ABSTRACCIÓN]
 */
public abstract class FormularioBase extends JDialog {
    private static final long serialVersionUID = 1L;

    private final JPanel campos = new JPanel(new GridBagLayout());
    private final transient DatosListener observador;
    private int filas;

    protected FormularioBase(Window padre, String titulo, DatosListener observador) {
        super(padre, titulo, ModalityType.APPLICATION_MODAL);
        this.observador = observador;
    }

    // [PILAR POO: POLIMORFISMO] pasos que cada formulario resuelve a su manera.
    protected abstract void persistir() throws ValidacionException, SQLException;

    /** Los formularios que permiten eliminar sobrescriben estos dos. */
    protected boolean permiteEliminar() { return false; }

    protected void borrar() throws SQLException {
        throw new UnsupportedOperationException();
    }

    protected String descripcion() { return "este registro"; }

    protected String textoGuardar() { return "Guardar"; }

    protected void agregarCampo(String etiqueta, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = filas++;
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        campos.add(new JLabel(etiqueta), c);
        if (campo instanceof JTextField texto) {
            Tema.campo(texto);
        }
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        campos.add(campo, c);
    }

    /** Las hijas lo llaman después de agregar sus campos. */
    protected void construir() {
        JButton guardar = Tema.boton(textoGuardar(), Tema.PRIMARIO);
        guardar.addActionListener(e -> guardar());
        JButton cancelar = Tema.boton("Cancelar", Tema.SECUNDARIO);
        cancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(guardar);
        if (permiteEliminar()) {
            JButton eliminar = Tema.boton("Eliminar", Tema.PELIGRO);
            eliminar.addActionListener(e -> eliminar());
            botones.add(eliminar);
        }
        botones.add(cancelar);

        JPanel contenido = new JPanel(new BorderLayout(0, 10));
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        contenido.add(campos, BorderLayout.CENTER);
        contenido.add(botones, BorderLayout.SOUTH);
        JPanel pantalla = new JPanel(new BorderLayout());
        pantalla.add(Tema.encabezado(getTitle()), BorderLayout.NORTH);
        pantalla.add(contenido, BorderLayout.CENTER);
        setContentPane(pantalla);

        getRootPane().setDefaultButton(guardar);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(getOwner());
    }

    /** [TEMPLATE METHOD] privado: las hijas no pueden cambiar el orden. */
    private void guardar() {
        try {
            persistir();
            terminar();
        } catch (ValidacionException e) {
            Mensajes.advertir(this, e.getMessage());
        } catch (SQLException e) {
            Mensajes.errorBD(this, e);
        }
    }

    private void eliminar() {
        if (!Mensajes.confirmar(this, "¿Seguro que desea eliminar " + descripcion() + "?")) {
            return;
        }
        try {
            borrar();
            terminar();
        } catch (SQLException e) {
            Mensajes.errorBD(this, e);
        }
    }

    /** Cierra la ventana y actualiza el listado. */
    private void terminar() {
        dispose();
        observador.datosCambiados(); // [OBSERVER] avisa al listado
    }
}
