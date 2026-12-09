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

public class Controlador {
    private static final String URL_VIDEO = "https://youtube.com";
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
            if (principal.getPestanas().getSelectedIndex() == VentanaPrincipal.TAB_CERRAR) {
                cerrarSesion();
            }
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
            login.mostrarError("Credenciales inválidas. Verifique usuario y contraseña.");
        }
    }

    private void abrirVideo() {
        try {
            Desktop.getDesktop().browse(new URI(URL_VIDEO));
        } catch (Exception ex) {
            principal.mostrarMensaje("No se pudo abrir el navegador. Enlace: " + URL_VIDEO);
        }
    }

    private void guardar() {
        try {
            String nombre = principal.getNombre();
            String profesion = principal.getProfesion();
            if (nombre.isEmpty() || profesion.isEmpty()) {
                principal.mostrarMensaje("Por favor, complete el nombre y la profesión.");
                return;
            }

            LocalDate nacimiento = LocalDate.parse(principal.getFecha(), FORMATO);
            if (nacimiento.isAfter(LocalDate.now())) {
                principal.mostrarMensaje("La fecha de nacimiento no puede ser futura.");
                return;
            }

            // Validación estricta de mayoría de edad (18 años)
            if (!gestor.esMayorDeEdad(nacimiento)) {
                principal.mostrarResultado("Préstamo DENEGADO: El solicitante es menor de 18 años.", false);
                principal.mostrarMensaje("No es posible solicitar un préstamo si tiene menos de 18 años.");
                return;
            }

            double s1 = leerSalario(principal.getSalario1());
            double s2 = leerSalario(principal.getSalario2());
            double s3 = leerSalario(principal.getSalario3());

            if (gestor.estaLleno()) {
                principal.mostrarMensaje("Capacidad máxima de clientes alcanzada (100).");
                return;
            }

            double promedio = gestor.promedio(s1, s2, s3);
            boolean aprobado = gestor.esAprobado(promedio);
            gestor.guardar(nombre, principal.getFecha(), profesion, promedio);

            String prom = NumberFormat.getCurrencyInstance(new Locale("es", "CO")).format(promedio);
            if (aprobado) {
                principal.mostrarResultado("Préstamo APROBADO — Promedio: " + prom, true);
            } else {
                principal.mostrarResultado("Préstamo RECHAZADO — Promedio insuficiente: " + prom, false);
            }

            principal.mostrarVectores(gestor.resumen());
            principal.limpiarFormulario();

        } catch (DateTimeParseException ex) {
            principal.mostrarMensaje("Formato de fecha inválido. Use dd/MM/aaaa (ejemplo: 20/05/1995).");
        } catch (NumberFormatException ex) {
            principal.mostrarMensaje("Ingrese salarios numéricos válidos y positivos, sin puntos ni comas.");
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
