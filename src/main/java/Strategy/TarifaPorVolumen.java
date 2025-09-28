// strategy/TarifaPorVolumen.java

package Strategy;

public class TarifaPorVolumen implements CalculoTarifaStrategy {
    @Override
    public double calcular(double peso, double volumen, boolean prioridad) {
        return volumen * 1.5 + (prioridad ? 10 : 0);
    }
}