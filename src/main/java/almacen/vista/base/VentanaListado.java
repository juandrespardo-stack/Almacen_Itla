package almacen.vista.base;

import almacen.modelo.Entidad;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana con una tabla, botones de acción y botón Volver.
 *
 * [PILAR POO: ABSTRACCIÓN] las hijas solo dicen qué columnas y datos mostrar.
 * [PATRÓN OBSERVER] implementa DatosListener para refrescarse sola.
 */
public abstract class VentanaListado<T extends Entidad> extends VentanaBase implements DatosListener {
    private static final long serialVersionUID = 1L;

    protected final JTable tabla = new JTable();
    protected final JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    private final transient Runnable alVolver;
    private transient List<T> elementos = new ArrayList<>();
    private DefaultTableModel modelo;

    protected VentanaListado(String titulo, Runnable alVolver) {
        super(titulo);
        this.alVolver = alVolver;
    }

    // [PILAR POO: POLIMORFISMO] cada listado implementa estos métodos.
    protected abstract String encabezado();

    protected abstract String[] columnas();

    protected abstract Object[] aFila(T elemento);

    protected abstract List<T> cargar() throws SQLException;

    /** Las hijas lo llaman al final de su constructor. */
    protected void construir() {
        modelo = new DefaultTableModel(columnas(), 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla.setModel(modelo);
        Tema.tabla(tabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);

        JButton volver = Tema.boton("Volver", Tema.SECUNDARIO);
        volver.addActionListener(e -> volver());

        JPanel barra = new JPanel(new BorderLayout());
        barra.add(volver, BorderLayout.WEST);
        barra.add(acciones, BorderLayout.EAST);

        JScrollPane desplazable = new JScrollPane(tabla);
        desplazable.getViewport().setBackground(Color.WHITE);

        JPanel contenido = new JPanel(new BorderLayout(0, 10));
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        contenido.add(desplazable, BorderLayout.CENTER);
        contenido.add(barra, BorderLayout.SOUTH);
        JPanel pantalla = new JPanel(new BorderLayout());
        pantalla.add(Tema.encabezado(encabezado()), BorderLayout.NORTH);
        pantalla.add(contenido, BorderLayout.CENTER);
        setContentPane(pantalla);

        // Cerrar con la X equivale a Volver.
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                volver();
            }
        });
        mostrarCentrada(820, 500);
        datosCambiados();
    }

    private void volver() {
        dispose();
        alVolver.run();
    }

    @Override
    public void datosCambiados() {
        try {
            elementos = cargar();
            modelo.setRowCount(0);
            for (T elemento : elementos) {
                modelo.addRow(aFila(elemento));
            }
        } catch (SQLException e) {
            Mensajes.errorBD(this, e);
        }
    }

    /** Elemento de la fila indicada, o null si no hay ninguna. */
    protected T elementoEn(int fila) {
        return fila < 0 || fila >= elementos.size() ? null : elementos.get(fila);
    }
}
