/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionNoDisponible;
import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionRepetido;
import java.time.LocalDate;
import java.util.Random;
import modelo.Reserva;
import modelo.Tiquete;
import modelo.Viaje;

/**
 *
 * @author sofia
 */
public class ControladorReservas {

    private ControladorViajes controlador;
    private ControladorTiquetes controladorT;

    public ControladorReservas() {
        controlador = new ControladorViajes();
        controladorT = new ControladorTiquetes();
    }

    public void addReserva(Reserva reserva) throws ExceptionRepetido, ExceptionNoEncontrado, ExceptionNoDisponible {
        Viaje aux = controlador.buscarViaje(reserva.getViaje().getId());
        if (aux != null) {
            if (controlador.buscarReserva(reserva.getId()) == null) {
                if (aux.getPuestosDisponibles() > 0) {
                    aux.addReserva(reserva);
                } else {
                    throw new ExceptionNoDisponible();
                }
            } else {
                throw new ExceptionRepetido();
            }
        } else {
            throw new ExceptionNoEncontrado();
        }

    }
    
    public void efectuar(Reserva reserva)throws ExceptionNoEncontrado{
        Random random = new Random();
        int idT =( random.nextInt(1000) + 1);
    if(controlador.buscarTiquet(idT)==null){
    Tiquete tiquete = new Tiquete(idT, reserva.getViaje(), reserva.getCliente(), LocalDate.now(), false);
        controladorT.addTiquete(tiquete, reserva.getViaje().getId());
        reserva.getViaje().eliminarREfectuar(reserva.getId());
        singleton.Singleton.getInstancia().escribirViajes();
    }else{
    throw new ExceptionNoEncontrado();
    }
    }

    public void cancelar(String id, String viaje) throws ExceptionNoEncontrado {
        Viaje aux = controlador.buscarViaje(viaje);
        if (aux != null) {
            if (controlador.buscarReserva(id) != null) {
                aux.eliminarR(id);
            } else {
                throw new ExceptionNoEncontrado();
            }
        } else {
            throw new ExceptionNoEncontrado();
        }
    }

}
