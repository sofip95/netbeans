/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ControladorPrincipal;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author sofia
 */
public class Auditorio implements Serializable {

    private String tema;
    private ArrayList<Persona> participantes;
    private ControladorPrincipal controlador;

    public Auditorio(ControladorPrincipal controlador) {
        this.tema = null;
        this.participantes = new ArrayList<>();
        this.controlador = controlador;

    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public ArrayList<Persona> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(ArrayList<Persona> participantes) {
        this.participantes = participantes;
    }


    public String validarEstado() {
        if (this.tema == null && this.participantes.isEmpty()) {
            return "blanco"; //Disponible
        } else if (this.tema != null && this.participantes.isEmpty()) {
            return "verde";//Con tema
        } else {
            return "azul";//Ocupado
        }
    }

    public Persona buscarPersona(int id) {
        for (Persona persona : participantes) {
            if (persona.getId() == id) {
                return persona;
            }
        }
        return null;
    }

    public void guardarPersona(Persona persona) throws RuntimeException {
        if (controlador.buscarEnAuditorios(persona) == null) {
            participantes.add(persona);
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
        Persona aux = buscarPersona(id);
        if (aux != null) {
            participantes.remove(aux);
        } else {
            throw new RuntimeException("La persona que desea eliminar no se encuentra");
        }
    }

    public void desocupar(Auditorio auditorio) {
        this.tema = null;
        this.participantes = new ArrayList<>();
    }
}
