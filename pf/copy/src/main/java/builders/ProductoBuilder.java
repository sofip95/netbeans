/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builders;

/**
 *
 * @author sofia
 */
public class ProductoBuilder {
     private int id;
    private String nombre;
    private String descripcion;
    private String fechaCaducidad;
    private int cantidad;
    private float precio;
    
    public void reset(){
    this.id = 0;
    this.nombre = "";
    this.descripcion = "";
    this.fechaCaducidad = "";
    this.cantidad = 0;
    this.precio = 0;
    }
    
    public ProductoBuilder setNombre(String nombre){
    this.nombre = nombre;
    return this;
    }
    public ProductoBuilder setDescripcion(String descripcion){
    this.descripcion = descripcion;
    return this;
    }
    public ProductoBuilder setFecha(String fecha){
    this.fechaCaducidad = fecha;
    return this;
    }
    public ProductoBuilder setCantidad(int cantidad){
    this.cantidad = cantidad;
    return this;
    }
    public ProductoBuilder setPrecio(float precio){
    this.precio = precio;
    return this;
    }
    
    
    
}
