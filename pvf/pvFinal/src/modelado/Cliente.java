/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelado;

/**
 *
 * @author Victus
 */
public class Cliente extends Usuario{
    
   private double puntos;

    public Cliente(double puntos, String contraseña, String rol, String id, String nombre, int edad, int telefono) {
        super(contraseña, rol, id, nombre, edad, telefono);
        this.puntos = puntos;
    }

    public double getPuntos() {
        return puntos;
    }

    public void setPuntos(double puntos) {
        this.puntos = puntos;
    }

    @Override
    public String toString() {
        return id; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    

    
        
}
