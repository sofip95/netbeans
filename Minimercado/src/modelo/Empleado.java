/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Empleado extends Persona{
    protected String idE;

    public Empleado(String idE, String id, String nombre, String telefono) {
        super(id, nombre, telefono);
        this.idE = idE;
    }

    public String getIdE() {
        return idE;
    }

    public void setIdE(String idE) {
        this.idE = idE;
    }
    
}
