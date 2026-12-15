package ejercicioparalacasas11.procesamientodearchivos.interfaz;

import ejercicioparalacasas11.procesamientodearchivos.modulo.*;

public class Main {

    public static void main(String[] args) {

        RepositorioArchivos repositorio =
                new RepositorioArchivos();

        Archivo a1 = new ArchivoTexto(
                "Documento.txt", 10, 20);

        Archivo a2 = new ArchivoImagen(
                "Foto.jpg", 20, "1920x1080");

        Archivo a3 = new ArchivoVideo(
                "Video.mp4", 100, 15);

        Archivo a4 = new ArchivoTexto(
                "Informe.txt", 8, 10);

        Archivo a5 = new ArchivoImagen(
                "Logo.png", 5, "800x600");

        repositorio.agregarArchivo(a1);
        repositorio.agregarArchivo(a2);
        repositorio.agregarArchivo(a3);
        repositorio.agregarArchivo(a4);
        repositorio.agregarArchivo(a5);

        System.out.println(repositorio.generarReporte());

        Archivo mayor =
                repositorio.obtenerMayorEspacioProcesado();

        if (mayor != null) {
            System.out.println("\nARCHIVO CON MAYOR ESPACIO:");
            System.out.println(mayor.mostrarInformacion());
        }
    }
}