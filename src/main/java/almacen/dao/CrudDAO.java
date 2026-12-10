package almacen.dao;

import almacen.modelo.Entidad;
import java.sql.SQLException;
import java.util.List;

/**
 * [PATRÓN DE DISEÑO: DAO (Data Access Object)]
 * Contrato de acceso a datos: las pantallas no conocen el SQL.
 *
 * [PILAR POO: ABSTRACCIÓN] dice QUÉ se puede hacer, no CÓMO.
 */
public interface CrudDAO<T extends Entidad> {
    List<T> listar() throws SQLException;
    void insertar(T entidad) throws SQLException;
    void actualizar(T entidad) throws SQLException;
    void eliminar(int id) throws SQLException;
}
