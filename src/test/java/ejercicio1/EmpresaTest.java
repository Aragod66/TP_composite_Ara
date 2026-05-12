package ejercicio1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmpresaTest {
    @Test
    public void salarioEjemplo1(){
        Regular e1 = new Regular(100);
        Regular e2 = new Regular(150);

        LiderDeProyecto lider = new LiderDeProyecto(300);
        lider.agregarEmpleado(e1);
        lider.agregarEmpleado(e2);

        MandoMedio mando = new MandoMedio(500);
        mando.agregarEmpleado(lider);

        Gerente gerente = new Gerente(800);
        gerente.agregarEmpleado(mando);

        Director director = new Director(1000);
        director.agregarEmpleado(gerente);

        double total = director.obtenerSalarioTotal();

        assertEquals(1000 + 800 + 500 + 300 + 100 + 150, total);

    }

    @Test
    public void salarioEjemplo2(){

        Regular e1 = new Regular(100);
        Regular e2 = new Regular(200);
        Regular e3 = new Regular(150);

        LiderDeProyecto lider1 = new LiderDeProyecto(300);
        lider1.agregarEmpleado(e1);
        lider1.agregarEmpleado(e2);

        LiderDeProyecto lider2 = new LiderDeProyecto(350);
        lider2.agregarEmpleado(e3);

        MandoMedio mando1 = new MandoMedio(500);
        mando1.agregarEmpleado(lider1);

        MandoMedio mando2 = new MandoMedio(600);
        mando2.agregarEmpleado(lider2);

        Gerente gerente = new Gerente(900);
        gerente.agregarEmpleado(mando1);
        gerente.agregarEmpleado(mando2);

        Director director = new Director(1200);
        director.agregarEmpleado(gerente);

        double total = director.obtenerSalarioTotal();

        assertEquals(
                1200 + 900 + 500 + 300 + 100 + 200 + 600 + 350 + 150,
                total
        );
    }
}
