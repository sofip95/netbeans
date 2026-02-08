/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelado.Factura;


public class ControladorFactura {
     private ArrayList<Factura> listaFacturas;

    public ControladorFactura(){
        this.listaFacturas = singleton.Singleton.getINSTANCIA().getFacturas();
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }
    
   
     
    public Factura buscarFactura(String id){
        for (int i = 0; i < listaFacturas.size(); i++) {
            if (listaFacturas.get(i).getCodigo().equals(id)) {
                return listaFacturas.get(i);
            }
        }
        return null;
    }
    
    public void guardarFactura(Factura factura) {
        Factura aux = buscarFactura(factura.getCodigo());
        if(aux==null){
            listaFacturas.add(factura);
            singleton.Singleton.getINSTANCIA().escribirFactura();
        }
    }
    
  
    
}
