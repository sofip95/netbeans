package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Estudiante extends Persona{
    
    private String codigo;
    private int semestre; 
    private ArrayList<Curso> cursos;
    private ArrayList<Reserva> reservas;

    public Estudiante(String codigo, int semestre, ArrayList<Curso> cursos, ArrayList<Reserva> reservas, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, int edad, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, edad, correo, telefono, esTemporalPassword, rol);
        this.codigo = codigo;
        this.semestre = semestre;
        this.cursos = cursos;
        this.reservas = reservas;
    }

    

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(ArrayList<Curso> cursos) {
        this.cursos = cursos;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }

   

    
    
}
