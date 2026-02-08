/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author sofia
 */
public class Reserva {
    
    
       private Cliente cliente;
    private Viaje viaje;
    private LocalDate fechaReserva;
    private int cantidadTiquetes;
    private boolean activa;

    public Reserva(Cliente cliente, Viaje viaje, LocalDate fechaReserva, int cantidadTiquetes, boolean activa) {
        this.cliente = cliente;
        this.viaje = viaje;
        this.fechaReserva = fechaReserva;
        this.cantidadTiquetes = cantidadTiquetes;
        this.activa = activa;
    }
    
    
    

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public int getCantidadTiquetes() {
        return cantidadTiquetes;
    }

    public void setCantidadTiquetes(int cantidadTiquetes) {
        this.cantidadTiquetes = cantidadTiquetes;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    
    
}
