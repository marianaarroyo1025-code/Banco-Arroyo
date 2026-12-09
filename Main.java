import Controlador.Controlador;
import Modelo.Autenticador;
import Modelo.GestorClientes;
import Vista.VentanaLogin;
import Vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

/** Punto de entrada: ensambla modelo, vistas y controlador (MVC). */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Controlador(
            new VentanaLogin(), new VentanaPrincipal(),
            new Autenticador(), new GestorClientes()).iniciar());
    }
}
