/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Atencion;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class ControladorAtencion {
    private ListaEnlazada<Atencion> atenciones;

    public ControladorAtencion() {
    this.atenciones = singleton.Singleton.getInstancia().getAtenciones();
    }
    
    public void guardar(Atencion atencion){
    atenciones.add(atencion);
    singleton.Singleton.getInstancia().escribirAtenciones();
    }
    public Atencion obtener(int i){
        return atenciones.get(i);
    }
    public ListaEnlazada<Atencion> obtenerLista(){
    return atenciones;
    }
    
}
