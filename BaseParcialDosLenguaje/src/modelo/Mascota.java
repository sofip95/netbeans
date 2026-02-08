package modelo;
public class Mascota {
  protected String codigo;
  protected int edad; 
  protected String nombre;

    public Mascota(String codigo, int edad, String nombre) {
        this.codigo = codigo;
        this.edad = edad;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return codigo+" "+nombre;
      }
    
}