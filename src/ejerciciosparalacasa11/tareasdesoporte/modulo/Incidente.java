package ejercicioparalacasas11.tareasdesoporte.modulo;

public class Incidente extends TareaSoporte {

    private int nivelGravedad;

    public Incidente(String codigo, String descripcion,
                     int nivelGravedad) {

        super(codigo, descripcion);
        this.nivelGravedad = nivelGravedad;
    }

    @Override
    public int calcularPrioridad() {
        return nivelGravedad;
    }

    @Override
    public double estimarHoras() {
        return nivelGravedad * 2.0;
    }

    @Override
    public String mostrarInformacion() {
        return "INCIDENTE\n"
                + super.mostrarInformacion()
                + "\nGravedad: " + nivelGravedad;
    }
}