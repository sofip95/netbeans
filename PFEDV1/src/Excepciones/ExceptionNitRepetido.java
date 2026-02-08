/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionNitRepetido extends RuntimeException{

    public ExceptionNitRepetido() {
    super("Otra empresa con ese Nit ya existe");
    }
    
}
