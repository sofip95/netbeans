/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author Victus
 */
public class ExceptionUsuarioRepetido extends RuntimeException{

    public ExceptionUsuarioRepetido() {
        super("El usuario con ese id ya existe");
    }
    
}
