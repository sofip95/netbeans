/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.Serializable;



public class Nodo<T> implements Serializable{

    T elemento;
    Nodo siguiente;  //este es el "enlace"

    public Nodo(T elemento) {
        this.elemento = elemento;
        this.siguiente = null;
    }

}
