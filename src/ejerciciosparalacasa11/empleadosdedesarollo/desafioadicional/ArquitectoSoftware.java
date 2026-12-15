package ejercicioparalacasas11.empleadosdedesarollo.desafioadicional;

import ejercicioparalacasas11.empleadosdedesarollo.modulo.Empleado;

public class ArquitectoSoftware extends Empleado {

    private int proyectos;

    public ArquitectoSoftware(String id, String nombre,
                              double salarioBase, int proyectos) {

        super(id, nombre, salarioBase);
        this.proyectos = proyectos;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.20;
    }

    @Override
    public String mostrarInformacion() {
        return "ARQUITECTO SOFTWARE\n"
                + super.mostrarInformacion()
                + "\nProyectos: " + proyectos;
    }
}
