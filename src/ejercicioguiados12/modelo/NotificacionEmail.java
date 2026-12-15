package ejercicioguiados12;

public class NotificacionEmail extends Notificacion {

    private String asunto;

    public NotificacionEmail(String destinatario,
                             String mensaje,
                             String asunto) {
        super(destinatario, mensaje);
        this.asunto = asunto;
    }

    @Override
    public String enviar() {
        return "EMAIL -> Destinatario: " + getDestinatario()
                + ", Asunto: " + asunto
                + ", Mensaje: " + getMensaje();
    }
}
