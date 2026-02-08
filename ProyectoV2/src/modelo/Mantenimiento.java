package modelo;

import java.util.Date;

public class Mantenimiento {
    
    private Date fecha;
    private Laboratorio laboratorio;

    public Mantenimiento(Date fecha, Laboratorio laboratorio) {
        this.fecha = fecha;
        this.laboratorio = laboratorio;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }
    
}
