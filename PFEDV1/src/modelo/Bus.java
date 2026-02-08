/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controladores.ControladorViajes;
import java.io.Serializable;
import java.time.LocalDateTime;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class Bus implements Serializable {

    private String placa;
    private int capacidadPasajeros;
    private String modelo;
    private boolean disponible;
    private ListaEnlazada<Viaje> viajesProgramados;
    private LocalDateTime fechaDisponibilidad;

    public Bus() {
    }

    
    public Bus(String placa, int capacidadPasajeros, String modelo) {
        this.placa = placa;
        this.capacidadPasajeros = capacidadPasajeros;
        this.modelo = modelo;
        this.disponible = true;
        this.viajesProgramados = new ListaEnlazada<>();
    }

    public boolean estaDisponible(LocalDateTime salida) {
        ControladorViajes controlador = new ControladorViajes();
        return controlador.isVehiculoDisponible(this, salida);

    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public ListaEnlazada<Viaje> getViajesProgramados() {
        return viajesProgramados;
    }

    public void setViajesProgramados(ListaEnlazada<Viaje> viajesProgramados) {
        this.viajesProgramados = viajesProgramados;
    }

    @Override
    public String toString() {
        return placa; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

}
