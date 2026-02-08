/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class Nodo {
    
    Persona participante;
    Nodo siguiente;

    public Nodo(Persona participante) {
        this.participante = participante;
        this.siguiente = null;
    }
    
    
}
