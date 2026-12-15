package ejercicioparalacasas11.tareasdesoporte.modulo;

public class Consulta extends TareaSoporte {

    private String categoria;

    public Consulta(String codigo, String descripcion,
                    String categoria) {

        super(codigo, descripcion);
        this.categoria = categoria;
    }

    @Override
    public int calcularPrioridad() {
        return 1;
    }

    @Override
    public double estimarHoras() {
        return 1.5;
    }

    @Override
    public String mostrarInformacion() {
        return "CONSULTA\n"
                + super.mostrarInformacion()
                + "\nCategoria: " + categoria;
    }
}