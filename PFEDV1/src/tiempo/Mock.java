/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiempo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/**
 *
 * @author sofia
 */
public class Mock {
    private LocalDateTime fechaActual;

    public Mock( ) {
        this.fechaActual = LocalDateTime.now();
    }
    
    public void avanzarDias(int dias) {
        this.fechaActual = this.fechaActual.plusDays(dias);
    }

    public void retrocederDias(int dias) {
        this.fechaActual = this.fechaActual.minusDays(dias);
    }

    public LocalDateTime getFechaActual() {
        return fechaActual;
    }
    
    public Date getDate(){
      ZoneId zoneId = ZoneId.systemDefault(); // Zona horaria del sistema

        // Convierte a Instant, luego a un momento en la zona horaria especificada, y finalmente a Date
        Date date = Date.from(fechaActual.atZone(zoneId).toInstant());
        return date;
    }

    public void setFechaActual(LocalDateTime nuevaFecha) {
        this.fechaActual = nuevaFecha; // Poner nueva fecha específica
    }
    
}
