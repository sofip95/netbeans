package controlador;

import java.util.ArrayList;
import modelo.Persona;

public class Controlador {
    
    private ArrayList<Persona> personas;
    
    public Controlador(){
        this.personas = new ArrayList<>();
    }
    public boolean agregarPersona(Persona persona){
        
        personas.add(persona);
        return true;
        
    }
    
    public Persona buscarPersona(int id){
        for (int i = 0; i < personas.size(); i++) {
            if(personas.get(i).getId() == id){
                return personas.get(i);
            }
        }
        return null;
    }

    public ArrayList<Persona> getPersonas() {
        return personas;
    }
    
}
