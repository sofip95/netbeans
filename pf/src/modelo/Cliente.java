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
    private ListaEnlazada<Reserva> reservasActivas;
    private ListaEnlazada<Reserva> notificaciones;
    private ListaEnlazada<Tiquete> historial;
    private ListaEnlazada<Tiquete> devoluciones;
    

    public Cliente( String id, String nombre, int edad, String telefono, String correo, String password, String rol) {
        super(id, nombre, edad, telefono, correo, password, rol);
        this.puntos = 0;
        this.reservasActivas = new ListaEnlazada<>();
        this.notificaciones = new ListaEnlazada<>();
        this.historial = new ListaEnlazada<>();
        this.devoluciones = new ListaEnlazada<>();
    }

    @Override
    public String getRol() {
        return "Cliente"; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    public ListaEnlazada<Tiquete> getDevoluciones() {
        return devoluciones;
    }

    public void setDevoluciones(ListaEnlazada<Tiquete> devoluciones) {
        this.devoluciones = devoluciones;
    }
    
    

    public ListaEnlazada<Tiquete> getHistorial() {
        return historial;
    }

    public ListaEnlazada<Reserva> getNotificaciones() {
        return notificaciones;
    }

    public void setHistorial(ListaEnlazada<Tiquete> historial) {
        this.historial = historial;
    }

    public void setNotificaciones(ListaEnlazada<Reserva> notificaciones) {
        this.notificaciones = notificaciones;
    }

    
    
    public void acumularPuntos(double valorCompra) {
        this.puntos += (int)(valorCompra / 10000) * 3;
    }
    
    public boolean tienePuntosSuficientes() {
        return this.puntos >= 90;
    }
    
    public void agregarNotificacion(Reserva mensaje) {
        this.notificaciones.add(mensaje);
    }
    

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public ListaEnlazada<Reserva> getReservasActivas() {
        return reservasActivas;
    }

    public void setReservasActivas(ListaEnlazada<Reserva> reservasActivas) {
        this.reservasActivas = reservasActivas;
    }

    
    
    
    
}
