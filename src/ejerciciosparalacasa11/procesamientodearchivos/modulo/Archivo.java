package ejercicioparalacasas11.procesamientodearchivos.modulo;

public abstract class Archivo {

    private String nombre;
    private double tamanoMB;

    public Archivo(String nombre, double tamanoMB) {
        this.nombre = nombre;
        this.tamanoMB = tamanoMB;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    public abstract double calcularEspacioProcesado();

    public String mostrarInformacion() {
        return "Archivo: " + nombre
                + "\nTamano original: " + tamanoMB + " MB"
                + "\nEspacio procesado: "
                + calcularEspacioProcesado() + " MB";
    }
}