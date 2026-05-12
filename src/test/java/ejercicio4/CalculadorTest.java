package ejercicio4;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadorTest {
    @Test
    public void jubilado(){
        Calculador calculadorJubilado = new CalculadorJubilado(new LogTransaction(), 3);
        Calculador calculadorJubilado2 = new CalculadorJubilado(new LogTransaction(), 4);

        double resultado = calculadorJubilado.calcularPrecio(100, 3);
        double resultado2 = calculadorJubilado2.calcularPrecio(100,5);

        assertEquals(100, resultado);
        assertEquals(110, resultado2);
    }

    @Test
    public void noJubilado(){
        Calculador calculadorNoJubilado = new CalculadorNoJubilado(new LogTransaction(), 3);
        Calculador calculadorNoJubilado2 = new CalculadorNoJubilado(new LogTransaction(), 4);

        double resultado = calculadorNoJubilado.calcularPrecio(100, 3);
        double resultado2 = calculadorNoJubilado2.calcularPrecio(100,5);

        assertEquals(115, resultado);
        assertEquals(121, resultado2);
    }
}
