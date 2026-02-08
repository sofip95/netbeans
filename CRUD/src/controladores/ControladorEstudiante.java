package controladores;
import java.util.ArrayList;
import modelo.Estudiante;
public class ControladorEstudiante {
    
    Estudiante[] estudiantes;
    
    // ArrayList -> Lista en forma de arreglo con tamaño dinámico
    // ArrayList <Tipo_Por_Guardar> nombre(plural) =  new ArrayList <>();
    ArrayList<Estudiante> listaEstudiantes;
    
    
    public ControladorEstudiante(){
        
        estudiantes = new Estudiante[3];
        listaEstudiantes = new ArrayList<>();
        
        
    }
    
    public boolean agregarEstudianteLista(Estudiante estudiante){
        Estudiante aux = buscarEstudianteLista(estudiante.getCodigo());
       
        if(aux==null&& estudiante.getEdad()>=18&&listaEstudiantes.size()<8){
           
            listaEstudiantes.add(estudiante);
                return true;
            
        
        }
            return false;
        
    }
       
    public boolean agregarEstudiante(Estudiante estudiante){
        
        for (int i = 0; i < estudiantes.length; i++) {
            
            if(estudiantes[i]== null){
                
                estudiantes[i]=estudiante;
                return true;
                
            }
        }
        return false;
    }
    
    public Estudiante buscarEstudianteLista(int codigo){
        
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            if(listaEstudiantes.get(i).getCodigo() == codigo){
                return listaEstudiantes.get(i);
            }
        }
        return null;
        
    }
    
    public Estudiante buscarEstudiante(int codigo){
        for (int i = 0; i < estudiantes.length; i++) {
            if(estudiantes[i]!= null&& estudiantes[i].getCodigo()==codigo){
                return estudiantes[i];
            }
        }
        return null;
    }
    
  
    
    public boolean eliminarEstudiante(int codigo){
        Estudiante aux = buscarEstudiante(codigo);
        if(aux!=null){
           for (int i = 0; i < estudiantes.length; i++) {
                if(estudiantes[i].getCodigo()==codigo){
                   estudiantes[i]=null;
                   return true;
                }
            }
        }
           return false;   
    }
    
    public boolean editarEstudiante(Estudiante estudiante) {
    	Estudiante aux = buscarEstudiante(estudiante.getCodigo());
    	if (aux != null) {
            aux.setNombre(estudiante.getNombre());
            aux.setEdad(estudiante.getEdad());
            return true;
        }
    	return false ;
    }
        
}
