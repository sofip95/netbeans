/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controladores.ControladorPrincipal;
import java.io.Serializable;
import java.util.ArrayList;
import util.Lista;

/**
 *
 * @author sofia
 */
public class Auditorio implements Serializable {

    private String tema;
    private Lista participantes;
    private ControladorPrincipal controlador;

    public Auditorio(ControladorPrincipal controlador) {
        this.tema = null;
        this.participantes = new Lista();
        this.controlador = controlador;

    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public Lista getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Lista participantes) {
        this.participantes = participantes;
    }
    

   

    public String validarEstado() {
        if (this.tema == null && this.participantes.isEmpty()) {
            return "blanco"; // Disponible
        } else if (this.tema != null && this.participantes.isEmpty()) {
            return "verde";// Con tema
        } else {
            return "azul";// Ocupado
        }
    }

    public Persona buscarPersona(int id) {
        for (int i = 0; i<participantes.getSize(); i++) {
            if (participantes.obtener(i).getId() == id) {
                return participantes.obtener(i);
            }
        }
        return null;
    }

    public void guardarPersona(Persona persona) throws RuntimeException {
        if (controlador.buscarEnAuditorios(persona.getId()) == null) {
            int c = 0;
            participantes.addEspecifico(c,persona);
            c++;
        } else {
            throw new RuntimeException("Otra persona con ese Id ya existe");
        }
    }

    public void editarPersona(Persona persona) throws RuntimeException {
        Persona aux = buscarPersona(persona.getId());
        if (aux != null) {
            aux.setEdad(persona.getEdad());
            aux.setNombre(persona.getNombre());
            return;
        }
        throw new RuntimeException("La persona que desea editar no se encuentra");
    }

    public void eliminarPersona(int id) {
        for (int i = 0; i < participantes.getSize(); i++) {
            if(participantes.obtener(i).==id){
            participantes.remove(i,id);
            }
        }
            throw new RuntimeException("La persona que desea eliminar no se encuentra");
        
    }

    public void desocupar(Auditorio auditorio) {
        this.tema = null;
        this.participantes = new Lista();
    }
}
