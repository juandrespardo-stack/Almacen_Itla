package almacen.vista.base;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

/** Colores, letras y componentes con el mismo estilo en toda la aplicación. */
public final class Tema {

    public static final Color PRIMARIO = new Color(0x1F4E79);
    public static final Color PELIGRO = new Color(0xB3261E);
    public static final Color SECUNDARIO = new Color(0x5F6B7A);
    public static final Color FONDO = new Color(0xF4F6F9);
    private static final Font NORMAL = new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    private Tema() { }

    /** Se llama una vez, antes de crear la primera ventana. */
    public static void aplicar() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Swing mantiene su apariencia por defecto.
        }
        for (String clave : new String[] {"Label.font", "TextField.font", "PasswordField.font",
                "Button.font", "Table.font", "OptionPane.messageFont"}) {
            UIManager.put(clave, new FontUIResource(NORMAL));
        }
        UIManager.put("Panel.background", new ColorUIResource(FONDO));
        UIManager.put("OptionPane.background", new ColorUIResource(FONDO));
    }

    /** Franja azul con el título de la pantalla. */
    public static JLabel encabezado(String texto) {
        JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
        titulo.setOpaque(true);
        titulo.setBackground(PRIMARIO);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(NORMAL.deriveFont(Font.BOLD, 20f));
        titulo.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        return titulo;
    }

    public static JButton boton(String texto, Color color) {
        return new BotonPlano(texto, color);
    }

    public static void campo(JTextField campo) {
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xC5CDD8)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
    }

    public static void tabla(JTable tabla) {
        tabla.setRowHeight(30);
        tabla.setShowVerticalLines(false);
        tabla.setGridColor(new Color(0xE1E6ED));
        tabla.setSelectionBackground(new Color(0xD6E6F5));
        tabla.setSelectionForeground(Color.BLACK);
        tabla.getTableHeader().setBackground(new Color(0xE8EDF3));
        tabla.getTableHeader().setFont(NORMAL.deriveFont(Font.BOLD));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 34));
    }

    /** [PILAR POO: HERENCIA y POLIMORFISMO] JButton que se dibuja a su manera. */
    private static final class BotonPlano extends JButton {
        private static final long serialVersionUID = 1L;
        private final Color color;

        BotonPlano(String texto, Color color) {
            super(texto);
            this.color = color;
            setForeground(Color.WHITE);
            setFont(NORMAL.deriveFont(Font.BOLD));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setRolloverEnabled(true);
            setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boolean resaltado = getModel().isRollover() || isFocusOwner();
            g2.setColor(resaltado ? color.darker() : color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
