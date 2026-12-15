package ejercicioparalacasas11.tareasdesoporte.modulo;

public class SolicitudCambio extends TareaSoporte {

    private int complejidad;

    public SolicitudCambio(String codigo, String descripcion,
                           int complejidad) {

        super(codigo, descripcion);
        this.complejidad = complejidad;
    }

    @Override
    public int calcularPrioridad() {
        return complejidad;
    }

    @Override
    public double estimarHoras() {
        return complejidad * 3.0;
    }

    @Override
    public String mostrarInformacion() {
        return "SOLICITUD DE CAMBIO\n"
                + super.mostrarInformacion()
                + "\nComplejidad: " + complejidad;
    }
}