/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Persona;
import util.Queue;

/**
 *
 * @author sofia
 */
public class ControladorPrincipal {
    private Queue<Persona> lista;

    public ControladorPrincipal() {
    this.lista = singleton.Singleton.getInstancia().getPersonas();
    }
    public void guardarPersona(Persona persona){
    lista.enqueue(persona);
    singleton.Singleton.getInstancia().escribirPersonas();
    }
    public void finalizar(){
     lista.dequeue();
     singleton.Singleton.getInstancia().escribirPersonas();
    
    
    }
    public Persona obtener(){
    return lista.peek();
    }
    public boolean isEmpty(){
    return lista.isEmpty();
    }
}
