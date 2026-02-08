/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionNoDisponible;
import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionPuntosInsuficientes;
import Excepciones.ExceptionRepetido;
import Excepciones.ExceptionValorFueraDeRango;
import modelo.Cliente;
import modelo.Tiquete;
import modelo.Usuario;
import modelo.Viaje;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class ControladorTiquetes {

    private ControladorViajes controlador;

    public ControladorTiquetes() {
        controlador = new ControladorViajes();

    }
    
    

    public void enqueue(Cliente usuario, Viaje viaje) {
        viaje.enqueue(usuario);
        singleton.Singleton.getInstancia().escribirViajes();
    }

    public void addTiquete(Tiquete tiquete, String viaje) throws ExceptionRepetido, ExceptionNoEncontrado {
        if (!tiquete.isUsoPuntos()) {
            Viaje aux = controlador.buscarViaje(viaje);
            if (aux != null) {
                if (controlador.buscarTiquet(tiquete.getId()) == null) {
                    aux.addTiquete(tiquete);
                    tiquete.getCliente().acumularPuntos(aux.getValorUnitario());
                    singleton.Singleton.getInstancia().escribirUsuarios();
                } else {
                    throw new ExceptionRepetido();
                }

            } else {
                throw new ExceptionNoEncontrado();
            }
        } else {
            addTPuntos(tiquete, viaje);
        }
    }

    public void addTPuntos(Tiquete tiquete, String viaje) throws ExceptionRepetido, ExceptionPuntosInsuficientes, ExceptionValorFueraDeRango {
        if (tiquete.getCliente().tienePuntosSuficientes()) {
            Viaje aux = controlador.buscarViaje(viaje);
            if (aux != null) {
                if (aux.getValorUnitario() <= 30000) {
                    if (controlador.buscarTiquet(tiquete.getId()) == null) {
                        aux.addTiquete(tiquete);
                        tiquete.getCliente().setPuntos(tiquete.getCliente().getPuntos() - 90);
                        tiquete.getCliente().getHistorial().add(tiquete);
                        singleton.Singleton.getInstancia().escribirUsuarios();
                    } else {
                        throw new ExceptionRepetido();
                    }
                } else {
                    throw new ExceptionValorFueraDeRango();
                }
            } else {
                throw new ExceptionNoEncontrado();
            }
        } else {
            throw new ExceptionPuntosInsuficientes();

        }
    }

}
