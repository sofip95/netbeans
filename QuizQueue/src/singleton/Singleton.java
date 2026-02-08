/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import modelo.Atencion;
import modelo.Persona;
import util.ListaEnlazada;
import util.Queue;

/**
 *
 * @author sofia
 */
public class Singleton {
    private static final Singleton INSTANCIA = new Singleton();
    private Queue<Persona> personas;
    private ListaEnlazada<Atencion> atenciones;

    public Singleton() {
    this.personas = leerPersonas();
    this.atenciones = leerAtenciones();
    }
    public static Singleton getInstancia(){
        return INSTANCIA;
    }
    
 public void escribirPersonas(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("personas.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(personas);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
  public void escribirAtenciones(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("atenciones.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(atenciones);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
 
   public Queue<Persona> leerPersonas() {
        try{
            FileInputStream archivo
                    = new FileInputStream("personas.dat");
            ObjectInputStream lector
                    = new ObjectInputStream(archivo);
            return (Queue<Persona>) lector.readObject();
        } catch (IOException | ClassNotFoundException ex){
            return new Queue<>();                 
        }
    }
   
    public ListaEnlazada<Atencion> leerAtenciones() {
        try{
            FileInputStream archivo
                    = new FileInputStream("atenciones.dat");
            ObjectInputStream lector
                    = new ObjectInputStream(archivo);
            return (ListaEnlazada<Atencion>) lector.readObject();
        } catch (IOException | ClassNotFoundException ex){
            return new ListaEnlazada<>();                 
        }
    }

    public Queue<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(Queue<Persona> personas) {
        this.personas = personas;
    }

    public ListaEnlazada<Atencion> getAtenciones() {
        return atenciones;
    }

    public void setAtenciones(ListaEnlazada<Atencion> atenciones) {
        this.atenciones = atenciones;
    }
   
    
}
