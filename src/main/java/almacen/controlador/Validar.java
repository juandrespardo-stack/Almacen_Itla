package almacen.controlador;

/** Validaciones compartidas por los controladores. */
final class Validar {

    private Validar() { }

    static String obligatorio(String valor, String campo) throws ValidacionException {
        String limpio = valor == null ? "" : valor.trim();
        if (limpio.isEmpty()) {
            throw new ValidacionException("Falta el campo: " + campo);
        }
        if (limpio.length() > 140) {
            throw new ValidacionException("El campo " + campo + " admite máximo 140 caracteres.");
        }
        return limpio;
    }

    static int numero(String valor, String campo) throws ValidacionException {
        String limpio = obligatorio(valor, campo);
        try {
            int n = Integer.parseInt(limpio);
            if (n >= 0) {
                return n;
            }
        } catch (NumberFormatException e) {
            // se informa abajo
        }
        throw new ValidacionException("El campo " + campo + " debe ser un número entero, 0 o mayor.");
    }
}
