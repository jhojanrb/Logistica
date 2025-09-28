package Service;


import Strategy.CalculoTarifaStrategy;

public class TarifaService {
    private CalculoTarifaStrategy strategy;

    public TarifaService(CalculoTarifaStrategy strategy) {
        this.strategy = strategy;
    }

    public double calcularTarifa(double peso, double volumen, boolean prioridad) {
        return strategy.calcular(peso, volumen, prioridad);
    }
}