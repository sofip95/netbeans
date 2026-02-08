/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.ExceptionUsuarioRepetido;
import java.util.ArrayList;
import modelado.Persona;

/**
 *
 * @author Victus
 */
public class ControladorRegistroCliente {
    
    private ArrayList<Persona> listaPersonas;

    public ControladorRegistroCliente(){
        listaPersonas = singleton.Singleton.getINSTANCIA().getPersonas();
    }

     public ArrayList<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public Persona buscarPersona(String id){
        for (int i = 0; i < listaPersonas.size(); i++) {
            if (listaPersonas.get(i).getId().equals(id)) {
                return listaPersonas.get(i);
            }
        }
        return null;
    }

    public void guardarPersona(Persona persona) throws ExceptionUsuarioRepetido{
        Persona aux = buscarPersona(persona.getId());
        if(aux==null){
            listaPersonas.add(persona);
            singleton.Singleton.getINSTANCIA().escribirPersona();
            }else{
                throw new ExceptionUsuarioRepetido();
            }
    }
}
