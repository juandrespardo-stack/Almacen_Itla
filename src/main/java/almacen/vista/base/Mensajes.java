package almacen.vista.base;

import java.awt.Component;
import javax.swing.JOptionPane;

/** Cuadros de diálogo comunes. */
public final class Mensajes {

    private Mensajes() { }

    public static void informar(Component padre, String texto) {
        JOptionPane.showMessageDialog(padre, texto, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void advertir(Component padre, String texto) {
        JOptionPane.showMessageDialog(padre, texto, "Atención", JOptionPane.WARNING_MESSAGE);
    }

    public static void errorBD(Component padre, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(padre, "Error con la base de datos:\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(Component padre, String pregunta) {
        return JOptionPane.showConfirmDialog(padre, pregunta, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
