package modelo;
public class Curso {
    
    private String codigo;
    private String nombre;
    private int cantidadCreditos;
    private Docente docente;

    public Curso(String codigo, String nombre, int cantidadCreditos,Docente docente) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidadCreditos = cantidadCreditos;
        this.docente = docente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidadCreditos() {
        return cantidadCreditos;
    }

    public void setCantidadCreditos(int cantidadCreditos) {
        this.cantidadCreditos = cantidadCreditos;
    }

    
    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    public Docente getDocente() {
        return docente;
    }

   
    
    
    
    
    
}
