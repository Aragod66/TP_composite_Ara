package ejercicio3;

public class SeguroIndividual implements Seguro{
    private double costo;

    public SeguroIndividual(double costo) {
        this.costo = costo;
    }

    @Override
    public double calcularCosto() {
        return costo;
    }
}
