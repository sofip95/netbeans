/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import excepciones.ExceptionHorarioExistente;
import excepciones.ExceptionIDRepetido;
import excepciones.ExceptionNoEncontrado;
import java.util.ArrayList;
import modelo.Horario;
import singleton.Singleton;

/**
 *
 * @author sofia
 */
public class ControladorHorario {
     private ArrayList<Horario> listaHorarios;

    public ControladorHorario() {
    listaHorarios = Singleton.getInstancia().getHorarios();
    }

    public ArrayList<Horario> getListaHorarios() {
        return listaHorarios;
    }
    
    public Horario buscarHorario(String id){
        for(Horario horario: listaHorarios){
            if(horario.getId().equals(id)){
                return horario;
            }
        }return null;
    }

    public boolean buscarPorDia(Horario horario){
        Horario aux1 = buscarHorario(horario.getId());
        if(aux1==null){
            for (int i = 0; i < listaHorarios.size(); i++) {
                Horario aux = listaHorarios.get(i);
                if(aux.getDia().equals(horario.getDia())){
                    if(aux.getHoraInicio().equals(horario.getHoraInicio())||aux.getHoraFin().equals(horario.getHoraFin())){
                        return false;
                    }
                }else {
                    return true;
                }
            }
        }return true;
    }
    
    public void agregarHorario(Horario horario)throws ExceptionIDRepetido,ExceptionHorarioExistente {
        Horario aux = buscarHorario(horario.getId());
        boolean validar = buscarPorDia(horario);
        if(aux==null){
            if(validar==false){
                    throw new ExceptionHorarioExistente();
            }else{
                    listaHorarios.add(horario);
                    singleton.Singleton.getInstancia().escribirHorarios();
                }
        }else{
            throw new ExceptionIDRepetido();
        }
            
        
        
    }
    
  public void editarHorario(Horario horario)throws ExceptionHorarioExistente,ExceptionNoEncontrado,ExceptionIDRepetido{
        Horario aux = buscarHorario(horario.getId());
        boolean validar = buscarPorDia(horario);
        if(aux!=null){
            if(validar==true){
            if(aux.getId().equals(horario.getId())){
                aux.setDia(horario.getDia());
                aux.setHoraInicio(horario.getHoraInicio());
                aux.setPeriodo(horario.getPeriodo());
                    singleton.Singleton.getInstancia().escribirHorarios();
            }else{
            throw new ExceptionHorarioExistente();
            }}else{
                throw new ExceptionIDRepetido();
            }
        }else{
            throw new ExceptionNoEncontrado();
        }
        
    }
    
   public void eliminarHorario(String id) throws ExceptionNoEncontrado{
        Horario aux = buscarHorario(id);
        if (aux != null) {
            for (int i = 0; i < listaHorarios.size(); i++) {
                Horario horario = listaHorarios.get(i);
                if(horario.getId().equals(aux.getId())){
                    listaHorarios.remove(aux);
                    singleton.Singleton.getInstancia().escribirHorarios();
                }
            }
        }else {
            throw new ExceptionNoEncontrado();
        }      
    }
}
