/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelado.Factura;
import modelado.Producto;
import singleton.Singleton;


public class ControladorHistorial {
       private ArrayList<Factura> listaFacturas;
       private ArrayList<Producto> productos;

    public ControladorHistorial() {
    listaFacturas = Singleton.getINSTANCIA().getFacturas();
    }

    
    
    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(ArrayList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }
    
       
}
