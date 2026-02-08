package controladores;

import Singleton.Singleton;
import java.util.ArrayList;
import modelo.Persona;

public class ControladorDos {
    
    ArrayList<Persona> lista;

    public ControladorDos() {
    
        lista = Singleton.getInstancia().getLista();
        
    }
    
    public void recorrer(){
        
        for(Persona persona : lista){
            System.out.println(persona.getNombre());
            System.out.println(persona.getEdad());
        }
        
    }
    
}
