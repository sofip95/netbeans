package logica;
public class Duenio {
     private int id_Duenio;
     private String nombre;
     private String celDuenio;

    public Duenio(int id_Duenio, String nombre, String celDuenio) {
        this.id_Duenio = id_Duenio;
        this.nombre = nombre;
        this.celDuenio = celDuenio;
    }

    public int getId_Duenio() {
        return id_Duenio;
    }

    public void setId_Duenio(int id_Duenio) {
        this.id_Duenio = id_Duenio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelDuenio() {
        return celDuenio;
    }

    public void setCelDuenio(String celDuenio) {
        this.celDuenio = celDuenio;
    }
     
     
    
}
