package ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Compuesto implements Empleado{
    private int salario;
    private List<Empleado> empleados = new ArrayList<>();

    public Compuesto(int salario){
        this.salario = salario;
    }

    public void agregarEmpleado(Empleado empleado){
        empleados.add(empleado);
    }

    @Override
    public int obtenerSalarioTotal() {
        int total = salario;

        for(Empleado e :empleados){
            total += e.obtenerSalarioTotal();
        }

        return total;
    }
}
