package ejercicioparalacasas11.tareasdesoporte.modulo;

public abstract class TareaSoporte {

    private String codigo;
    private String descripcion;

    public TareaSoporte(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public abstract int calcularPrioridad();

    public abstract double estimarHoras();

    public String mostrarInformacion() {
        return "Codigo: " + codigo
                + "\nDescripcion: " + descripcion
                + "\nPrioridad: " + calcularPrioridad()
                + "\nHoras estimadas: " + estimarHoras();
    }
}