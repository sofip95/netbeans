/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
/**
 *
 * @author sofia
 */
public class Bus implements Serializable {

    private String placa;
    private int capacidadPasajeros;
    private String modelo;
    private boolean disponible;

    public Bus() {
    }

    
    public Bus(String placa, int capacidadPasajeros, String modelo) {
        this.placa = placa;
        this.capacidadPasajeros = capacidadPasajeros;
        this.modelo = modelo;
        this.disponible = true;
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


    @Override
    public String toString() {
        return placa; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

}
