package Vista;

import java.awt.*;
import javax.swing.*;

/** Ventana 2: interfaz principal con pestañas actualizadas. */
public class VentanaPrincipal extends JFrame {
    public static final int TAB_QUIENES = 0, TAB_REGISTRO = 1, TAB_CERRAR = 2;

    private final JTabbedPane pestanas = new JTabbedPane(JTabbedPane.TOP);
    private final JButton btnVideo = Estilo.boton("Ver video corporativo");
    private final JButton btnGuardar = Estilo.boton("Evaluar y guardar cliente");
    private final JTextField txtNombre = new JTextField(22);
    private final JTextField txtFecha = new JTextField(22);
    private final JTextField txtProfesion = new JTextField(22);
    private final JTextField txtSalario1 = new JTextField(22);
    private final JTextField txtSalario2 = new JTextField(22);
    private final JTextField txtSalario3 = new JTextField(22);
    private final JLabel lblResultado = new JLabel("Complete el formulario para evaluar el crédito");
    private final JTextArea txtVectores = new JTextArea(8, 56);

    public VentanaPrincipal() {
        super("Banco Arroyo — Gestión de Préstamos Digitales");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel raiz = new JPanel(new BorderLayout());

        // Barra superior oscura moderna
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(Estilo.SECUNDARIO);
        encabezado.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        encabezado.add(Estilo.logo(38, Color.WHITE), BorderLayout.WEST);

        JLabel badge = new JLabel("Sistema de Evaluación Crediticia");
        badge.setFont(Estilo.NEGRITA);
        badge.setForeground(Color.decode("#94A3B8"));
        encabezado.add(badge, BorderLayout.EAST);

        raiz.add(encabezado, BorderLayout.NORTH);

        pestanas.setFont(Estilo.NEGRITA);
        pestanas.setBackground(Color.WHITE);
        pestanas.addTab("  Quiénes somos  ", panelQuienesSomos());
        pestanas.addTab("  Registro de clientes  ", panelFormulario());
        pestanas.addTab("  Cerrar sesión  ", new JPanel());
        raiz.add(pestanas, BorderLayout.CENTER);

        setContentPane(raiz);
        setSize(820, 780);
        setLocationRelativeTo(null);
    }

    private JPanel panelQuienesSomos() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilo.FONDO);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        c.insets = new Insets(12, 36, 12, 36);

        c.gridy = 0; p.add(bloque("Nuestra Misión",
            "Facilitar el acceso a préstamos de dinero de forma 100 % digital, rápida y transparente, "
          + "para que cada colombiano mayor de edad pueda cumplir sus metas sin filas ni trámites innecesarios."), c);
        c.gridy = 1; p.add(bloque("Nuestra Visión",
            "Ser en 2030 la plataforma de crédito digital más confiable de Colombia, reconocida por "
          + "su servicio humano, su innovación tecnológica y su compromiso con la inclusión financiera."), c);
        c.gridy = 2; c.fill = GridBagConstraints.NONE; c.insets = new Insets(18, 36, 12, 36);
        p.add(btnVideo, c);
        return p;
    }

    private JPanel bloque(String titulo, String texto) {
        JPanel b = new JPanel(new BorderLayout(0, 8));
        b.setBackground(Color.WHITE);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilo.BORDE, 1, true),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, Estilo.ACENTO),
                BorderFactory.createEmptyBorder(18, 20, 18, 20))));
        JLabel t = new JLabel(titulo); t.setFont(Estilo.TITULO); t.setForeground(Estilo.PRIMARIO);
        JTextArea a = new JTextArea(texto);
        a.setLineWrap(true); a.setWrapStyleWord(true); a.setEditable(false);
        a.setFont(Estilo.NORMAL); a.setForeground(Estilo.TEXTO); a.setOpaque(false);
        b.add(t, BorderLayout.NORTH); b.add(a, BorderLayout.CENTER);
        return b;
    }

    private JPanel panelFormulario() {
        JPanel contenedor = new JPanel(new GridBagLayout());
        contenedor.setBackground(Estilo.FONDO);

        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(Estilo.bordeTarjeta());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 16); c.anchor = GridBagConstraints.WEST;

        String[] etiquetas = {
            "Primer nombre",
            "Fecha de nacimiento (dd/MM/aaaa)",
            "Profesión",
            "Salario mes 1 (COP)",
            "Salario mes 2 (COP)",
            "Salario mes 3 (COP)"
        };
        JTextField[] campos = {txtNombre, txtFecha, txtProfesion, txtSalario1, txtSalario2, txtSalario3};

        for (int i = 0; i < etiquetas.length; i++) {
            Estilo.estilizarCampo(campos[i]);
            c.gridy = i; c.gridx = 0;
            JLabel l = new JLabel(etiquetas[i]); l.setFont(Estilo.NEGRITA); l.setForeground(Estilo.TEXTO);
            tarjeta.add(l, c);
            c.gridx = 1; tarjeta.add(campos[i], c);
        }

        c.gridy = etiquetas.length; c.gridx = 0; c.gridwidth = 2;
        c.insets = new Insets(16, 8, 8, 8);
        tarjeta.add(btnGuardar, c);

        c.gridy++;
        lblResultado.setFont(Estilo.SUBTITULO);
        lblResultado.setForeground(Estilo.TEXTO);
        tarjeta.add(lblResultado, c);

        txtVectores.setEditable(false);
        txtVectores.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtVectores.setBackground(Color.decode("#F8FAFC"));
        txtVectores.setForeground(Estilo.PRIMARIO);
        txtVectores.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        txtVectores.setText("  (Aún no hay clientes registrados en los vectores)");

        c.gridy++; c.fill = GridBagConstraints.HORIZONTAL;
        tarjeta.add(new JScrollPane(txtVectores), c);

        contenedor.add(tarjeta);
        return contenedor;
    }

    public JTabbedPane getPestanas() { return pestanas; }
    public JButton getBtnVideo() { return btnVideo; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public String getNombre() { return txtNombre.getText().trim(); }
    public String getFecha() { return txtFecha.getText().trim(); }
    public String getProfesion() { return txtProfesion.getText().trim(); }
    public String getSalario1() { return txtSalario1.getText().trim(); }
    public String getSalario2() { return txtSalario2.getText().trim(); }
    public String getSalario3() { return txtSalario3.getText().trim(); }

    public void mostrarResultado(String texto, boolean aprobado) {
        lblResultado.setText(texto);
        lblResultado.setForeground(aprobado ? Estilo.EXITO : Estilo.ROJO);
    }

    public void mostrarVectores(String texto) {
        txtVectores.setText(texto);
    }

    public void mostrarMensaje(String m) {
        JOptionPane.showMessageDialog(this, m, "Banco Arroyo", JOptionPane.WARNING_MESSAGE);
    }

    public void limpiarFormulario() {
        for (JTextField f : new JTextField[]{txtNombre, txtFecha, txtProfesion, txtSalario1, txtSalario2, txtSalario3}) {
            f.setText("");
        }
    }
}
