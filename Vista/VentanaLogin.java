package Vista;

import java.awt.*;
import javax.swing.*;

/** Ventana 1: inicio de sesión. */
public class VentanaLogin extends JFrame {
    private final JTextField txtUsuario = new JTextField(16);
    private final JPasswordField txtClave = new JPasswordField(16);
    private final JButton btnIngresar = Estilo.boton("Ingresar");
    private final JLabel lblMensaje = new JLabel(" ");

    public VentanaLogin() {
        super("Banco Arroyo - Inicio de sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel raiz = new JPanel(new GridBagLayout());
        raiz.setBackground(Estilo.FONDO);

        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridwidth = 2; c.insets = new Insets(6, 0, 6, 0);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridy = 0; tarjeta.add(Estilo.logo(48), c);
        c.gridy = 1;
        JLabel titulo = new JLabel("Bienvenido, administrador");
        titulo.setFont(Estilo.TITULO); titulo.setForeground(Estilo.PRIMARIO);
        tarjeta.add(titulo, c);

        c.gridwidth = 1; c.gridy = 2; c.gridx = 0; tarjeta.add(etiqueta("Usuario"), c);
        c.gridx = 1; tarjeta.add(txtUsuario, c);
        c.gridy = 3; c.gridx = 0; tarjeta.add(etiqueta("Contraseña"), c);
        c.gridx = 1; tarjeta.add(txtClave, c);

        c.gridy = 4; c.gridx = 0; c.gridwidth = 2;
        lblMensaje.setForeground(Estilo.ROJO); lblMensaje.setFont(Estilo.NORMAL);
        tarjeta.add(lblMensaje, c);
        c.gridy = 5; tarjeta.add(btnIngresar, c);

        raiz.add(tarjeta);
        setContentPane(raiz);
        getRootPane().setDefaultButton(btnIngresar);
        setSize(520, 440);
        setLocationRelativeTo(null);
    }

    private JLabel etiqueta(String t) {
        JLabel l = new JLabel(t); l.setFont(Estilo.NEGRITA); l.setForeground(Estilo.TEXTO); return l;
    }

    public String getUsuario() { return txtUsuario.getText().trim(); }
    public String getClave() { return new String(txtClave.getPassword()); }
    public JButton getBtnIngresar() { return btnIngresar; }
    public void mostrarError(String m) { lblMensaje.setText(m); }
    public void limpiar() { txtUsuario.setText(""); txtClave.setText(""); lblMensaje.setText(" "); }
}
