/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionNoEncontrado;
import modelo.Tiquete;

/**
 *
 * @author sofia
 */
public class ControladorDevolucion {

    private ControladorViajes controladorV;

    public ControladorDevolucion() {
        controladorV = new ControladorViajes();
    }

    public void devolver(Tiquete tiquete) throws ExceptionNoEncontrado {
        if (controladorV.buscarTiquet(tiquete.getId()) != null) {
            if (tiquete.isUsoPuntos()) {
                tiquete.getCliente().setPuntos((int) (tiquete.getCliente().getPuntos()-((tiquete.getViaje().getValorUnitario()/10000)*3)));
                singleton.Singleton.getInstancia().escribirUsuarios();
            }
            tiquete.getCliente().getDevoluciones().add(tiquete);
            tiquete.getViaje().setPuestosDisponibles(tiquete.getViaje().getPuestosDisponibles() + 1);
            tiquete.getViaje().cancelarTiquet(tiquete.getId());
            singleton.Singleton.getInstancia().escribirViajes();
            singleton.Singleton.getInstancia().escribirUsuarios();
        } else {
            throw new ExceptionNoEncontrado();
        }
    }

}
