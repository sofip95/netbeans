package modelo;

import java.util.ArrayList;

public class Laboratorio {
 
    private String nombre;
    private int capacidad;
    private ArrayList<Mantenimiento> mantenimientos;
    private ArrayList<Reserva> reservas;

    public Laboratorio(String nombre, int capacidad, ArrayList<Mantenimiento> mantenimientos, ArrayList<Reserva> reservas) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.mantenimientos = mantenimientos;
        this.reservas = reservas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public ArrayList<Mantenimiento> getMantenimientos() {
        return mantenimientos;
    }

    public void setMantenimientos(ArrayList<Mantenimiento> mantenimientos) {
        this.mantenimientos = mantenimientos;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }
    
    
}
