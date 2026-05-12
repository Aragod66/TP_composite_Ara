package ejercicio2;

import java.time.Duration;

public class Tarea implements ItemProyecto{
    Duration duracion;

    public Tarea(Duration duracion) {
        this.duracion = duracion;
    }

    @Override
    public Duration calcularTiempo() {
        return duracion;
    }
}
