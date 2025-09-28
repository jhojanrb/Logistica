// Envio.java
package Model;


import java.time.LocalDateTime;

public class Envio {
    private String idEnvio;
    private Direccion origen;
    private Direccion destino;
    private double peso;
    private double volumen;
    private double costo;
    private String estado; // Solicitado, Asignado, En Ruta, Entregado, Incidencia
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaEntregaEstimada;

    private Usuario usuario;
    private Repartidor repartidor;

    public Envio(String idEnvio, Direccion origen, Direccion destino, double peso, double volumen, Usuario usuario) {
        this.idEnvio = idEnvio;
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
        this.volumen = volumen;
        this.usuario = usuario;
        this.estado = "Solicitado";
        this.fechaCreacion = LocalDateTime.now();
    }

    public void asignarRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
        this.estado = "Asignado";
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String getEstado() { return estado; }
}
