package ejercicioparalacasas11.procesamientodearchivos.modulo;

public class ArchivoImagen extends Archivo {

    private String resolucion;

    public ArchivoImagen(String nombre, double tamanoMB,
                         String resolucion) {

        super(nombre, tamanoMB);
        this.resolucion = resolucion;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.70;
    }

    @Override
    public String mostrarInformacion() {
        return "ARCHIVO IMAGEN\n"
                + super.mostrarInformacion()
                + "\nResolucion: " + resolucion;
    }
}