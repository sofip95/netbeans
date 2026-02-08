/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionValorFueraDeRango extends RuntimeException{

    public ExceptionValorFueraDeRango() {
    super("El valor del tiquete está fuera del rango máximo para canjear");
    }
    
}
