/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionRepetido;
import java.io.Serializable;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class Empresa implements Serializable{
    private String nit;
    private String nombre;
    private ListaEnlazada<Bus> flota;
    private ListaEnlazada<Viaje> viajes;
    private AdminFlota administrador;
    private int plazas;
    

    public Empresa(String nit, String nombre,int plazas,AdminFlota admin) {
        this.nit = nit;
        this.nombre = nombre;
        this.flota = new ListaEnlazada<>();
        this.viajes = new ListaEnlazada<>();
        this.plazas = plazas;
        this.administrador = admin;
    }

    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        this.plazas = plazas;
    }
    
    public Bus buscarBus(String placa){
     for (int i = 0; i < this.flota.size(); i++) {
            if(this.flota.get(i).getPlaca().equals(placa)){
            return this.flota.get(i);
            }
        }
     return null;
    }
     public int buscarBusI(String placa){
     for (int i = 0; i < this.flota.size(); i++) {
            if(this.flota.get(i).getPlaca().equals(placa)){
            return i;
            }
        }
     return -1;
    }

      public void addBus(Bus bus){
    this.flota.add(bus);
    singleton.Singleton.getInstancia().escribirEmpresas();
    
    }
    
   public void eliminar(String placa){
           int i = buscarBusI(placa);
           this.flota.remove(i);
           singleton.Singleton.getInstancia().escribirEmpresas();
    
    }
    
    
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ListaEnlazada<Bus> getFlota() {
        return flota;
    }

    public void setFlota(ListaEnlazada<Bus> flota) {
        this.flota = flota;
    }

    public ListaEnlazada<Viaje> getViajes() {
        return viajes;
    }

    public void setViajes(ListaEnlazada<Viaje> viajes) {
        this.viajes = viajes;
    }

    
    public String getNit() {
        return nit;
    }

    public AdminFlota getAdministrador() {
        return administrador;
    }

    public void setAdministrador(AdminFlota administrador) {
        this.administrador = administrador;
        singleton.Singleton.getInstancia().escribirCasetas();
    }

    public void agregarViaje(Viaje viaje) {
        viajes.add(viaje);
    }

    @Override
    public String toString() {
        return nit; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    
    
}
