package ejercicioparalacasas11.empleadosdedesarollo.modulo;

public class Tester extends Empleado {

    private int pruebasRealizadas;

    public Tester(String id, String nombre,
                  double salarioBase, int pruebasRealizadas) {

        super(id, nombre, salarioBase);
        this.pruebasRealizadas = pruebasRealizadas;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.10;
    }

    @Override
    public String mostrarInformacion() {
        return "TESTER\n"
                + super.mostrarInformacion()
                + "\nPruebas realizadas: " + pruebasRealizadas;
    }
}