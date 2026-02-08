/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author Victus
 */
public class ExceptionProductoNoExistente extends RuntimeException{
    
    public ExceptionProductoNoExistente(){
        super("Producto no existente");
    }
}
