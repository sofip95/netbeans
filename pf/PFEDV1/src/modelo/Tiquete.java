/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author sofia
 */
public class Tiquete implements Serializable{
    
        private Viaje viaje;
    private Cliente cliente;
    private LocalDate fechaCompra;
    private boolean activo;
    private boolean usoPuntos;

    public Tiquete(Viaje viaje, Cliente cliente, LocalDate fechaCompra) {
        this.viaje = viaje;
        this.cliente = cliente;
        this.fechaCompra = fechaCompra;
    }
    
   

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean isUsoPuntos() {
        return usoPuntos;
    }

    public void setUsoPuntos(boolean usoPuntos) {
        this.usoPuntos = usoPuntos;
    }
    
    
}
