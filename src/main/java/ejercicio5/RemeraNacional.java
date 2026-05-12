package ejercicio5;

public class RemeraNacional extends RemeraTemplate{
    public RemeraNacional(double coste) {
        super(coste);
    }

    @Override
    protected double recargo() {
        return 0.015;
    }

    @Override
    protected double bonificacion() {
        return 0.20;
    }

    @Override
    protected double ganancia() {
        return 0.15;
    }
}
