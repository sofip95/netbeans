/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author sofia
 */
public class ExcepcionPasswordIncorrecta extends RuntimeException{
    public ExcepcionPasswordIncorrecta(String mensaje) {
        super(mensaje);
    }
}
