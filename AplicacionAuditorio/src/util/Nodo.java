/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;


/**
 *
 * @author nataliasabogalrada
 */
public class Nodo<T> {

    T participante;
    Nodo siguiente;  //este es el "enlace"

    public Nodo(T participante) {
        this.participante = participante;
        this.siguiente = null;
    }

}
