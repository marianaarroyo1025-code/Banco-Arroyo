package Vista;

import java.awt.*;
import javax.swing.*;

/** Paleta de colores, tipografías y logo (identidad visual). */
public final class Estilo {
    public static final Color PRIMARIO = Color.decode("#0E5A8A");
    public static final Color ACENTO = Color.decode("#19B5A5");
    public static final Color FONDO = Color.decode("#F2F8FB");
    public static final Color TEXTO = Color.decode("#14283A");
    public static final Color ROJO = Color.decode("#C0392B");

    public static final Font TITULO = new Font("SansSerif", Font.BOLD, 22);
    public static final Font NORMAL = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font NEGRITA = new Font("SansSerif", Font.BOLD, 14);

    private Estilo() { }

    public static JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setFont(NEGRITA);
        b.setBackground(ACENTO);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Logo dibujado por código: círculo morado con una "A" y el nombre. */
    public static JComponent logo(int tamano) {
        return new JComponent() {
            { setPreferredSize(new Dimension(tamano * 6, tamano)); }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PRIMARIO);
                g2.fillOval(0, 0, tamano, tamano);
                g2.setColor(ACENTO);
                g2.fillArc(0, 0, tamano, tamano, 200, 140);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, (int) (tamano * 0.6)));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("A", (tamano - fm.stringWidth("A")) / 2,
                        (tamano + fm.getAscent() - fm.getDescent()) / 2);
                g2.setColor(PRIMARIO);
                g2.setFont(new Font("SansSerif", Font.BOLD, (int) (tamano * 0.5)));
                g2.drawString("Banco Arroyo", tamano + 10, (int) (tamano * 0.68));
                g2.dispose();
            }
        };
    }
}
