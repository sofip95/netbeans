/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 *
 * @author sofia
 */
public class Viaje implements Serializable{
    private String id;
    private String origen;
    private String destino;
    private LocalDateTime creacion;
    private LocalDateTime salida;
    private LocalDateTime llegada;
    private Bus bus;
    private double valorUnitario;

    public Viaje( String id,String destino, LocalDateTime salida, LocalDateTime llegada, Bus bus, double valorUnitario) {
        this.id = id;
        this.origen = "Armenia";
        this.destino = destino;
        this.creacion = LocalDateTime.now();
        this.salida = salida;
        this.llegada = llegada;
        this.bus = bus;
        this.valorUnitario = valorUnitario;
        disponibilidad();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

  

    

  

    public void disponibilidad(){
        if(LocalDateTime.now().isBefore(llegada)){
           this.bus.setDisponible(false);
        }
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public void setSalida(LocalDateTime salida) {
        this.salida = salida;
    }

    public LocalDateTime getLlegada() {
        return llegada;
    }

    public void setLlegada(LocalDateTime llegada) {
        this.llegada = llegada;
    }

    public LocalDateTime getCreacion() {
        return creacion;
    }

    public void setCreacion(LocalDateTime creacion) {
        this.creacion = creacion;
    }

    
    
   
   

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

 

   

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    
    
    
}
