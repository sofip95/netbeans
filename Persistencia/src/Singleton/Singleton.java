package Singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import modelo.Persona;

public class Singleton {
    
    private static final Singleton INSTANCIA = new Singleton();

    private ArrayList<Persona> lista;
    
    private Singleton() {
        lista = leer();
    }
    
    public static Singleton getInstancia(){
        return INSTANCIA;
    }

    public ArrayList<Persona> getLista() {
        return lista;
    }
    
    public void escribirObjeto(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("personas.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(lista);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
    
        public ArrayList<Persona> leer(){
        try{
            
            FileInputStream archivo
                    = new FileInputStream("personas.dat");
            ObjectInputStream lector
                    = new ObjectInputStream(archivo);
            
            return (ArrayList<Persona>) lector.readObject();
            
        }catch(IOException | ClassNotFoundException ex){
            
            //ex.printStackTrace();
            return new ArrayList<>();
        
        }
    }
    
}
