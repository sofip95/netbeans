package controladores;
import excepciones.ExceptionCursoExistente;
import excepciones.ExceptionIDRepetido;
import excepciones.ExceptionNoEncontrado;
import java.util.ArrayList;
import modelo.Curso;
import modelo.Periodo;
import singleton.Singleton;

public class ControladorGestionCurso {
     private ArrayList<Curso> listaCursos;

    public ControladorGestionCurso() {
    listaCursos = Singleton.getInstancia().getCursos();
    }

    public ArrayList<Curso> getListaCursos() {
        return listaCursos;
    }
    
    public Curso buscarCurso(String id){
        for(Curso curso: listaCursos){
            if(curso.getId().equals(id)){
                return curso;
            }
        }return null;
    }

    public boolean buscarPorNombre(Curso curso){
        Curso aux1 = buscarCurso(curso.getId());
        if(aux1==null){
            for (int i = 0; i < listaCursos.size(); i++) {
                Curso aux = listaCursos.get(i);
                if(aux.getNombre().equals(curso.getNombre())){
                    if(aux.getPeriodo().equals(curso.getPeriodo())||aux.getPrograma().equals(curso.getPrograma())||aux.getJornada().equals(curso.getJornada())){
                        return false;
                    }
                }else {
                    return true;
                }
            }
        }return true;
    }
    
    public void agregarCurso(Curso curso)throws ExceptionIDRepetido, ExceptionCursoExistente{
        Curso aux = buscarCurso(curso.getId());
        boolean validar = buscarPorNombre(curso);
        if(aux==null){
            if(validar==false){
                    throw new ExceptionCursoExistente();
            }else{
                    listaCursos.add(curso);
                    singleton.Singleton.getInstancia().escribirCursos();
                }
        }else{
            throw new ExceptionIDRepetido();
        }
            
        
        
    }
    
  
    
   public void eliminarCurso(String id) throws ExceptionNoEncontrado{
        Curso aux = buscarCurso(id);
        if (aux != null) {
            for (int i = 0; i < listaCursos.size(); i++) {
                Curso curso = listaCursos.get(i);
                if(curso.getId().equals(aux.getId())){
                    listaCursos.remove(aux);
                    singleton.Singleton.getInstancia().escribirCursos();
                }
            }
        }else {
            throw new ExceptionNoEncontrado();
        }      
    }
}
