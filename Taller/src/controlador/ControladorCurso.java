package controlador;
import java.util.ArrayList;
import modelo.Curso;
public class ControladorCurso {
     private ArrayList<Curso> listaCursos; 
     
     public ControladorCurso(){
            listaCursos = new ArrayList<>();
            
     }
     
     
     public ArrayList<Curso> obtenerCurso(){
        return listaCursos;
    }
     
      
     public boolean guardarCurso(Curso curso){
        Curso auxCurso = buscarCurso(curso.getCodigo());
            if(auxCurso==null){
                listaCursos.add(curso);
                return true;
        }
            return false;
    
    }
     
       public Curso buscarCurso(String codigo){
        for (int i = 0; i <listaCursos.size(); i++) {
            if(listaCursos.get(i).getCodigo().equals(codigo)){
                return listaCursos.get(i);
            }
        }
        return null;
    }
       
    public boolean editaCurso(Curso curso){
        Curso encontrar = buscarCurso(curso.getCodigo());
        
        for (int i = 0; i < listaCursos.size(); i++) {
            if(listaCursos.get(i).getCodigo().equals(curso.getCodigo())){
                encontrar.setNombre(curso.getNombre());
                encontrar.setCantidadCreditos(curso.getCantidadCreditos());
                encontrar.setDocente(curso.getDocente());
                return true;
            }
        }
        return false;
    }
        
        public boolean eliminarCurso(String codigo){
        for (int i = 0; i < listaCursos.size(); i++) {
            if(listaCursos.get(i).getCodigo().equals(codigo)){
            listaCursos.remove(i);
            return true;
            }
        }
    return false;
    }
}
