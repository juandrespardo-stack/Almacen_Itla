package almacen.controlador;

import almacen.dao.CrudDAO;
import almacen.dao.ProductoDAO;
import almacen.modelo.Producto;
import java.sql.SQLException;
import java.util.List;

/** [PATRÓN DE DISEÑO: MVC] Controlador de productos. */
public class ProductoControlador {

    // [PILAR POO: POLIMORFISMO] se usa el DAO a través de su interfaz.
    private final CrudDAO<Producto> dao = new ProductoDAO();

    public List<Producto> listar() throws SQLException {
        return dao.listar();
    }

    /** Crea (actual == null) o actualiza un producto. */
    public void guardar(Producto actual, String nombre, String marca, String categoria,
                        String precio, String cantidad) throws ValidacionException, SQLException {
        Producto p = new Producto(
                actual == null ? 0 : actual.getId(),
                Validar.obligatorio(nombre, "Nombre"),
                Validar.obligatorio(marca, "Marca"),
                Validar.obligatorio(categoria, "Categoría"),
                Validar.numero(precio, "Precio"),
                Validar.numero(cantidad, "Cantidad disponible"));
        if (p.esNueva()) {
            dao.insertar(p);
        } else {
            dao.actualizar(p);
        }
    }

    public void eliminar(Producto producto) throws SQLException {
        dao.eliminar(producto.getId());
    }
}
