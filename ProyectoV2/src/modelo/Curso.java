package modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Curso implements Serializable{
    private String id;
      private Docente docente;
    private ArrayList<Estudiante> estudiantes;
    private String nombre;
    private String materia;
    private Periodo periodo;
    private ArrayList<Horario> horarios;
    private ArrayList<Nota> notas;
    private String jornada;
    private String programa;

    
    public Curso(String id, Docente docente, String nombre, String materia, Periodo periodo,  String jornada, String programa) {
        this.id = id;
        this.docente = docente;
        this.nombre = nombre;
        this.materia = materia;
        this.periodo = periodo;
        this.jornada = jornada;
        this.programa = programa;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public Periodo getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Periodo periodo) {
        this.periodo = periodo;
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

    @Override
    public String toString() {
        return id+" "+nombre+" "+materia+" "+docente; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}
