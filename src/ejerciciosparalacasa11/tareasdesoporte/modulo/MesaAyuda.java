package ejercicioparalacasas11.tareasdesoporte.modulo;

import java.util.ArrayList;

public class MesaAyuda {

    private ArrayList<TareaSoporte> tareas;

    public MesaAyuda() {
        tareas = new ArrayList<>();
    }

    public void agregarTarea(TareaSoporte tarea) {
        tareas.add(tarea);
    }

    public double calcularHorasTotales() {

        double total = 0;

        for (TareaSoporte tarea : tareas) {
            total += tarea.estimarHoras();
        }

        return total;
    }

    public String generarReporte() {

        String reporte = "";

        for (TareaSoporte tarea : tareas) {
            reporte += tarea.mostrarInformacion()
                    + "\n----------------------\n";
        }

        reporte += "HORAS TOTALES: "
                + calcularHorasTotales();

        return reporte;
    }

    // Desafio adicional
    public TareaSoporte obtenerMayorPrioridad() {

        if (tareas.isEmpty()) {
            return null;
        }

        TareaSoporte mayor = tareas.get(0);

        for (TareaSoporte tarea : tareas) {

            if (tarea.calcularPrioridad()
                    > mayor.calcularPrioridad()) {

                mayor = tarea;
            }
        }

        return mayor;
    }
}