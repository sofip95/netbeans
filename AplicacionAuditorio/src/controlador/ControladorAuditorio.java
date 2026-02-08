/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Auditorio;
import modelo.Participante;
import util.IList;

/**
 *
 * @author JUAN
 */
public class ControladorAuditorio {

    private Auditorio auditorio;
    private ControladorPrincipal controladorPrincipal;

    public ControladorAuditorio(Auditorio auditorio, ControladorPrincipal controladorPrincipal) {
        this.auditorio = auditorio;
        this.controladorPrincipal = controladorPrincipal;
    }

    public IList<Participante> getListaParticipantes() {
        return auditorio.getListaParticipantes();
    }

    public void guardarParticipante(Participante participante) throws RuntimeException {
        if (controladorPrincipal.participanteRegistradoEnOtroAuditorio(participante.getCedula())) {
            throw new RuntimeException("El participante ya existe en otro auditorio");
        }
        auditorio.guardarParticipante(participante);
    }

    public Participante buscarParticipante(int cedula) {
        return auditorio.buscarParticipante(cedula);
    }

    public void editarParticipante(Participante participante) throws RuntimeException {
        auditorio.editarParticipante(participante);
    }

    public void eliminarParticipante(int cedula) throws RuntimeException {
        auditorio.eliminarParticipante(cedula);
    }

    public void desocuparAuditorio() throws RuntimeException {
        auditorio.desocuparAuditorio();
    }
    
    public void editarTema(String tema) throws RuntimeException{
        auditorio.editarTema(tema);
    }
    
    public String getTema(){
        return auditorio.getTema();
    }

}
