package ejercicioparalacasas11.empleadosdedesarollo.modulo;

import java.util.ArrayList;

public class EmpresaSoftware {

    private ArrayList<Empleado> empleados;

    public EmpresaSoftware() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public double calcularTotalBonos() {

        double total = 0;

        for (Empleado empleado : empleados) {
            total += empleado.calcularBono();
        }

        return total;
    }

    public String generarResumen() {

        String resumen = "";

        for (Empleado empleado : empleados) {
            resumen += empleado.mostrarInformacion()
                    + "\n----------------------\n";
        }

        resumen += "TOTAL BONOS: $" + calcularTotalBonos();

        return resumen;
    }
}