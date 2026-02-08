/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import excepciones.IDRepetidoException;
import excepciones.MenorDeEdadException;
import java.util.ArrayList;
import modelo.Persona;

/**
 *
 * @author briantafur
 */
public class Controlador {
    
    private ArrayList<Persona> personas;

    public Controlador() {
        this.personas = new ArrayList<>();
    }
    
    public Persona buscarPersona(int id){
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getId() == id) {
                return personas.get(i);
            }
        }
        return null;
    }
    
    public void agregarPersona(Persona persona) throws IDRepetidoException,MenorDeEdadException {
        Persona aux = buscarPersona(persona.getId());
        if (aux == null){
            if(persona.getEdad()>=18) {
                personas.add(persona);
            }else{
                throw new MenorDeEdadException();
            }
        }else{
            throw new IDRepetidoException();
            
        }
    }
    
    
    
}
