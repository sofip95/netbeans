package controladores;

import excepciones.ExceptionUsuarioExistente;
import excepciones.ExceptionPersonaNoEncontrada;
import java.util.ArrayList;
import modelo.Persona;
import singleton.Singleton;

public class ControladorAdminG {

    private ArrayList<Persona> listaPersonas;

    public ControladorAdminG() {
        this.listaPersonas = Singleton.getInstancia().getPersonas();
    }

    public ArrayList<Persona> getListaPersonas() {
        return listaPersonas;
    }
    
    public Persona buscarPersona(String nombreUsuario){
        for(Persona persona: listaPersonas){
            if(persona.getNombreUsuario().equals(nombreUsuario)){
                return persona;
            }
        }return null;
    }
    
    
    public void agregarAdministrativo(Persona persona)throws ExceptionUsuarioExistente{
        Persona aux = buscarPersona(persona.getNombreUsuario());
        if(aux==null){
            listaPersonas.add(persona);
            singleton.Singleton.getInstancia().escribirPersonas();
        }else{
            throw new ExceptionUsuarioExistente();
        }
    }
    
    public void editarAdministrativo(Persona persona)throws ExceptionUsuarioExistente{
        Persona aux = buscarPersona(persona.getNombreUsuario());
        if(aux!=null){
            if(aux.getNombreUsuario().equals(persona.getNombreUsuario())){
            aux.setNombre(persona.getNombre());
            aux.setCorreo(persona.getCorreo());
            aux.setFechaNacimiento(persona.getFechaNacimiento());
            aux.setPassword(persona.getPassword());
            aux.setTelefono(persona.getTelefono());
            aux.setEsTemporalPassword(persona.isEsTemporalPassword());
            singleton.Singleton.getInstancia().escribirPersonas();
            }else{
            throw new ExceptionUsuarioExistente();
            }
        }
    }
    
   public void eliminarAdministrativo(String nombreUsuario){
        
        Persona aux = buscarPersona(nombreUsuario);
    	
        if (aux != null) {
            for (int i = 0; i < listaPersonas.size(); i++) {
                Persona persona = listaPersonas.get(i);
                if(persona.getNombreUsuario().equals(aux.getNombreUsuario())){
                    listaPersonas.remove(aux);
                    singleton.Singleton.getInstancia().escribirPersonas();
                }
            }
        }else {
            throw new ExceptionPersonaNoEncontrada();
        }      
    }
}
