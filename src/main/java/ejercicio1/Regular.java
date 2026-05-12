package ejercicio1;

public class Regular implements Empleado{
    private int salario;

    public Regular(int salario){
        this.salario = salario;
    }

    @Override
    public int obtenerSalarioTotal() {
        return salario;
    }

}
