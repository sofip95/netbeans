package controladores;

import java.util.ArrayList;
import modelo.Persona;
import singleton.Singleton;

public class ControladorUno {
    ArrayList<Persona> listaUsuario;

    public ControladorUno() {
        this.listaUsuario = Singleton.getInstancia().getPersonas();
    }
    
    public ArrayList<Persona> obtenerUsuario(){
        return listaUsuario;
    }
    
    public Persona buscarUsuario(String nombreUsuario){
      for(Persona usuario : listaUsuario){
          if(usuario.getNombreUsuario().equals(nombreUsuario)){
              return usuario;
          }
      }  
      return null;
    }
    
    public boolean agregarUsuario(Persona usuario){
        Persona aux = buscarUsuario(usuario.getNombreUsuario());
         if(aux==null){
                listaUsuario.add(usuario);
                Singleton.getInstancia().escribirPersonas();
                return true;
            }
        return false;
    }
    
    public boolean eliminarUsuario(String nombreUsuario){
        for(Persona usuario : listaUsuario){
            if(usuario.getNombreUsuario().equals(nombreUsuario)){
                listaUsuario.remove(usuario);
                
                Singleton.getInstancia().escribirPersonas();
                return true;
            }
        }
        return false;
    }
    
    public boolean editarUsuario(Persona usuario){
        Persona aux = buscarUsuario(usuario.getNombreUsuario());
        if(aux!=null){
            aux.setNombreUsuario(usuario.getNombreUsuario());
            Singleton.getInstancia().escribirPersonas();
           return true;
        }
        return false;
    }
    public boolean editarPassword(Persona usuario){
        Persona aux = buscarUsuario(usuario.getNombreUsuario());
        if(aux!=null){
            aux.setPassword(usuario.getPassword());
            return true;
        }
        return false;
    }
    
}
