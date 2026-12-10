package Modelo;

import java.time.LocalDate;
import java.time.Period;

/**
 * Guarda los clientes en 4 vectores paralelos y valida reglas de préstamo.
 */
public class GestorClientes {
    public static final double UMBRAL = 3000000;
    public static final int EDAD_MINIMA = 18;
    public static final int EDAD_MAXIMA = 60;
    private static final int CAPACIDAD = 100;

    private final String[] nombres = new String[CAPACIDAD];
    private final String[] fechasNacimiento = new String[CAPACIDAD];
    private final String[] profesiones = new String[CAPACIDAD];
    private final double[] promedios = new double[CAPACIDAD];
    private int total = 0;

    /** Verifica si la edad está en el rango permitido para solicitar préstamo (18 a 60 años). */
    public boolean esEdadValida(LocalDate fechaNacimiento) {
        int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        return edad >= EDAD_MINIMA && edad <= EDAD_MAXIMA;
    }

    public double promedio(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3.0;
    }

    /** Aprobado solo si el promedio es ESTRICTAMENTE MAYOR a 3.000.000. */
    public boolean esAprobado(double promedio) {
        return promedio > UMBRAL;
    }

    public boolean estaLleno() {
        return total >= CAPACIDAD;
    }

    public void guardar(String nombre, String fecha, String profesion, double promedio) {
        if (estaLleno()) {
            throw new IllegalStateException("No hay espacio para más clientes.");
        }
        nombres[total] = nombre;
        fechasNacimiento[total] = fecha;
        profesiones[total] = profesion;
        promedios[total] = promedio;
        total++;
    }

    public int getTotal() {
        return total;
    }

    public String resumen() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-4s | %-16s | %-12s | %-18s | %-15s%n",
                "ID", "NOMBRE", "NACIMIENTO", "PROFESIÓN", "PROMEDIO (COP)"));
        sb.append("--------------------------------------------------------------------------\n");
        for (int i = 0; i < total; i++) {
            sb.append(String.format("%-4d | %-16s | %-12s | %-18s | $%,14.0f%n",
                    i, nombres[i], fechasNacimiento[i], profesiones[i], promedios[i]));
        }
        if (total == 0) {
            sb.append("  (Aún no hay clientes registrados en los vectores)\n");
        }
        return sb.toString();
    }
}
