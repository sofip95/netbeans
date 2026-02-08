/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 *
 * @author sofia
 */
public class ExceptionUsuarioExistente extends RuntimeException{

    public ExceptionUsuarioExistente() {
        super("Otro usuario con ese id ya existe");
    }
   
}
