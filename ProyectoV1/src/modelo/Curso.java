package modelo;

import java.util.ArrayList;

public class Curso {
    private String nombre;
    private Docente docente;
    private ArrayList<Estudiante> estudiantes;
    private Materia materia;
    private ArrayList<Horario> horarios;;
    private ArrayList<Nota> notas;

    public Curso(String nombre, Docente docente, ArrayList<Estudiante> estudiantes, Materia materia, ArrayList<Horario> horarios, ArrayList<Nota> notas) {
        this.nombre = nombre;
        this.docente = docente;
        this.estudiantes = estudiantes;
        this.materia = materia;
        this.horarios = horarios;
        this.notas = notas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public ArrayList<Horario> getHorarios() {
        return horarios;
    }

    public void setHorarios(ArrayList<Horario> horarios) {
        this.horarios = horarios;
    }

    public ArrayList<Nota> getNotas() {
        return notas;
    }

    public void setNotas(ArrayList<Nota> notas) {
        this.notas = notas;
    }
    
            
}
