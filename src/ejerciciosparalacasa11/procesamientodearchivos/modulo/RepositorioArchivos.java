package ejercicioparalacasas11.procesamientodearchivos.modulo;

import java.util.ArrayList;

public class RepositorioArchivos {

    private ArrayList<Archivo> archivos;

    public RepositorioArchivos() {
        archivos = new ArrayList<>();
    }

    public void agregarArchivo(Archivo archivo) {
        archivos.add(archivo);
    }

    public double calcularTotalProcesado() {

        double total = 0;

        for (Archivo archivo : archivos) {
            total += archivo.calcularEspacioProcesado();
        }

        return total;
    }

    public String generarReporte() {

        String reporte = "";

        for (Archivo archivo : archivos) {
            reporte += archivo.mostrarInformacion()
                    + "\n----------------------\n";
        }

        reporte += "TOTAL PROCESADO: "
                + calcularTotalProcesado() + " MB";

        return reporte;
    }

    // Desafio adicional
    public Archivo obtenerMayorEspacioProcesado() {

        if (archivos.isEmpty()) {
            return null;
        }

        Archivo mayor = archivos.get(0);

        for (Archivo archivo : archivos) {

            if (archivo.calcularEspacioProcesado()
                    > mayor.calcularEspacioProcesado()) {

                mayor = archivo;
            }
        }

        return mayor;
    }
}
