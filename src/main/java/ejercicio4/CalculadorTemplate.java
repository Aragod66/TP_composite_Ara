package ejercicio4;


import java.time.LocalDate;

public abstract class CalculadorTemplate implements Calculador {
    private LogTransaction log;
    private int mesEnPromocion;

    public CalculadorTemplate(LogTransaction log, int mesEnPromocion) {
        this.log = log;
        this.mesEnPromocion = mesEnPromocion;
    }

    public double calcularPrecio(double precioProducto, int mesActual) {
        double precioTotal = precioProducto;
        if (mesEnPromocion == mesActual) {
            precioTotal += precioProducto * porcentajePromocion();
        } else {
            precioTotal += precioProducto * porcentajeNormal();
        }
        log.log(this.getClass().getName());
        return precioTotal;
    }



    protected abstract double porcentajePromocion();
    protected abstract double porcentajeNormal();

}
