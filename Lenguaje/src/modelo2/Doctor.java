package modelo2;
public class Doctor {
    
    private int id;
    private String nombre;
    private int telefono;
    private String titulos;

    public Doctor(int id, String nombre, int telefono, String titulos) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.titulos = titulos;
    }
    
    public String getNombre(){
        return nombre;
    }
    
}
