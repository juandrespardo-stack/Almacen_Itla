package almacen.controlador;

/** Error en los datos escritos por el usuario. [PILAR POO: HERENCIA] */
public class ValidacionException extends Exception {
    private static final long serialVersionUID = 1L;

    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
