package ejercicioparalacasas11.procesamientodearchivos.modulo;

public class ArchivoTexto extends Archivo {

    private int cantidadPaginas;

    public ArchivoTexto(String nombre, double tamanoMB,
                        int cantidadPaginas) {

        super(nombre, tamanoMB);
        this.cantidadPaginas = cantidadPaginas;
    }

    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.50;
    }

    @Override
    public String mostrarInformacion() {
        return "ARCHIVO TEXTO\n"
                + super.mostrarInformacion()
                + "\nPaginas: " + cantidadPaginas;
    }
}

