// strategy/TarifaPorPeso.java

package Strategy;

public class TarifaPorPeso implements CalculoTarifaStrategy {
    @Override
    public double calcular(double peso, double volumen, boolean prioridad) {
        return peso * 2.0 + (prioridad ? 10 : 0);
    }
}