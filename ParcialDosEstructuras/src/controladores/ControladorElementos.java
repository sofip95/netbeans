/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Locker;

/**
 *
 * @author sofia
 */
public class ControladorElementos<T> {
    private Locker locker;

    public ControladorElementos(Locker locker) {
        this.locker = locker;
    }
    
    public void desocupar(){
        locker.desocupar();
    }
    
    public void agregarElemento(T elemento){
        locker.guardarElemento(elemento);
    }
    public void eliminarElemento(T elemento){
        locker.eliminarElemento(elemento);
    }
}
