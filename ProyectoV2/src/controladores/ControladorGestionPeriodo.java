package controladores;

import excepciones.ExceptionIDRepetido;
import excepciones.ExceptionNoEncontrado;
import excepciones.ExceptionPeriodoActivo;
import java.util.ArrayList;
import modelo.Periodo;
import singleton.Singleton;

public class ControladorGestionPeriodo {
      private ArrayList<Periodo> listaPeriodos;

    public ControladorGestionPeriodo() {
    listaPeriodos = Singleton.getInstancia().getPeriodos();
    }

    public ArrayList<Periodo> obtenerListaPeriodos() {
        return listaPeriodos;
    }
    
    public Periodo buscarPeriodo(String id){
        for(Periodo periodo: listaPeriodos){
            if(periodo.getId().equals(id)){
                return periodo;
            }
        }return null;
    }
   
    
    public void agregarPeriodo(Periodo periodo)throws ExceptionIDRepetido{
        Periodo aux = buscarPeriodo(periodo.getId());
        if(aux==null){
            listaPeriodos.add(periodo);
            singleton.Singleton.getInstancia().escribirPeriodos();
        }else{
            throw new ExceptionIDRepetido();
        }
    }
    
    public void editarPeriodo(Periodo periodo)throws ExceptionNoEncontrado{
        Periodo aux = buscarPeriodo(periodo.getId());
        if(aux!=null){
            if(aux.getId().equals(periodo.getId())){
                aux.setNombre(periodo.getNombre());
                aux.setFechaFinal(periodo.getFechaFinal());
                aux.setFechaInicio(periodo.getFechaInicio());
                aux.setEstado(periodo.isEstado());
                singleton.Singleton.getInstancia().escribirPeriodos();
            }
        }else{
            throw new ExceptionNoEncontrado();
        }
    }
    
   public void eliminarPeriodo(String id) throws ExceptionNoEncontrado{
        Periodo aux = buscarPeriodo(id);
        if (aux != null) {
            for (int i = 0; i < listaPeriodos.size(); i++) {
                Periodo periodo = listaPeriodos.get(i);
                if(periodo.getId().equals(aux.getId())){
                    listaPeriodos.remove(aux);
                    singleton.Singleton.getInstancia().escribirPeriodos();
                }
            }
        }else {
            throw new ExceptionNoEncontrado();
        }      
    }
   public void validarEstado(Periodo periodo,boolean estado)throws ExceptionPeriodoActivo{
      
       if(estado == true){
          if(listaPeriodos.stream().noneMatch(obj -> obj.isEstado())){
                   periodo.setEstado(true);
                   singleton.Singleton.getInstancia().escribirPeriodos();
               }else{
                    periodo.setEstado(false);
                    singleton.Singleton.getInstancia().escribirPeriodos();
                    throw new ExceptionPeriodoActivo();
               }
            
       }else{
           periodo.setEstado(false);
            singleton.Singleton.getInstancia().escribirPeriodos();
       }

      
   }
}
