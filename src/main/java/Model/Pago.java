// Pago.java

package Model;
import java.time.LocalDateTime;

public class Pago {
    private String idPago;
    private double monto;
    private LocalDateTime fecha;
    private String metodo;  // Simulado
    private String estado;  // Aprobado / Rechazado

    public Pago(String idPago, double monto, String metodo) {
        this.idPago = idPago;
        this.monto = monto;
        this.metodo = metodo;
        this.fecha = LocalDateTime.now();
        this.estado = "Pendiente";
    }

    public void aprobar() { this.estado = "Aprobado"; }
    public void rechazar() { this.estado = "Rechazado"; }

    public String getEstado() { return estado; }
}
