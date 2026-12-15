package ejercicioguiados11.modelo;

import java.util.ArrayList;

public class Sprint {

    private String nombre;
    private double capacidadMaximaHoras;
    private ArrayList<Tarea> tareas;

    public Sprint(String nombre, double capacidadMaximaHoras) {

        if (capacidadMaximaHoras <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad debe ser mayor a cero");
        }

        this.nombre = nombre;
        this.capacidadMaximaHoras = capacidadMaximaHoras;
        this.tareas = new ArrayList<>();
    }

    public double calcularHorasAsignadas() {

        double total = 0;

        for (Tarea tarea : tareas) {
            total += tarea.getHoras();
        }

        return total;
    }

    public void agregarTarea(Tarea tarea)
            throws CapacidadSprintException {

        if (tarea == null) {
            throw new IllegalArgumentException(
                    "La tarea no puede ser nula");
        }

        double nuevoTotal =
                calcularHorasAsignadas() + tarea.getHoras();

        if (nuevoTotal > capacidadMaximaHoras) {

            throw new CapacidadSprintException(
                    "No se puede agregar la tarea. "
                            + "Capacidad maxima: " + capacidadMaximaHoras
                            + ", horas solicitadas: " + nuevoTotal);
        }

        tareas.add(tarea);
    }

    public String generarResumen() {

        return "Sprint: " + nombre
                + "\nHoras asignadas: "
                + calcularHorasAsignadas()
                + "/" + capacidadMaximaHoras
                + "\nTareas registradas: " + tareas.size();
    }
}