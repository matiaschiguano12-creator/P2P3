package ejercicioguiados11.interfaz;

import ejercicioguiados11.modelo.CapacidadSprintException;
import ejercicioguiados11.modelo.Sprint;
import ejercicioguiados11.modelo.Tarea;

public class Main {

    public static void main(String[] args) {

        Sprint sprint = null;

        try {

            sprint = new Sprint("Sprint 1", 20);

            Tarea tarea1 = new Tarea("T01", "Login", 8);
            Tarea tarea2 = new Tarea("T02", "Reportes", 15);

            sprint.agregarTarea(tarea1);
            System.out.println("Primera tarea agregada");

            sprint.agregarTarea(tarea2);
            System.out.println("Segunda tarea agregada");

        } catch (CapacidadSprintException e) {

            System.out.println(
                    "Error de capacidad: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Error de datos: " + e.getMessage());

        } finally {

            if (sprint != null) {
                System.out.println("\n" + sprint.generarResumen());
            }

            System.out.println("Proceso finalizado");
        }
    }
}