package ejercicioparalacasas11.empleadosdedesarollo.modulo;

public abstract class Empleado {

    private String id;
    private String nombre;
    private double salarioBase;

    public Empleado(String id, String nombre, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public abstract double calcularBono();

    public double calcularPagoTotal() {
        return salarioBase + calcularBono();
    }

    public String mostrarInformacion() {
        return "ID: " + id
                + "\nNombre: " + nombre
                + "\nSalario base: $" + salarioBase
                + "\nBono: $" + calcularBono()
                + "\nPago total: $" + calcularPagoTotal();
    }
}