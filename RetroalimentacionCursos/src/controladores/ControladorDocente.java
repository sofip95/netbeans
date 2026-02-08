/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import java.util.ArrayList;
import modelo.Docente;

/**
 *
 * @author brian
 */
public class ControladorDocente {

    ArrayList<Docente> docentes;

    public ControladorDocente() {
        docentes = new ArrayList<>();
    }

    public ArrayList<Docente> getDocentes() {
        return docentes;
    }

    public Docente buscarDocente(int codigo) {
        for (int i = 0; i < docentes.size(); i++) {
            if (docentes.get(i).getCodigo() == codigo) {
                return docentes.get(i);
            }
        }
        return null;
    }

    public boolean agregarDocente(Docente docente) {
        Docente aux = buscarDocente(docente.getCodigo());
        if (aux == null && docente.getEdad() >= 18) {
            docentes.add(docente);
            return true;
        }
        return false;
    }

    public boolean editarDocente(Docente docente) {
        Docente aux = buscarDocente(docente.getCodigo());
        if (aux != null) {
            aux.setEdad(docente.getEdad());
            aux.setNombre(docente.getNombre());
            aux.setProfesion(docente.getProfesion());
            return true;
        }
        return false;
    }

    public boolean eliminarDocente(int codigo) {
        for (int i = 0; i < docentes.size(); i++) {
            if (docentes.get(i).getCodigo() == codigo) {
                docentes.remove(i);
                return true;
            }
        }
        return false;
    }

}
