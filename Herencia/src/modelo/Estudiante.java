package modelo;
public class Estudiante extends Persona{
    private String codigo;
    private int semestre;

    public Estudiante(String codigo, int semestre, int id, String nombre, int edad) {
        super(id, nombre, edad);
        this.codigo = codigo;
        this.semestre = semestre;
    }

    
    public void darMensaje(){
        System.out.println("Mensaje desde estudiante");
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
