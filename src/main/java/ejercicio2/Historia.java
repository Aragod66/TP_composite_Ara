package ejercicio2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Historia implements ItemProyecto{

    private List<ItemProyecto> tareas = new ArrayList<>();

    @Override
    public Duration calcularTiempo() {
        Duration tiempo = Duration.ZERO;
        for (ItemProyecto i : tareas){
            tiempo = tiempo.plus(i.calcularTiempo());
        }
        return tiempo;
    }

    public void agregarTarea(ItemProyecto tarea){
        tareas.add(tarea);
    }

}
