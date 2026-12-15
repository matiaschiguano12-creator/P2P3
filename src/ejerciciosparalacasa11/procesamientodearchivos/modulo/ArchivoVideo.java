package ejercicioparalacasas11.procesamientodearchivos.modulo;

public class ArchivoVideo extends Archivo {

    private double duracionMinutos;

    public ArchivoVideo(String nombre, double tamanoMB,
                        double duracionMinutos) {

        super(nombre, tamanoMB);
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.80;
    }

    @Override
    public String mostrarInformacion() {
        return "ARCHIVO VIDEO\n"
                + super.mostrarInformacion()
                + "\nDuracion: " + duracionMinutos + " minutos";
    }
}