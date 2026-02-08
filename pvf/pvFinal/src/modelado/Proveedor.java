/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelado;

/**
 *
 * @author Victus
 */
public class Proveedor extends Persona{
    
    private int numContacto;

    public Proveedor(int numContacto, String id, String nombre, int edad, int telefono) {
        super(id, nombre, edad, telefono);
        this.numContacto = numContacto;
    }

    public int getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(int numContacto) {
        this.numContacto = numContacto;
    }

    @Override
    public String toString() {
        return id + " " + nombre; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
