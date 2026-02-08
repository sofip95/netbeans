package controladores;

import Singleton.Singleton;
import java.util.ArrayList;
import modelo.Persona;
import serializadora.Serializadora;

public class ControladorUno {
    ArrayList <Persona> lista;

    public ControladorUno() {
    
        lista = Singleton.getInstancia().getLista();
        
    }
    public void agregar(Persona persona){
        
        lista.add(persona);
        Singleton.getInstancia().escribirObjeto();
    
    }
    
}
