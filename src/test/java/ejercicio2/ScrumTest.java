package ejercicio2;

import org.junit.jupiter.api.Test;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;


public class ScrumTest {

    @Test
    void calculaTiempoHistoriaSimple() {

        Tarea t1 = new Tarea(Duration.ofMinutes(40));
        Tarea t2 = new Tarea(Duration.ofMinutes(40));

        Historia historia = new Historia();
        historia.agregarTarea(t1);
        historia.agregarTarea(t2);

        Duration total = historia.calcularTiempo();

        assertEquals(Duration.ofMinutes(80), total);
    }

    @Test
    void calculaTiempoConHistoriaAnidada() {

        Tarea t1 = new Tarea(Duration.ofMinutes(30));
        Tarea t2 = new Tarea(Duration.ofMinutes(30));

        Historia subHistoria = new Historia();
        subHistoria.agregarTarea(t1);
        subHistoria.agregarTarea(t2); // 60 min

        Tarea t3 = new Tarea(Duration.ofMinutes(20));

        Historia historia = new Historia();
        historia.agregarTarea(subHistoria);
        historia.agregarTarea(t3); // 60 + 20

        Duration total = historia.calcularTiempo();

        assertEquals(Duration.ofMinutes(80), total);
    }

}
