package Controlador;

import Modelo.Autenticador;
import Modelo.GestorClientes;
import Vista.VentanaLogin;
import Vista.VentanaPrincipal;
import java.awt.Desktop;
import java.net.URI;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

/** Conecta las dos ventanas con el modelo: login, video, registro de clientes y cierre de sesión. */
public class Controlador {
    // Reemplace por el enlace real del video corporativo.
    private static final String URL_VIDEO = "https://www.youtube.com/";
    private static final DateTimeFormatter FORMATO =
        DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final VentanaLogin login;
    private final VentanaPrincipal principal;
    private final Autenticador autenticador;
    private final GestorClientes gestor;

    public Controlador(VentanaLogin login, VentanaPrincipal principal,
                       Autenticador autenticador, GestorClientes gestor) {
        this.login = login;
        this.principal = principal;
        this.autenticador = autenticador;
        this.gestor = gestor;

        login.getBtnIngresar().addActionListener(e -> ingresar());
        principal.getBtnVideo().addActionListener(e -> abrirVideo());
        principal.getBtnGuardar().addActionListener(e -> guardar());
        principal.getPestanas().addChangeListener(e -> {
            if (principal.getPestanas().getSelectedIndex() == VentanaPrincipal.TAB_CERRAR) cerrarSesion();
        });
    }

    public void iniciar() {
        mostrarLogin();
    }

    private void mostrarLogin() {
        login.limpiar();
        login.setVisible(true);
    }

    private void ingresar() {
        if (autenticador.validar(login.getUsuario(), login.getClave())) {
            login.setVisible(false);
            principal.getPestanas().setSelectedIndex(VentanaPrincipal.TAB_QUIENES);
            principal.setVisible(true);
        } else {
            login.mostrarError("Usuario o contraseña incorrectos.");
        }
    }

    private void abrirVideo() {
        try {
            Desktop.getDesktop().browse(new URI(URL_VIDEO));
        } catch (Exception ex) {
            principal.mostrarMensaje("No se pudo abrir el video. Enlace: " + URL_VIDEO);
        }
    }

    private void guardar() {
        try {
            String nombre = principal.getNombre();
            String profesion = principal.getProfesion();
            if (nombre.isEmpty() || profesion.isEmpty()) {
                principal.mostrarMensaje("El nombre y la profesión son obligatorios.");
                return;
            }
            LocalDate nacimiento = LocalDate.parse(principal.getFecha(), FORMATO);
            if (nacimiento.isAfter(LocalDate.now())) {
                principal.mostrarMensaje("La fecha de nacimiento no puede ser futura.");
                return;
            }
            double s1 = leerSalario(principal.getSalario1());
            double s2 = leerSalario(principal.getSalario2());
            double s3 = leerSalario(principal.getSalario3());
            if (gestor.estaLleno()) {
                principal.mostrarMensaje("Se alcanzó el máximo de clientes almacenados.");
                return;
            }
            double promedio = gestor.promedio(s1, s2, s3);
            boolean aprobado = gestor.esAprobado(promedio);
            gestor.guardar(nombre, principal.getFecha(), profesion, promedio);

            String prom = NumberFormat.getCurrencyInstance(new Locale("es", "CO")).format(promedio);
            principal.mostrarResultado((aprobado ? "Préstamo APROBADO" : "Préstamo RECHAZADO")
                + " (promedio " + prom + ")", aprobado);
            principal.mostrarVectores(gestor.resumen());
            principal.limpiarFormulario();
        } catch (DateTimeParseException ex) {
            principal.mostrarMensaje("Fecha inválida. Use el formato dd/MM/aaaa (ej. 15/08/1998).");
        } catch (NumberFormatException ex) {
            principal.mostrarMensaje("Los salarios deben ser números positivos, sin puntos ni letras.");
        }
    }

    private double leerSalario(String texto) {
        double v = Double.parseDouble(texto);
        if (v < 0) throw new NumberFormatException("negativo");
        return v;
    }

    private void cerrarSesion() {
        principal.setVisible(false);
        principal.getPestanas().setSelectedIndex(VentanaPrincipal.TAB_QUIENES);
        mostrarLogin();
    }
}
