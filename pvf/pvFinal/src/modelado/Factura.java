/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelado;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Victus
 */
public class Factura implements Serializable{
    
    private String codigo;
    private Cliente cliente;
    private Cajero  Cajero;
    private LocalDate fechaCompra;    
    private double totalPagar;
    private ArrayList<Producto>producto;

    public Factura(String codigo, Cliente cliente, Cajero Cajero, LocalDate fechaCompra, double totalPagar, ArrayList<Producto> producto) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.Cajero = Cajero;
        this.fechaCompra = fechaCompra;
        this.totalPagar = totalPagar;
        this.producto = producto;
    }

    

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Cajero getCajero() {
        return Cajero;
    }

    public void setCajero(Cajero Cajero) {
        this.Cajero = Cajero;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public double getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(double totalPagar) {
        this.totalPagar = totalPagar;
    }

    public ArrayList<Producto> getProducto() {
        return producto;
    }

    public void setProducto(ArrayList<Producto> producto) {
        this.producto = producto;
    }

   

   

   
    
}
