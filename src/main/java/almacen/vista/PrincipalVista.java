package almacen.vista;

import almacen.modelo.Usuario;
import almacen.vista.base.Tema;
import almacen.vista.base.VentanaBase;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/** Pantalla principal con los accesos a Usuarios y Productos. */
public class PrincipalVista extends VentanaBase {
    private static final long serialVersionUID = 1L;

    public PrincipalVista(Usuario actual) {
        super("Almacén ITLA - Principal");

        Runnable volver = () -> setVisible(true);

        JButton usuarios = botonConIcono("Usuarios", new Icono.Usuarios());
        usuarios.addActionListener(e -> {
            setVisible(false);
            new UsuariosVista(actual, volver).setVisible(true);
        });
        JButton productos = botonConIcono("Productos", new Icono.Productos());
        productos.addActionListener(e -> {
            setVisible(false);
            new ProductosVista(volver).setVisible(true);
        });
        JButton salir = Tema.boton("Cerrar sesión", Tema.PELIGRO);
        salir.addActionListener(e -> {
            dispose();
            new LoginVista().setVisible(true);
        });

        JPanel centro = new JPanel(new GridLayout(1, 2, 16, 0));
        centro.add(usuarios);
        centro.add(productos);
        JPanel arriba = new JPanel(new BorderLayout(10, 0));
        arriba.add(new JLabel("Bienvenido, " + actual.getNombre()), BorderLayout.WEST);
        arriba.add(salir, BorderLayout.EAST);

        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        contenido.add(arriba, BorderLayout.NORTH);
        contenido.add(centro, BorderLayout.CENTER);

        JPanel pantalla = new JPanel(new BorderLayout());
        pantalla.add(Tema.encabezado("Sistema de Almacén"), BorderLayout.NORTH);
        pantalla.add(contenido, BorderLayout.CENTER);
        setContentPane(pantalla);
        mostrarCentrada(500, 360);
    }

    private JButton botonConIcono(String texto, Icon icono) {
        JButton boton = new JButton(texto, icono);
        boton.setVerticalTextPosition(SwingConstants.BOTTOM);
        boton.setHorizontalTextPosition(SwingConstants.CENTER);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0xC5CDD8)));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }
}
