/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;


/**
 *
 * @author sofia
 */
public class AdminFlota extends Usuario {
    public String correoEmpresarial;

    public AdminFlota(String correoEmpresarial, String id, String nombre, int edad, String telefono, String correo, String password, String rol) {
        super(id, nombre, edad, telefono, correo, password, rol);
        this.correoEmpresarial = correoEmpresarial;
    }
    public String getCorreoEmpresarial() {
        return correoEmpresarial;
    }

    public void setCorreoEmpresarial(String correoEmpresarial) {
        this.correoEmpresarial = correoEmpresarial;
    }
}
