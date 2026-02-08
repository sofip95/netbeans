package modelo;

import java.time.LocalTime;

public class Horario {
    
    private String dia;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public Horario(String dia, LocalTime horaInicio, LocalTime horaFin) {
        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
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
    
    // Método para verificar si se cruza con otro horario
    
    public boolean seSuperpone(Horario otro) {
        
        if (!this.dia.equals(otro.dia)) {
         return false; // Diferentes días, no se superponen
    }
        
    // Verificar si los rangos de tiempo se superponen
    
        if (this.horaInicio.isBefore(otro.horaFin) && this.horaFin.isAfter(otro.horaInicio)) {
         return true; // Se superponen
    }

        return false; // No se superponen
    }

    // Método para obtener la duración en horas
    
    public double obtenerDuracionHoras() {
        
        long diferenciaSegundos = horaFin.toSecondOfDay() - horaInicio.toSecondOfDay();
            return (double) diferenciaSegundos / 3600;
            
    }
}
