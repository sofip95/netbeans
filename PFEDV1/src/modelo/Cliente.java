/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class Cliente extends Usuario{
    
    private int puntos;
    private ListaEnlazada<Tiquete> tiquetesComprados;
    private ListaEnlazada<Reserva> reservasActivas;
    private ListaEnlazada<Notificacion> notificaciones;

    public Cliente( String id, String nombre, int edad, String telefono, String correo, String password, String rol) {
        super(id, nombre, edad, telefono, correo, password, rol);
        this.puntos = 0;
        this.tiquetesComprados = new ListaEnlazada<>();
        this.reservasActivas = new ListaEnlazada<>();
        this.notificaciones = new ListaEnlazada<>();
    }

    @Override
    public String getRol() {
        return "Cliente"; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    
    
    public void acumularPuntos(double valorCompra) {
        this.puntos += (int)(valorCompra / 10000) * 3;
    }
    
    public boolean tienePuntosSuficientes() {
        return this.puntos >= 90;
    }
    
    public void agregarNotificacion(Notificacion mensaje) {
        this.notificaciones.add(mensaje);
    }
    

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public ListaEnlazada<Tiquete> getTiquetesComprados() {
        return tiquetesComprados;
    }

    public void setTiquetesComprados(ListaEnlazada<Tiquete> tiquetesComprados) {
        this.tiquetesComprados = tiquetesComprados;
    }

    public ListaEnlazada<Reserva> getReservasActivas() {
        return reservasActivas;
    }

    public void setReservasActivas(ListaEnlazada<Reserva> reservasActivas) {
        this.reservasActivas = reservasActivas;
    }

    
    
    
    
}
