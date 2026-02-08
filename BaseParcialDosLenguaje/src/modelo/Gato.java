package modelo;
public class Gato extends Mascota{
    private String contacto;

    public Gato(String contacto, String codigo, int edad, String nombre) {
        super(codigo, edad, nombre);
        this.contacto = contacto;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }
    
}
