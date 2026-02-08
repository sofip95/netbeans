/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelo.Auditorio;
import modelo.Persona;

/**
 *
 * @author sofia
 */
public class ControladorEst {

    private Auditorio auditorio;

    public ControladorEst(Auditorio auditorio) {
        this.auditorio = auditorio;
    }

    public Auditorio getAuditorio() {
        return auditorio;
    }

    public void setAuditorio(Auditorio auditorio) {
        this.auditorio = auditorio;
    }

    public ArrayList<Persona> getPersonas() {
        return auditorio.getParticipantes();
    }

    public void guardarPersona(Persona persona) throws RuntimeException {
        auditorio.guardarPersona(persona);
    }

    public Persona buscarP(int id) {
        return auditorio.buscarPersona(id);
    }

    public void editarPersona(Persona persona) throws RuntimeException {
        auditorio.editarPersona(persona);
    }

    public void eliminarPersona(int id) throws RuntimeException {
        auditorio.eliminarPersona(id);
    }

    public void desocupar(Auditorio auditorio) {
        auditorio.desocupar(auditorio);
    }
}
