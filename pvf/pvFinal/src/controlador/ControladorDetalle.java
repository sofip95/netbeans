/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelado.DetalleCompra;
import modelado.Producto;
import singleton.Singleton;


public class ControladorDetalle {
    private ArrayList<Producto> listaDetalles;
    private ArrayList<Producto> listaProductos;
    private ControladorEncargadoInventario controlador;

    public ControladorDetalle() {
    listaDetalles = new ArrayList<>();
    listaProductos = singleton.Singleton.getINSTANCIA().getProductos();
    }

    public ArrayList<Producto> getListaDetalles() {
        return listaDetalles;
    }
    public Producto buscarDetalle(String nombre){
        for (int i = 0; i < listaDetalles.size(); i++) {
            if(listaDetalles.get(i).getNombre().equals(nombre)){
                return listaDetalles.get(i);
            }
        }
        return null;
    }
    
   public void agregarProducto(Producto producto, int cantidad) {
       
        if (producto.getCantidad() >= cantidad&& producto.getCantidad()>0) {
            producto.setCantidad(producto.getCantidad()- cantidad);
            this.listaDetalles.add(new Producto(producto.getNombre(), producto.getPrecio(), cantidad, producto.getProveedor(), producto.getCategoria()));
            singleton.Singleton.getINSTANCIA().escribirProductos();
        } else {
            controlador.eliminarProducto(producto.getNombre());
            singleton.Singleton.getINSTANCIA().escribirProductos();
        }
    }

    public void eliminarProducto(Producto producto) {
        this.listaDetalles.remove(producto);
        producto.setCantidad(producto.getCantidad()+ producto.getCantidad());
    }

    public ArrayList<Producto> getProductos() {
        return this.listaDetalles;
    }

    public void setListaDetalles(ArrayList<Producto> listaDetalles) {
        this.listaDetalles = listaDetalles;
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto producto : this.listaDetalles) {
            total += producto.getPrecio() * producto.getCantidad();
        }
        return total;
    }
    


   
    
    
}
