/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sofia
 */
public class Factura {
    protected String idVenta;
    protected Empleado empleado;
    protected Producto producto;
    protected int precio;
    protected int cantidad;
    protected Cliente cliente;
    protected String fecha;
    

    public Factura(String idVenta, Empleado empleado, Producto producto, int cantidad, Cliente cliente, String fecha) {
        this.idVenta = idVenta;
        this.empleado = empleado;
        this.producto = producto;
        this.cantidad = cantidad;
        this.cliente = cliente;
        this.fecha = fecha;
        this.precio = producto.getPrecio();
    }

    public String getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(String idVenta) {
        this.idVenta = idVenta;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    //Metodos
    public int CalcularTotal(){
        int total = precio * cantidad;
        return total;
    }
}
