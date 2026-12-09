package Modelo;

/**
 * Guarda los clientes en 4 vectores paralelos (RF-09) y calcula el préstamo (RF-07, RF-08).
 * La posición i de cada vector corresponde al mismo cliente.
 */
public class GestorClientes {
    public static final double UMBRAL = 3000000;
    private static final int CAPACIDAD = 100;

    private final String[] nombres = new String[CAPACIDAD];
    private final String[] fechasNacimiento = new String[CAPACIDAD];
    private final String[] profesiones = new String[CAPACIDAD];
    private final double[] promedios = new double[CAPACIDAD];
    private int total = 0;

    public double promedio(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3.0;
    }

    /** Aprobado solo si el promedio es MAYOR a 3.000.000; si no, rechazado. */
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

    public int getTotal() { return total; }
        /** Texto con el contenido de los 4 vectores, una fila por cliente (posición i). */
    public String resumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("VECTORES (posición | nombres[] | fechasNacimiento[] | profesiones[] | promedios[])\n");
        for (int i = 0; i < total; i++) {
            sb.append(i).append(" | ").append(nombres[i]).append(" | ")
              .append(fechasNacimiento[i]).append(" | ").append(profesiones[i])
              .append(" | ").append(String.format("%,.0f", promedios[i])).append("\n");
        }
        if (total == 0) sb.append("(aún no hay clientes guardados)\n");
        return sb.toString();
    }
}
