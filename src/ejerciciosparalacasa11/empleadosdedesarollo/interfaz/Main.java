package ejercicioparalacasas11.empleadosdedesarollo.interfaz;

import ejercicioparalacasas11.empleadosdedesarollo.modulo.*;

public class Main {

    public static void main(String[] args) {

        EmpresaSoftware empresa = new EmpresaSoftware();

        Empleado e1 = new Programador(
                "E01", "Matias", 1000, "Java");

        Empleado e2 = new Tester(
                "E02", "Carlos", 800, 25);

        Empleado e3 = new Analista(
                "E03", "Ana", 1200, "Sistemas");

        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);

        System.out.println(empresa.generarResumen());
    }
}

