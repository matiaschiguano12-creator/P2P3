package ejercicioparalacasas11.tareasdesoporte.interfaz;

import ejercicioparalacasas11.tareasdesoporte.modulo.*;

public class Main {

    public static void main(String[] args) {

        MesaAyuda mesa = new MesaAyuda();

        TareaSoporte t1 = new Incidente(
                "I01", "Servidor caido", 5);

        TareaSoporte t2 = new SolicitudCambio(
                "S01", "Actualizar sistema", 3);

        TareaSoporte t3 = new Consulta(
                "C01", "Problema con usuario", "Acceso");

        mesa.agregarTarea(t1);
        mesa.agregarTarea(t2);
        mesa.agregarTarea(t3);

        System.out.println(mesa.generarReporte());

        TareaSoporte mayor =
                mesa.obtenerMayorPrioridad();

        if (mayor != null) {
            System.out.println("\nTAREA CON MAYOR PRIORIDAD:");
            System.out.println(mayor.mostrarInformacion());
        }
    }
}