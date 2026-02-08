/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionRepetido;
import modelo.Tiquete;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class ControladorTiquetes {
    private ListaEnlazada<Tiquete> lista;

    public ControladorTiquetes() {
    this.lista = singleton.Singleton.getInstancia().getTiquetes();
    }
    
    
    public void addTiquete(Tiquete tiquete){
        lista.add(tiquete);
        singleton.Singleton.getInstancia().escribirTiquetes();
    }
    
    
    
}
