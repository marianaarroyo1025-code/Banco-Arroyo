package Vista;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.Border;

/** Identidad visual moderna para Banco Arroyo. */
public final class Estilo {
    public static final Color PRIMARIO = Color.decode("#0F172A");     // Azul pizarra oscuro
    public static final Color SECUNDARIO = Color.decode("#1E293B");   // Barra superior
    public static final Color ACENTO = Color.decode("#0D9488");       // Verde azulado moderno
    public static final Color ACENTO_HOVER = Color.decode("#0F766E");
    public static final Color FONDO = Color.decode("#F1F5F9");        // Gris claro suave
    public static final Color TEXTO = Color.decode("#334155");
    public static final Color BORDE = Color.decode("#CBD5E1");
    public static final Color EXITO = Color.decode("#059669");
    public static final Color ROJO = Color.decode("#DC2626");

    public static final Font TITULO = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font SUBTITULO = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 13);

    private Estilo() { }

    public static JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(ACENTO);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(11, 24, 11, 24));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { b.setBackground(ACENTO_HOVER); }
            @Override public void mouseExited(MouseEvent e) { b.setBackground(ACENTO); }
        });
        return b;
    }

    public static void estilizarCampo(JTextField campo) {
        campo.setFont(NORMAL);
        campo.setForeground(PRIMARIO);
        Border linea = BorderFactory.createLineBorder(BORDE, 1, true);
        Border margen = BorderFactory.createEmptyBorder(7, 10, 7, 10);
        campo.setBorder(BorderFactory.createCompoundBorder(linea, margen));
    }

    public static Border bordeTarjeta() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE, 1, true),
            BorderFactory.createEmptyBorder(24, 30, 24, 30)
        );
    }

    /** Logo vectorizado moderno. */
    public static JComponent logo(int tamano, Color colorTexto) {
        return new JComponent() {
            { setPreferredSize(new Dimension(tamano * 6, tamano)); }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACENTO);
                g2.fillRoundRect(0, 0, tamano, tamano, 14, 14);
                g2.setColor(PRIMARIO);
                g2.fillArc(0, 0, tamano, tamano, 210, 130);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, (int) (tamano * 0.58)));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("A", (tamano - fm.stringWidth("A")) / 2,
                        (tamano + fm.getAscent() - fm.getDescent()) / 2);
                g2.setColor(colorTexto);
                g2.setFont(new Font("Segoe UI", Font.BOLD, (int) (tamano * 0.52)));
                g2.drawString("Banco Arroyo", tamano + 12, (int) (tamano * 0.68));
                g2.dispose();
            }
        };
    }
}
