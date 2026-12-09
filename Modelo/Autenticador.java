package Modelo;

/** Valida las credenciales del administrador (RF-01). */
public class Autenticador {
    private static final String USUARIO = "Admin1";
    private static final String CLAVE = "Empresa1";

    public boolean validar(String usuario, String clave) {
        return USUARIO.equals(usuario) && CLAVE.equals(clave);
    }
}
