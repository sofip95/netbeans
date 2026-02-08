package modelo;
public class Perro extends Mascota{
    private String vacunas;

    public Perro(String vacunas, String codigo, int edad, String nombre) {
        super(codigo, edad, nombre);
        this.vacunas = vacunas;
    }

    public String getVacunas() {
        return vacunas;
    }

    public void setVacunas(String vacunas) {
        this.vacunas = vacunas;
    }
    
}
