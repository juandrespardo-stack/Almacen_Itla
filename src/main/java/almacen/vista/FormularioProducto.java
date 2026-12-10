package almacen.vista;

import almacen.controlador.ProductoControlador;
import almacen.controlador.ValidacionException;
import almacen.modelo.Producto;
import almacen.vista.base.DatosListener;
import almacen.vista.base.FormularioBase;
import java.awt.Window;
import java.sql.SQLException;
import javax.swing.JTextField;

/** [PILAR POO: HERENCIA] formulario de producto (nuevo o existente). */
public class FormularioProducto extends FormularioBase {
    private static final long serialVersionUID = 1L;

    private final transient ProductoControlador controlador = new ProductoControlador();
    private final transient Producto producto; // null = nuevo

    private final JTextField nombre = new JTextField(20);
    private final JTextField marca = new JTextField(20);
    private final JTextField categoria = new JTextField(20);
    private final JTextField precio = new JTextField(20);
    private final JTextField cantidad = new JTextField(20);

    public FormularioProducto(Window padre, Producto producto, DatosListener observador) {
        super(padre, producto == null ? "Nuevo producto" : "Editar producto", observador);
        this.producto = producto;

        agregarCampo("Nombre:", nombre);
        agregarCampo("Marca:", marca);
        agregarCampo("Categoría:", categoria);
        agregarCampo("Precio:", precio);
        agregarCampo("Cantidad disponible:", cantidad);

        if (producto != null) {
            nombre.setText(producto.getNombre());
            marca.setText(producto.getMarca());
            categoria.setText(producto.getCategoria());
            precio.setText(String.valueOf(producto.getPrecio()));
            cantidad.setText(String.valueOf(producto.getStock()));
        }
        construir();
    }

    // [PILAR POO: POLIMORFISMO] implementación de los pasos de FormularioBase.
    @Override
    protected void persistir() throws ValidacionException, SQLException {
        controlador.guardar(producto, nombre.getText(), marca.getText(), categoria.getText(),
                precio.getText(), cantidad.getText());
    }

    @Override
    protected boolean permiteEliminar() {
        return producto != null;
    }

    @Override
    protected void borrar() throws SQLException {
        controlador.eliminar(producto);
    }

    @Override
    protected String descripcion() {
        return producto.getDescripcion();
    }
}
