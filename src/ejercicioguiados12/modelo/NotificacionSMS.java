package ejercicioguiados12;

public class NotificacionSMS extends Notificacion {

    private String numeroRemitente;

    public NotificacionSMS(String destinatario,
                           String mensaje,
                           String numeroRemitente) {
        super(destinatario, mensaje);
        this.numeroRemitente = numeroRemitente;
    }

    @Override
    public String enviar() {
        return "SMS -> Destinatario: " + getDestinatario()
                + ", Remitente: " + numeroRemitente
                + ", Mensaje: " + getMensaje();
    }
}