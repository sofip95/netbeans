/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author sofia
 */
public class ExcepcionContraseñaNoIgual extends RuntimeException {

    private String contraseñaActual;
    private String nuevaContraseña;

    public ExcepcionContraseñaNoIgual() {
        super("Las contraseñas no coinciden.");
    }

    public ExcepcionContraseñaNoIgual(String contraseñaActual, String nuevaContraseña) {
        super("Las contraseñas no coinciden: contraseña actual = " + contraseñaActual + ", nueva contraseña = " + nuevaContraseña);
        this.contraseñaActual = contraseñaActual;
        this.nuevaContraseña = nuevaContraseña;
    }

    public String getContraseñaActual() {
        return contraseñaActual;
    }

    public String getNuevaContraseña() {
        return nuevaContraseña;
    }
}
