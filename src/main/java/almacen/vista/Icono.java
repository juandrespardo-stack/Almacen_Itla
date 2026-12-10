package almacen.vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.Icon;

/**
 * Íconos dibujados con Java2D (no requieren archivos de imagen).
 *
 * [PILAR POO: ABSTRACCIÓN] la base prepara el lienzo y dibujar() es abstracto.
 * [PILAR POO: POLIMORFISMO] cada ícono dibuja algo distinto.
 */
abstract class Icono implements Icon {

    @Override
    public int getIconWidth() { return 64; }

    @Override
    public int getIconHeight() { return 64; }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(x, y);
        g2.setColor(new Color(0x1F4E79));
        dibujar(g2);
        g2.dispose();
    }

    protected abstract void dibujar(Graphics2D g);

    /** [PILAR POO: HERENCIA] silueta de una persona. */
    static class Usuarios extends Icono {
        @Override
        protected void dibujar(Graphics2D g) {
            g.fillOval(20, 6, 24, 24);
            g.fillArc(8, 34, 48, 48, 0, 180);
        }
    }

    /** [PILAR POO: HERENCIA] una caja de almacén. */
    static class Productos extends Icono {
        @Override
        protected void dibujar(Graphics2D g) {
            g.fillRect(8, 20, 48, 38);
            g.fillRect(5, 8, 54, 10);
            g.setColor(Color.WHITE);
            g.fillRect(24, 26, 16, 6);
        }
    }
}
