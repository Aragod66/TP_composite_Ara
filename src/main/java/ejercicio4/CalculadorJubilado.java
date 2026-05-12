package ejercicio4;
public class CalculadorJubilado extends CalculadorTemplate {

    public CalculadorJubilado(LogTransaction log, int mesEnPromocion) {
        super(log, mesEnPromocion);
    }

    @Override
    protected double porcentajePromocion() {
        return 0;
    }

    @Override
    protected double porcentajeNormal() {
        return 0.1;
    }
}