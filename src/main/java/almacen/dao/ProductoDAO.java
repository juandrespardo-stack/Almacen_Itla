package almacen.dao;

import almacen.modelo.Producto;
import java.sql.ResultSet;
import java.sql.SQLException;

/** [PATRÓN DAO] y [PILAR POO: HERENCIA] SQL de la tabla productos. */
public class ProductoDAO extends AbstractDAO<Producto> {

    public ProductoDAO() {
        super("productos", "id", "nombre", "marca", "categoria", "precio", "cantidad");
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected Producto mapear(ResultSet f) throws SQLException {
        return new Producto(leerId(f), texto(f, "nombre"), texto(f, "marca"),
                texto(f, "categoria"), entero(f, "precio"),
                entero(f, "cantidad"));
    }

    @Override // [PILAR POO: POLIMORFISMO]
    protected Object[] valores(Producto p) {
        return new Object[] {p.getNombre(), p.getMarca(), p.getCategoria(),
                p.getPrecio(), p.getStock()};
    }
}
