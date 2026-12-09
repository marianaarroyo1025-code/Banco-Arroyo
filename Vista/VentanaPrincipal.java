package Vista;

import java.awt.*;
import javax.swing.*;

/** Ventana 2: tres pestañas superiores (Quiénes somos, Registro de clientes, Cerrar sesión). */
public class VentanaPrincipal extends JFrame {
    public static final int TAB_QUIENES = 0, TAB_REGISTRO = 1, TAB_CERRAR = 2;

    private final JTabbedPane pestanas = new JTabbedPane(JTabbedPane.TOP);
    private final JButton btnVideo = Estilo.boton("Ver video corporativo");
    private final JButton btnGuardar = Estilo.boton("Guardar");
    private final JTextField txtNombre = new JTextField(20);
    private final JTextField txtFecha = new JTextField(20);
    private final JTextField txtProfesion = new JTextField(20);
    private final JTextField txtSalario1 = new JTextField(20);
    private final JTextField txtSalario2 = new JTextField(20);
    private final JTextField txtSalario3 = new JTextField(20);
    private final JLabel lblResultado = new JLabel(" ");
    private final JTextArea txtVectores = new JTextArea(7, 48);

    public VentanaPrincipal() {
        super("Banco Arroyo - Gestión de clientes");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel raiz = new JPanel(new BorderLayout());
        JPanel encabezado = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        encabezado.setBackground(Color.WHITE);
        encabezado.add(Estilo.logo(40));
        raiz.add(encabezado, BorderLayout.NORTH);

        pestanas.setFont(Estilo.NEGRITA);
        pestanas.addTab("Quiénes somos", panelQuienesSomos());
        pestanas.addTab("Registro de clientes", panelFormulario());
        pestanas.addTab("Cerrar sesión", new JPanel());
        raiz.add(pestanas, BorderLayout.CENTER);

        setContentPane(raiz);
        setSize(760, 760);
        setLocationRelativeTo(null);
    }

    private JPanel panelQuienesSomos() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilo.FONDO);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        c.insets = new Insets(10, 30, 10, 30);

        c.gridy = 0; p.add(bloque("Misión",
            "Facilitar el acceso a préstamos de dinero de forma 100 % digital, rápida y transparente, "
          + "para que cada colombiano pueda cumplir sus metas sin filas ni trámites innecesarios."), c);
        c.gridy = 1; p.add(bloque("Visión",
            "Ser en 2030 la plataforma de crédito digital más confiable de Colombia, reconocida por "
          + "su servicio humano, su innovación y su compromiso con la inclusión financiera."), c);
        c.gridy = 2; c.fill = GridBagConstraints.NONE; c.insets = new Insets(20, 30, 10, 30);
        p.add(btnVideo, c);
        return p;
    }

    private JPanel bloque(String titulo, String texto) {
        JPanel b = new JPanel(new BorderLayout(0, 6));
        b.setBackground(Color.WHITE);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, Estilo.ACENTO),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        JLabel t = new JLabel(titulo); t.setFont(Estilo.TITULO); t.setForeground(Estilo.PRIMARIO);
        JTextArea a = new JTextArea(texto);
        a.setLineWrap(true); a.setWrapStyleWord(true); a.setEditable(false);
        a.setFont(Estilo.NORMAL); a.setForeground(Estilo.TEXTO); a.setOpaque(false);
        b.add(t, BorderLayout.NORTH); b.add(a, BorderLayout.CENTER);
        return b;
    }

    private JPanel panelFormulario() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilo.FONDO);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 30, 8, 10); c.anchor = GridBagConstraints.WEST;

        String[] etiquetas = {"Primer nombre", "Fecha de nacimiento (dd/MM/aaaa)", "Profesión",
            "Salario mes 1 (COP)", "Salario mes 2 (COP)", "Salario mes 3 (COP)"};
        JTextField[] campos = {txtNombre, txtFecha, txtProfesion, txtSalario1, txtSalario2, txtSalario3};
        for (int i = 0; i < etiquetas.length; i++) {
            c.gridy = i; c.gridx = 0;
            JLabel l = new JLabel(etiquetas[i]); l.setFont(Estilo.NEGRITA); l.setForeground(Estilo.TEXTO);
            p.add(l, c);
            c.gridx = 1; p.add(campos[i], c);
        }
        c.gridy = etiquetas.length; c.gridx = 0; c.gridwidth = 2; c.insets = new Insets(18, 30, 8, 10);
        p.add(btnGuardar, c);
        c.gridy++; lblResultado.setFont(Estilo.TITULO); p.add(lblResultado, c);
        txtVectores.setEditable(false);
        txtVectores.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtVectores.setText("VECTORES (aún no hay clientes guardados)");
        c.gridy++; c.insets = new Insets(8, 30, 8, 10);
        p.add(new JScrollPane(txtVectores), c);
        return p;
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
        lblResultado.setForeground(aprobado ? Estilo.ACENTO : Estilo.ROJO);
    }
    public void mostrarVectores(String texto) { txtVectores.setText(texto); }
    public void mostrarMensaje(String m) {
        JOptionPane.showMessageDialog(this, m, "Banco Arroyo", JOptionPane.INFORMATION_MESSAGE);
        
    }

    public void limpiarFormulario() {
        for (JTextField f : new JTextField[]{txtNombre, txtFecha, txtProfesion, txtSalario1, txtSalario2, txtSalario3}) {
            f.setText("");
        }
    }
}
