/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.ExceptionUsuarioRepetido;
import excepciones.ExceptionUsuarioNoExistente;
import java.util.ArrayList;
import modelado.EncargadoInven;
import modelado.Persona;

/**
 *
 * @author Victus
 */
public class ControladorGestionInventario {
    
    private ArrayList<Persona> listaPersonas;
    
    public ControladorGestionInventario(){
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
    
    public void eliminarPersona(String id) throws ExceptionUsuarioNoExistente{
        Persona aux = buscarPersona(id);
        if(aux!=null&&aux instanceof EncargadoInven){
            for(int i = 0; i < listaPersonas.size(); i++) {
                Persona persona = listaPersonas.get(i);
                if(persona instanceof EncargadoInven&&persona.getId().equals(aux.getId())){
                    listaPersonas.remove(aux);
                    singleton.Singleton.getINSTANCIA().escribirPersona();
                }
            }
        }else{
            throw new ExceptionUsuarioNoExistente();
        }
    }
    
    public void editarPersona(Persona persona) throws ExceptionUsuarioNoExistente{
        if(persona instanceof EncargadoInven){
            EncargadoInven aux = (EncargadoInven) buscarPersona(persona.getId());
            EncargadoInven aux1 = (EncargadoInven) persona;
        if(aux!=null){
            aux.setContraseña(aux1.getContraseña());
            aux.setEdad(aux1.getEdad());
            aux.setNombre(aux1.getNombre());
            aux.setProfesion(aux1.getProfesion());
            aux.setTelefono(aux1.getTelefono());
            singleton.Singleton.getINSTANCIA().escribirPersona();
        }else{
            throw new ExceptionUsuarioNoExistente();
        }
        }   
    }    
}
