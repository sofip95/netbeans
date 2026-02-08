/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import java.util.ArrayList;
import modelo.Curso;

/**
 *
 * @author brian
 */
public class ControladorCurso {

    ArrayList<Curso> cursos;

    public ControladorCurso() {
        cursos = new ArrayList<>();
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }

    public Curso buscarCurso(int id) {
        for (Curso curso : cursos) {
            if (curso.getId() == id) {
                return curso;
            }
        }
        return null;
    }

    public boolean agregarCurso(Curso curso) {
        Curso aux = buscarCurso(curso.getId());
        if (aux == null) {
            cursos.add(curso);
            return true;
        }
        return false;
    }

    public boolean editarCurso(Curso curso) {
        Curso aux = buscarCurso(curso.getId());
        if (aux != null) {
            aux.setDocente(curso.getDocente());
            aux.setNombre(curso.getNombre());
            aux.setCreditos(curso.getCreditos());
            return true;
        }
        return false;
    }

    public boolean eliminarCurso(int id) {
        for (Curso curso : cursos) {
            if (curso.getId() == id) {
                cursos.remove(curso);
                return true;
            }
        }
        return false;
    }

}
