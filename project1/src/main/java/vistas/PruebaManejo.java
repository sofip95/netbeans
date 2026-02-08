/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import modelo.Vehiculo;
import java.time.LocalDate;

/**
 *
 * @author sofia
 */
public class PruebaManejo {
    private int id_prueba;
    private LocalDate fecha_prueba;
    private Vehiculo vehiculo;
    private Cliente cliente;
    private Empleado empleado;

    public PruebaManejo(int id_prueba, LocalDate fecha_prueba, Vehiculo vehiculo, Cliente cliente, Empleado empleado) {
        this.id_prueba = id_prueba;
        this.fecha_prueba = fecha_prueba;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.empleado = empleado;
    }

    public int getId_prueba() {
        return id_prueba;
    }

    public void setId_prueba(int id_prueba) {
        this.id_prueba = id_prueba;
    }

    public LocalDate getFecha_prueba() {
        return fecha_prueba;
    }

    public void setFecha_prueba(LocalDate fecha_prueba) {
        this.fecha_prueba = fecha_prueba;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    
    
}
