/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionCursoExistente extends RuntimeException{

    public ExceptionCursoExistente() {
    super("Los datos ingresados se repiten con otro ya existente");
    }
    
}
