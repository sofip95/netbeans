package modelo;
import java.time.LocalDateTime;

public class Reserva {
    
   
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private Estudiante estudiante;
    private Laboratorio laboratorio;

    public Reserva( LocalDateTime horaInicio, LocalDateTime horaFin, Estudiante estudiante, Laboratorio laboratorio) {
       
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estudiante = estudiante;
        this.laboratorio = laboratorio;
    }

    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalDateTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalDateTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalDateTime horaFin) {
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
