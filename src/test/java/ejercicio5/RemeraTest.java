package ejercicio5;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class RemeraTest {
    @Test
    public void remeraImportada(){
        Remera remera = new RemeraImportada(100);
        assertEquals(135, remera.calcularPrecio());
    }

    @Test
    public void remeraNacional(){
        Remera remera = new RemeraNacional(100);
        assertEquals(93.725, remera.calcularPrecio());
    }
}
