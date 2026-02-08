/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author Victus
 */
public class ExceptionProductoCodigoRepetido extends RuntimeException{
    
    public ExceptionProductoCodigoRepetido(){
        super("Este codigo ya existe");
    }
}
