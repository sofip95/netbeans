package modelo;
public class Docente extends Persona{
    
    private String profesion;

    public Docente(String profesion, int id, String nombre, int edad) {
        super(id, nombre, edad);
        this.profesion = profesion;
    }
   
    public void darMensaje(){
        System.out.println("Mensaje desde docente");
    }
    
    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public String getProfesion() {
        return profesion;
    }
    
}
