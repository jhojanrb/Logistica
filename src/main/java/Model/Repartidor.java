// Repartidor.java

package Model;

public class Repartidor {
    private String idRepartidor;
    private String nombre;
    private String documento;
    private String telefono;
    private String disponibilidad; // Activo, Inactivo, En ruta

    public Repartidor(String idRepartidor, String nombre, String documento, String telefono) {
        this.idRepartidor = idRepartidor;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.disponibilidad = "Inactivo";
    }

    public void cambiarDisponibilidad(String nuevaDisponibilidad) {
        this.disponibilidad = nuevaDisponibilidad;
    }

    public String getDisponibilidad() { return disponibilidad; }
}

