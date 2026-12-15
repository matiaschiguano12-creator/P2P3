package ejercicioguiados12;

import java.util.ArrayList;

public class GestorNotificaciones {

    private ArrayList<Notificacion> notificaciones;

    public GestorNotificaciones() {
        notificaciones = new ArrayList<>();
    }

    public void agregar(Notificacion notificacion) {
        notificaciones.add(notificacion);
    }

    public String enviarTodas() {

        String resultado = "";

        for (Notificacion n : notificaciones) {
            resultado += n.enviar() + "\n";
        }

        return resultado;
    }
}
