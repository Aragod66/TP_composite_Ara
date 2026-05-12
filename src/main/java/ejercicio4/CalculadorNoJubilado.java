package ejercicio4;

public class CalculadorNoJubilado extends CalculadorTemplate{

    public CalculadorNoJubilado(LogTransaction log, int mesEnPromocion) {
        super(log, mesEnPromocion);
    }

    @Override
    protected double porcentajePromocion() {
        return 0.15;
    }

    @Override
    protected double porcentajeNormal() {
        return 0.21;
    }

}
