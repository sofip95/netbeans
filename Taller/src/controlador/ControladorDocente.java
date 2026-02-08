package controlador;

import java.util.ArrayList;
import modelo.Docente;

public class ControladorDocente {
    
    private ArrayList<Docente> listaDocentes;
   
    
    public ControladorDocente(){
        listaDocentes = new ArrayList<>();
     
    }
    
    public ArrayList<Docente> obtenerDocente(){
              
            return listaDocentes;  
        
    
    }
    
    
    
    public boolean guardarDocente(Docente docente){
        Docente aux = buscarDocente(docente.getId());
        
        if(aux==null&&docente.getEdad()>=18){
            listaDocentes.add(docente);
            return true;
        }
        return false;
    
    }
    
     
    
    public Docente buscarDocente(String id){
        
        for (int i = 0; i <listaDocentes.size(); i++) {
            if(listaDocentes.get(i).getId().equals(id)){
                return listaDocentes.get(i);
            }
        }
        return null;
    }
    
    
  
    
    public boolean editarDocente(Docente docente){
        if(docente.getEdad()<18){
            return false;
        }
        Docente aux = buscarDocente(docente.getId());
        for (int i = 0; i < listaDocentes.size(); i++) {
            if(listaDocentes.get(i).getId().equals(docente.getId())){
                aux.setId(docente.getId());
                aux.setNombre(docente.getNombre());
                aux.setEdad(docente.getEdad());
                aux.setCorreo(docente.getCorreo());
                return true;
                
            }
        }
        return false;
    }
    
   
    
    public boolean eliminarDocente(String id){
        for (int i = 0; i < listaDocentes.size(); i++) {
            if(listaDocentes.get(i).getId().equals(id)){
            listaDocentes.remove(i);
            return true;
            }
        }
    return false;
    }

    
}
