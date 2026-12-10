package almacen.vista.base;

import javax.swing.JFrame;

/**
 * Configuración común de las ventanas.
 *
 * [PILAR POO: HERENCIA] todas las ventanas extienden esta clase,
 * que a su vez extiende JFrame.
 */
public abstract class VentanaBase extends JFrame {
    private static final long serialVersionUID = 1L;

    protected VentanaBase(String titulo) {
        super(titulo);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    /** Ajusta el tamaño y centra la ventana. */
    protected void mostrarCentrada(int ancho, int alto) {
        setSize(ancho, alto);
        setLocationRelativeTo(null);
    }
}
