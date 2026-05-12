package ejercicio5;

public class RemeraImportada extends RemeraTemplate{
    public RemeraImportada(double coste) {
        super(coste);
    }

    @Override
    protected double recargo() {
        return 0.08;
    }

    @Override
    protected double bonificacion() {
        return 0;
    }

    @Override
    protected double ganancia() {
        return 0.25;
    }
}
