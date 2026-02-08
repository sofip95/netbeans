/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionPuntosInsuficientes extends RuntimeException{

    public ExceptionPuntosInsuficientes() {
    super("El usuario no tiene puntos suficientes");
    
    }
    
}
