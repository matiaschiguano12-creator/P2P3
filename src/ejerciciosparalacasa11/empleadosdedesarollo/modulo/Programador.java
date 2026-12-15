package ejercicioparalacasas11.empleadosdedesarollo.modulo;

public class Programador extends Empleado {

    private String lenguaje;

    public Programador(String id, String nombre,
                       double salarioBase, String lenguaje) {

        super(id, nombre, salarioBase);
        this.lenguaje = lenguaje;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.15;
    }

    @Override
    public String mostrarInformacion() {
        return "PROGRAMADOR\n"
                + super.mostrarInformacion()
                + "\nLenguaje: " + lenguaje;
    }
}