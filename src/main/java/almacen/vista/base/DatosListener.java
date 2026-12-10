package almacen.vista.base;

/**
 * [PATRÓN DE DISEÑO: OBSERVER]
 * El formulario avisa que los datos cambiaron y el listado, que está
 * "observando", se actualiza solo.
 */
@FunctionalInterface
public interface DatosListener {
    void datosCambiados();
}
