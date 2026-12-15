package ejercicioparalacasas11.empleadosdedesarollo.modulo;

public class Analista extends Empleado {

    private String especialidad;

    public Analista(String id, String nombre,
                    double salarioBase, String especialidad) {

        super(id, nombre, salarioBase);
        this.especialidad = especialidad;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.12;
    }

    @Override
    public String mostrarInformacion() {
        return "ANALISTA\n"
                + super.mostrarInformacion()
                + "\nEspecialidad: " + especialidad;
    }
}