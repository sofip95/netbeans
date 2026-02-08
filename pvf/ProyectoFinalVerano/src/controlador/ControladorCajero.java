/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelado.Categoria;
import modelado.Producto;

/**
 *
 * @author Victus
 */
public class ControladorCajero {
    
    private ArrayList<Producto> listaProductos; 
    private ArrayList<Categoria> listaCategorias;
    private ArrayList<Producto> listaFiltrada;

    public ControladorCajero() {
    listaProductos = singleton.Singleton.getINSTANCIA().getProductos();
    listaCategorias = singleton.Singleton.getINSTANCIA().getCategorias();
    listaFiltrada = new ArrayList<>();
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public ArrayList<Categoria> getListaCategorias() {
        return listaCategorias;
    }

    public Producto buscarProducto(String nombre){
        for (int i = 0; i < listaProductos.size(); i++) {
            if(listaProductos.get(i).getNombre().equals(nombre)){
                return listaProductos.get(i);
            }
        }
        return null;
    }

    
    
    
}
