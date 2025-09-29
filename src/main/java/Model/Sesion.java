package Model;

public class Sesion {

    private static Sesion instancia;
    private Usuario usuarioActual;

    // Constructor privado (nadie más puede instanciar)
    private Sesion() {}

    // Acceso a la única instancia
    public static Sesion getInstance() {
        if (instancia == null) {
            instancia = new Sesion();
        }
        return instancia;
    }

    // Guardar el usuario logueado/registrado
    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }

    // Obtener el usuario actual
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // Cerrar sesión
    public void cerrarSesion() {
        usuarioActual = null;
    }
}
