/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.Serializable;

/**
 *
 * @author sofia
 */
public class Queue <S> implements IQueue<S>, Serializable{
    
    private Nodo<S> primero;

    public Queue() {
        this.primero = null;
    }
    
    
    public boolean isEmpty(){
     return this.primero == null;
    }
    
     //almacenar info:
    public void enqueue(S elemento) {
        Nodo<S> nuevoNodo = new Nodo<S>(elemento);
        if (isEmpty()) {
            primero = nuevoNodo;
        } else {
            Nodo<S> actualAux = primero;
            while (actualAux.siguiente != null) {
                actualAux = actualAux.siguiente;
            }
            actualAux.siguiente = nuevoNodo;
        }
    }
    
    public S dequeue(){
        if(isEmpty()){
        throw new RuntimeException("La cola esta vacia");
        }else{
         
         S retorno = primero.elemento;
         primero = primero.siguiente;
         return retorno;
        }
        
    }
    
    public S peek(){
        if(isEmpty()){
        throw new RuntimeException("La cola esta vacia");
        }else{
            S retorno = primero.elemento;
            return retorno;
        }
    }

    
    
}
