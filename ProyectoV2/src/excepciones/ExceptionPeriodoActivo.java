/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionPeriodoActivo extends RuntimeException{

    public ExceptionPeriodoActivo() {
    super("Ya existe un periodo activo");
    }
    
}
