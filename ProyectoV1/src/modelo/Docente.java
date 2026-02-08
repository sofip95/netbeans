package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Docente extends Persona{
   
    private String empleadoId;
    private ArrayList<Curso> cursos;

    public Docente(String empleadoId, ArrayList<Curso> cursos, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, int edad, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, edad, correo, telefono, esTemporalPassword, rol);
        this.empleadoId = empleadoId;
        this.cursos = cursos;
    }



    public String getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(String empleadoId) {
        this.empleadoId = empleadoId;
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(ArrayList<Curso> cursos) {
        this.cursos = cursos;
    }

    
    
}
