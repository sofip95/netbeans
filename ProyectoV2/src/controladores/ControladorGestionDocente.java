package controladores;

import excepciones.ExceptionCodigoRepetido;
import excepciones.ExceptionNoEncontrado;
import excepciones.ExceptionPersonaNoEncontrada;
import excepciones.ExceptionUsuarioExistente;
import java.util.ArrayList;
import modelo.Docente;
import modelo.Persona;
import singleton.Singleton;

public class ControladorGestionDocente {
     private ArrayList<Persona> listaPersonas;

    public ControladorGestionDocente() {
    listaPersonas = Singleton.getInstancia().getPersonas();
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
    public Docente buscarId(String empleadoId){
     for(Persona persona: listaPersonas){
         if(persona instanceof Docente aux){
            if(aux.getEmpleadoId().equals(empleadoId)){
                return aux;
            }
         }
     }return null;
    }
    
    
    public void agregarDocente(Persona persona)throws ExceptionUsuarioExistente,ExceptionCodigoRepetido,ExceptionNoEncontrado{
        Persona aux = buscarPersona(persona.getNombreUsuario());
        if(aux==null){
          if(persona instanceof Docente aux1){
            Docente validar = buscarId(aux1.getEmpleadoId());
            if(validar == null){
            listaPersonas.add(persona);
            singleton.Singleton.getInstancia().escribirPersonas();
            }else{
                throw new ExceptionCodigoRepetido();
            }
          }
        }else{
            throw new ExceptionUsuarioExistente();
          }
    }
    
      public void editarDocente(Persona persona)throws ExceptionUsuarioExistente,ExceptionPersonaNoEncontrada,ExceptionCodigoRepetido{
        if(persona instanceof Docente){
        Docente aux1 = (Docente)persona;
        Docente aux = (Docente)buscarPersona(persona.getNombreUsuario());
        Docente validar = buscarId(aux1.getEmpleadoId());
        if(aux!=null){
            if(validar==null){
            if(aux.getNombreUsuario().equals(aux1.getNombreUsuario())){
                aux.setNombre(aux1.getNombre());
                aux.setCorreo(aux1.getCorreo());
                aux.setFechaNacimiento(aux1.getFechaNacimiento());
                aux.setPassword(aux1.getPassword());
                aux.setTelefono(aux1.getTelefono());
                aux.setNombreUsuario(aux1.getNombreUsuario());
                aux.setEmpleadoId(aux1.getEmpleadoId());
                    singleton.Singleton.getInstancia().escribirPersonas();
            }else{
            throw new ExceptionUsuarioExistente();
            }}else{
                throw new ExceptionCodigoRepetido();
            }
        }else{
            throw new ExceptionPersonaNoEncontrada();
        }
        }
    }
    
   public void eliminarDocente(String nombreUsuario) throws ExceptionPersonaNoEncontrada {
        
        Persona aux = buscarPersona(nombreUsuario);
    	
        if (aux != null && aux instanceof Docente) {
            for (int i = 0; i < listaPersonas.size(); i++) {
                Persona persona = listaPersonas.get(i);
                if(persona instanceof Docente && persona.getNombreUsuario().equals(aux.getNombreUsuario())){
                    listaPersonas.remove(aux);
                    singleton.Singleton.getInstancia().escribirPersonas();
                }
            }
        }else {
            throw new ExceptionPersonaNoEncontrada();
        }      
    }
}
