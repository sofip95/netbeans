/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionFechaInvalida;
import Excepciones.ExceptionNoDisponible;
import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionRepetido;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Calendar;
import modelo.Bus;
import modelo.Viaje;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */

public class ControladorViajes {

    private ListaEnlazada<Viaje> lista;

    public ControladorViajes() {
        this.lista = singleton.Singleton.getInstancia().getViajes();

    }

    public Viaje buscarViaje(Bus bus,LocalDateTime salida, LocalDateTime llegada) {
          for (int i = 0; i < bus.getViajesProgramados().size(); i++) {
            Viaje aux = bus.getViajesProgramados().get(i);
            if (aux.getLlegada().equals(llegada)&&aux.getSalida().equals(salida)&&aux.getBus().equals(bus)) {
            
                return lista.get(i);
            }

        }
        return null;
    }

    public void addViaje(Viaje viaje)  throws ExceptionNoDisponible{
       if(!isVehiculoDisponible(viaje.getBus(),viaje.getSalida())){
       throw new ExceptionNoDisponible();
}
            validarDisponibilidadV(viaje);
                viaje.getBus().getViajesProgramados().add(viaje);
                singleton.Singleton.getInstancia().escribirViajes();
                singleton.Singleton.getInstancia().escribirEmpresas();
            
       

    }

    public void validarDisponibilidadV(Viaje viaje)throws ExceptionNoDisponible, ExceptionFechaInvalida{
    Bus bus = viaje.getBus();
    LocalDateTime salida = viaje.getSalida();
    
    if(!bus.isDisponible()){
    throw new ExceptionNoDisponible();
    }
    
        for (int i = 0; i < bus.getViajesProgramados().size(); i++) {
            if(hayConflicto(bus.getViajesProgramados().get(i),viaje.getSalida())){
            throw new ExceptionFechaInvalida();
            }
            
            LocalDateTime descanso = bus.getViajesProgramados().get(i).getLlegada().plusDays(1);
            if(viaje.getSalida().isBefore(descanso)){
            throw new ExceptionNoDisponible();
            }
        }
    
    }
    
    public boolean hayConflicto(Viaje existente, LocalDateTime salida){
    LocalDateTime llegadaDescanso = existente.getLlegada().plusDays(1);
return salida.isAfter(existente.getSalida())&&salida.isBefore(llegadaDescanso);
}
    
    public boolean isVehiculoDisponible(Bus bus,LocalDateTime salida){
        for (int i = 0; i < bus.getViajesProgramados().size(); i++) {
            if(hayConflicto(bus.getViajesProgramados().get(i), salida)){
            return false;
}
                
            }return true;
            
        
    }
    
    private void inhabilitar(Viaje viaje){
    Bus bus = viaje.getBus();
    bus.setDisponible(false);
    }

    public void eliminarViaje(Viaje viaje) throws ExceptionNoEncontrado {
       
        for (int i = 0; i < viaje.getBus().getViajesProgramados().size(); i++) {
            Viaje aux = viaje.getBus().getViajesProgramados().get(i);
            if (aux.getLlegada().equals(viaje.getLlegada())&&aux.getSalida().equals(viaje.getSalida())&&aux.getBus().equals(viaje.getBus())) {
                viaje.getBus().getViajesProgramados().remove(i);
                singleton.Singleton.getInstancia().escribirViajes();
                singleton.Singleton.getInstancia().escribirEmpresas();
            } else {
                throw new ExceptionNoEncontrado();
            }
        }
    }

    public ListaEnlazada<Viaje> getLista() {
        return lista;
    }

    public void setLista(ListaEnlazada<Viaje> lista) {
        this.lista = lista;
    }

}
