package ejercicio3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SegurosTest {

    @Test
    void paqueteSimple_aplicaDescuento() {

        Seguro s1 = new SeguroIndividual(100);
        Seguro s2 = new SeguroIndividual(200);

        SeguroPaquete paquete = new SeguroPaquete();
        paquete.agregarSeguro(s1);
        paquete.agregarSeguro(s2);

        double esperado = 270;

        assertEquals(esperado, paquete.calcularCosto());
    }

    @Test
    void paqueteConPaquetesAnidados() {

        Seguro s1 = new SeguroIndividual(100);
        Seguro s2 = new SeguroIndividual(200);
        Seguro s3 = new SeguroIndividual(300);

        SeguroPaquete subPaquete = new SeguroPaquete();
        subPaquete.agregarSeguro(s1);
        subPaquete.agregarSeguro(s2);

        SeguroPaquete principal = new SeguroPaquete();
        principal.agregarSeguro(subPaquete);
        principal.agregarSeguro(s3);

        double esperado = 513;

        assertEquals(esperado, principal.calcularCosto());
    }
}
