package Vista;

import java.awt.*;
import javax.swing.*;

/** Ventana 1: inicio de sesión moderno. */
public class VentanaLogin extends JFrame {
    private final JTextField txtUsuario = new JTextField(18);
    private final JPasswordField txtClave = new JPasswordField(18);
    private final JButton btnIngresar = Estilo.boton("Iniciar sesión");
    private final JLabel lblMensaje = new JLabel(" ");

    public VentanaLogin() {
        super("Banco Arroyo — Acceso Administrativo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel raiz = new JPanel(new GridBagLayout());
        raiz.setBackground(Estilo.FONDO);

        Estilo.estilizarCampo(txtUsuario);
        Estilo.estilizarCampo(txtClave);

        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(Estilo.bordeTarjeta());

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridwidth = 2; c.insets = new Insets(6, 0, 6, 0);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridy = 0; tarjeta.add(Estilo.logo(44, Estilo.PRIMARIO), c);
        c.gridy = 1; c.insets = new Insets(10, 0, 2, 0);
        JLabel titulo = new JLabel("Portal Administrativo");
        titulo.setFont(Estilo.TITULO); titulo.setForeground(Estilo.PRIMARIO);
        tarjeta.add(titulo, c);

        c.gridy = 2; c.insets = new Insets(0, 0, 14, 0);
        JLabel sub = new JLabel("Ingrese sus credenciales para gestionar créditos");
        sub.setFont(Estilo.NORMAL); sub.setForeground(Estilo.TEXTO);
        tarjeta.add(sub, c);

        c.insets = new Insets(4, 0, 4, 0);
        c.gridy = 3; tarjeta.add(etiqueta("Usuario"), c);
        c.gridy = 4; tarjeta.add(txtUsuario, c);
        c.gridy = 5; tarjeta.add(etiqueta("Contraseña"), c);
        c.gridy = 6; tarjeta.add(txtClave, c);

        c.gridy = 7; c.insets = new Insets(8, 0, 8, 0);
        lblMensaje.setForeground(Estilo.ROJO); lblMensaje.setFont(Estilo.NEGRITA);
        tarjeta.add(lblMensaje, c);

        c.gridy = 8; tarjeta.add(btnIngresar, c);

        raiz.add(tarjeta);
        setContentPane(raiz);
        getRootPane().setDefaultButton(btnIngresar);
        setSize(480, 500);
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
