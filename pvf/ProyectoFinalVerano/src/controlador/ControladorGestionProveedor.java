/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.ExceptionUsuarioNoExistente;
import excepciones.ExceptionUsuarioRepetido;
import java.util.ArrayList;
import modelado.Persona;
import modelado.Proveedor;

public class ControladorGestionProveedor {
    private ArrayList<Persona> listaPersonas;

    public ControladorGestionProveedor(){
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
    
    public void eliminarPersona(String id)throws ExceptionUsuarioNoExistente{
        Persona aux = buscarPersona(id);
        if(aux!=null && aux instanceof Proveedor){
            for (int i = 0; i < listaPersonas.size(); i++){
                Persona persona = listaPersonas.get(i);
                if(persona instanceof Proveedor && persona.getId().equals(aux.getId())){
                    listaPersonas.remove(aux);
                    singleton.Singleton.getINSTANCIA().escribirPersona();
                }
            }
        }else{
            throw new ExceptionUsuarioNoExistente();
        }
    }
    
    public void editarPersona(Persona persona)throws ExceptionUsuarioNoExistente{
        if(persona instanceof Proveedor){
            Proveedor aux = (Proveedor) buscarPersona(persona.getId());
            Proveedor aux1 = (Proveedor) persona;
        if(aux!=null){
            aux.setEdad(aux1.getEdad());
            aux.setNombre(aux1.getNombre());
            aux.setTelefono(aux1.getTelefono());
            aux.setNumContacto(aux1.getNumContacto());
            singleton.Singleton.getINSTANCIA().escribirPersona();
        }else{
            throw new ExceptionUsuarioNoExistente();
        }
        }   
    }
}
