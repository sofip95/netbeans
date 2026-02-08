package modelo;

import java.time.LocalTime;
import java.util.Date;

public class Reserva {
    
    private Date fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private Estudiante estudiante;
    private Laboratorio laboratorio;

    public Reserva(Date fecha, LocalTime horaInicio, LocalTime horaFin, Estudiante estudiante, Laboratorio laboratorio) {
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estudiante = estudiante;
        this.laboratorio = laboratorio;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }
    
}
