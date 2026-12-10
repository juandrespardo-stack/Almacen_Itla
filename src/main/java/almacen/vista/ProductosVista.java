package almacen.vista;

import almacen.controlador.ProductoControlador;
import almacen.modelo.Producto;
import almacen.vista.base.Tema;
import almacen.vista.base.VentanaListado;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

/** [PILAR POO: HERENCIA] listado de productos. */
public class ProductosVista extends VentanaListado<Producto> {
    private static final long serialVersionUID = 1L;

    private final transient ProductoControlador controlador = new ProductoControlador();

    public ProductosVista(Runnable alVolver) {
        super("Gestión de productos", alVolver);

        JButton nuevo = Tema.boton("Nuevo", Tema.PRIMARIO);
        nuevo.addActionListener(e -> abrirFormulario(null));
        acciones.add(nuevo);

        // Clic en un producto: abre el formulario con sus datos.
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                Producto p = elementoEn(tabla.rowAtPoint(e.getPoint()));
                if (p != null && SwingUtilities.isLeftMouseButton(e)) {
                    abrirFormulario(p);
                }
            }
        });
        construir();
    }

    private void abrirFormulario(Producto p) {
        new FormularioProducto(this, p, this).setVisible(true);
    }

    @Override
    protected String encabezado() {
        return "Productos de almacén";
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected String[] columnas() {
        return new String[] {"Nombre", "Marca", "Categoría", "Precio", "Cantidad disponible"};
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected Object[] aFila(Producto p) {
        return new Object[] {p.getNombre(), p.getMarca(), p.getCategoria(),
                p.getPrecio(), p.getStock()};
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected List<Producto> cargar() throws SQLException {
        return controlador.listar();
    }
}
