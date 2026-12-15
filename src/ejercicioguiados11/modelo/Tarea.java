package ejercicioguiados11.modelo;

public class Tarea {

    private String codigo;
    private String titulo;
    private double horas;

    public Tarea(String codigo, String titulo, double horas) {

        if (horas <= 0) {
            throw new IllegalArgumentException(
                    "Las horas deben ser mayores a cero");
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.horas = horas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getHoras() {
        return horas;
    }
}