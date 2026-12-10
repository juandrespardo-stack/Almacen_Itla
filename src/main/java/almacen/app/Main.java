package almacen.app;

import almacen.vista.LoginVista;
import almacen.vista.base.Tema;
import javax.swing.SwingUtilities;

/** Punto de entrada de la aplicación. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Tema.aplicar();
            new LoginVista().setVisible(true);
        });
    }
}
