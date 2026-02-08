/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionFechaInvalida extends RuntimeException {

    public ExceptionFechaInvalida() {
    super("El vehiculo ya tiene otro viaje en esa fecha");
    }
    
}
