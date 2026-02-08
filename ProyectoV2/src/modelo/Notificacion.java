package modelo;

import java.util.Date;

public class Notificacion {
     private String mensaje;
    private Date fecha;
    private Persona destinatario;

    public Notificacion(String mensaje, Date fecha, Persona destinatario) {
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.destinatario = destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Persona getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Persona destinatario) {
        this.destinatario = destinatario;
    }
    
}
