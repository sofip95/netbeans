/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import excepciones.ExceptionPasswordRepetida;
import java.util.ArrayList;
import modelo.Persona;
import singleton.Singleton;

/**
 *
 * @author sofia
 */
public class ControladorPassword {
    
    private ArrayList<Persona> listaPersonas;

    public ControladorPassword() {
        this.listaPersonas = Singleton.getInstancia().getPersonas();
    }

    public ArrayList<Persona> getListaPersonas() {
        return listaPersonas;
    }
    
    public Persona buscarPersona(String nombreUsuario){
        for(Persona aux: listaPersonas){
            if(aux.getNombreUsuario().equals(nombreUsuario)){
                return aux;
            }
        }return null;
    }
        public void editarPassword(String nombreUsuario, String passwordNueva)throws ExceptionPasswordRepetida{
        Persona aux = buscarPersona(nombreUsuario);
        if(aux!=null){
            if(!aux.getPassword().equals(passwordNueva)){
            aux.setPassword(passwordNueva);
            aux.setEsTemporalPassword(false);
            singleton.Singleton.getInstancia().escribirPersonas();
            }else{
            throw new ExceptionPasswordRepetida();
            }
        }
    }
}
