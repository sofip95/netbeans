/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import util.IList;
import util.ListaEnlazada;

/**
 *
 * @author JUAN
 */
public class Auditorio {

    private String tema;
    private IList<Participante> listaParticipantes;

    public Auditorio() {
        listaParticipantes = new ListaEnlazada<>();
    }
    

    public IList getListaParticipantes() {
        return listaParticipantes;
    }

    public boolean tieneTemaAsignado() {
        return tema != null && !tema.isEmpty();
    }

    public boolean validarAuditorioOcupado() {
        return !listaParticipantes.isEmpty();
    }

    public void guardarParticipante(Participante participante) throws RuntimeException {
        if (!tieneTemaAsignado()) {
            throw new RuntimeException("El auditorio no tiene tema asignado");
        }
        Participante aux = buscarParticipante(participante.getCedula());
        if (aux == null) {
            listaParticipantes.add(participante);
            return;
        }
        throw new RuntimeException("El participante ya existe en el auditorio");
    }

    public Participante buscarParticipante(int cedula) {
        for (int i = 0; i < listaParticipantes.size(); i++) {
            if (listaParticipantes.get(i).getCedula() == cedula) {
                return listaParticipantes.get(i);
            }
        }
        return null;
    }

    public void editarParticipante(Participante participante) throws RuntimeException {
        if (!tieneTemaAsignado()) {
            throw new RuntimeException("No hay ningun participante para editar");
        }
        Participante aux = buscarParticipante(participante.getCedula());
        if (aux != null) {
            aux.setNombre(participante.getNombre());
            return;
        }
        throw new RuntimeException("No se encuentra el participante que desea editar");
    }

    public void eliminarParticipante(int cedula) throws RuntimeException {
        if (!tieneTemaAsignado()) {
            throw new RuntimeException("No hay ningun participante para eliminar");
        }
        for (int i = 0; i < listaParticipantes.size(); i++) {
            if (listaParticipantes.get(i).getCedula() == cedula) {
                listaParticipantes.remove(i);
                return;
            }
        }
        throw new RuntimeException("No se encuentra el participante que desea eliminar");
    }

    public void desocuparAuditorio() throws RuntimeException {
        if (tieneTemaAsignado()) {
            this.tema = null;
            this.listaParticipantes.clear();
            return;
        }
        throw new RuntimeException("No hay ninguna exposicion a desocupar");
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void editarTema(String tema) {
        if (!tieneTemaAsignado()) {
            setTema(tema);
            return;
        }
        throw new RuntimeException("El auditorio ya tiene un tema, desocupar para agregar uno nuevo");
    }

    public String getTema() {
        return tema;
    }

}
