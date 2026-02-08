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
public class Tiquete implements Serializable {

    private int id;
    private Viaje viaje;
    private Cliente cliente;
    private LocalDate fechaCompra;
    private boolean usoPuntos;

    public Tiquete(int id, Viaje viaje, Cliente cliente, LocalDate fechaCompra, boolean usoPuntos) {
        this.id = id;
        this.viaje = viaje;
        this.cliente = cliente;
        this.fechaCompra = fechaCompra;
        this.usoPuntos = usoPuntos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public boolean isUsoPuntos() {
        return usoPuntos;
    }

    public void setUsoPuntos(boolean usoPuntos) {
        this.usoPuntos = usoPuntos;
    }

}
