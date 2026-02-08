package modelo;

import java.time.LocalDate;

public class Estudiante extends Persona{
    
    private String codigo;
    private int semestre; 

    public Estudiante(String codigo, int semestre, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, correo, telefono, esTemporalPassword, rol);
        this.codigo = codigo;
        this.semestre = semestre;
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
   

    
    
}
