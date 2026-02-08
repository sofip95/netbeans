/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controladores.ControladorEmpresa;
import controladores.ControladorUsuario;
import java.io.Serializable;

/**
 *
 * @author sofia
 */
public class Caseta implements Serializable {

    private Empresa empresa;
    private double canonArrendamiento;
    private int plazasEstacionamiento;
    private boolean disponible;
    
    public Caseta() {
    }
    
    public Caseta(Empresa empresa, double canonArrendamiento, int plazasEstacionamiento) {
        
        this.empresa = empresa;
        this.canonArrendamiento = canonArrendamiento;
        this.plazasEstacionamiento = plazasEstacionamiento;
        
        
    }
    
    public void asignar(Empresa empresa) {
        this.empresa = empresa;
        this.disponible = false;
        singleton.Singleton.getInstancia().escribirEmpresas();
        
    }
    
    public void limpiar() {
       
        this.empresa=null;
        this.canonArrendamiento = 0;
        this.plazasEstacionamiento = 0;
        this.disponible = true;
        singleton.Singleton.getInstancia().escribirCasetas();
    }
    
    public Empresa getEmpresa() {
        return this.empresa;
    }
    
    public double getCanonArrendamiento() {
        return canonArrendamiento;
    }
    
    public void setCanonArrendamiento(double canonArrendamiento) {
        this.canonArrendamiento = canonArrendamiento;
        singleton.Singleton.getInstancia().escribirCasetas();
    }
    
    public int getPlazasEstacionamiento() {
        return plazasEstacionamiento;
    }
    
    public void setPlazasEstacionamiento(int plazasEstacionamiento) {
        this.plazasEstacionamiento = plazasEstacionamiento;
        singleton.Singleton.getInstancia().escribirCasetas();
    }
    
    public boolean isDisponible() {
        return this.empresa == null;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
        singleton.Singleton.getInstancia().escribirCasetas();
    }
    
}
