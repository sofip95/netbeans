/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionFechaInvalida;
import Excepciones.ExceptionNoDisponible;
import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionRepetido;
import java.time.LocalDateTime;
import modelo.Bus;
import modelo.Reserva;
import modelo.Tiquete;
import modelo.Viaje;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class ControladorViajes {

    private ControladorEmpresa controlador;
    private ListaEnlazada<Viaje> lista;

    public ControladorViajes() {
        this.lista = singleton.Singleton.getInstancia().getViajes();
        controlador = new ControladorEmpresa();

    }

    public ControladorEmpresa getControlador() {
        return controlador;
    }

    public void setControlador(ControladorEmpresa controlador) {
        this.controlador = controlador;
    }
    
    public Reserva buscarReserva(String id){
        for (int i = 0; i < lista.size(); i++) {
            if(lista.get(i).buscarReserva(id)!=null){
            return lista.get(i).buscarReserva(id);
            }
        }return null;
    }

    public Tiquete buscarTiquet(int id){
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).buscarTiquete(id)!=null) {
                return lista.get(i).buscarTiquete(id);
            }
            
        }
        return null;
    }
    
    public Viaje buscarViaje(String id){
        for (int i = 0; i < lista.size(); i++) {
            if(lista.get(i).getId().equals(id)){
            return lista.get(i);
            }
        }return null;
    }

   public void agregarViaje(Viaje viaje) throws ExceptionRepetido,ExceptionNoDisponible{
        
        if (!isBusAvailable(viaje.getBus(), viaje.getSalida(), viaje.getLlegada())) {
            throw new ExceptionNoDisponible();
        }
        if(buscarViaje(viaje.getId())==null){
        lista.add(viaje);
        viaje.inhabilitar();
        singleton.Singleton.getInstancia().escribirViajes();
        }else{
        throw new ExceptionRepetido();
        }
    }
     private boolean isBusAvailable(Bus bus, LocalDateTime salida, LocalDateTime llegada) {
        for (int i = 0 ; i<lista.size();i++) {
            Viaje v = lista.get(i);
            // Verifica si el bus está asignado a otro viaje que se superponga con el otro
            if (v.getBus().equals(bus) && 
                (salida.isBefore(v.getLlegada().plusDays(1)) && llegada.isAfter(v.getSalida()))) {
                return false; // No disponible
            }
        }
        return true; // Disponible
    }



    public ListaEnlazada<Viaje> getLista() {
        return lista;
    }

    public void setLista(ListaEnlazada<Viaje> lista) {
        this.lista = lista;
    }

}
