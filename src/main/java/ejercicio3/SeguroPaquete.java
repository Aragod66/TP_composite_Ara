package ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class SeguroPaquete implements Seguro{

    private List<Seguro> seguros = new ArrayList<>();

    public void agregarSeguro(Seguro seguro){
        seguros.add(seguro);
    }

    @Override
    public double calcularCosto() {
        double total = 0;
        for(Seguro s : seguros){
            total += s.calcularCosto();
        }

        double descuento = 1 - (0.05 * seguros.size());

        if (descuento < 0) descuento = 0;

        return total * descuento;
    }
}
