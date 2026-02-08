/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.ExceptionProductoNoExistente;
import java.util.ArrayList;
import modelado.Producto;

/**
 *
 * @author Victus
 */
public class ControladorEncargadoInventario {

    private ArrayList<Producto> listaProductos;

    public ControladorEncargadoInventario() {
        listaProductos = singleton.Singleton.getINSTANCIA().getProductos();
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public Producto buscarProducto(String nombre) {
        for (int i = 0; i < listaProductos.size(); i++) {
            if (listaProductos.get(i).getNombre().equals(nombre)) {
                return listaProductos.get(i);
            }
        }
        return null;
    }
     public Producto buscarCat(String nombre) {
        for (int i = 0; i < listaProductos.size(); i++) {
            if (listaProductos.get(i).getCategoria().getNombre().equals(nombre)) {
                return listaProductos.get(i);
            }
        }
        return null;
    }

    public void guardarProducto(Producto producto) {
        Producto aux = buscarProducto(producto.getNombre());
        if (aux == null) {
            listaProductos.add(producto);
            singleton.Singleton.getINSTANCIA().escribirProductos();
        } else {
            editarCant(producto);
        }
    }

    public void eliminarProducto(String nombre) throws ExceptionProductoNoExistente {
        Producto aux = buscarProducto(nombre);
        if (aux != null) {
            listaProductos.remove(aux);
            singleton.Singleton.getINSTANCIA().escribirProductos();
        } else {
            throw new ExceptionProductoNoExistente();
        }
    }

    public void editarProducto(Producto producto) throws ExceptionProductoNoExistente {
        Producto aux = buscarProducto(producto.getNombre());
        if (aux != null) {
            aux.setCantidad(producto.getCantidad());
            aux.setCategoria(producto.getCategoria());
            aux.setPrecio(producto.getPrecio());
            aux.setProveedor(producto.getProveedor());
            singleton.Singleton.getINSTANCIA().escribirProductos();
        } else {
            throw new ExceptionProductoNoExistente();
        }
    }

    public void editarCant(Producto producto) {
        Producto aux = buscarProducto(producto.getNombre());
        if (aux != null) {
            aux.setCantidad(producto.getCantidad() + aux.getCantidad());
            singleton.Singleton.getINSTANCIA().escribirProductos();
        }
    }
}
