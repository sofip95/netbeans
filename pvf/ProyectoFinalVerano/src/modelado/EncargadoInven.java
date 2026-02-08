/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelado;

/**
 *
 * @author Victus
 */
public class EncargadoInven extends Usuario{
    
    private String profesion;

    public EncargadoInven(String profesion, String contraseña, String rol, String id, String nombre, int edad, int telefono) {
        super(contraseña, rol, id, nombre, edad, telefono);
        this.profesion = profesion;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }
    
    
}
