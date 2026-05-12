package ejercicio5;

public abstract class RemeraTemplate implements Remera{

    private double coste;

    public RemeraTemplate(double coste) {
        this.coste = coste;
    }

    @Override
    public double calcularPrecio() {
        double precioFinal = coste;
        precioFinal = (precioFinal + (coste * recargo())) - (coste * bonificacion());
        precioFinal = precioFinal + (precioFinal * ganancia());
        return precioFinal;
    }

    protected abstract double recargo();
    protected abstract double bonificacion();
    protected abstract double ganancia();

}
