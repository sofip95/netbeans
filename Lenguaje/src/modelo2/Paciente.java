package modelo2;
public class Paciente {
    
    private int id;
    private String nombre;
    private int telefono;
    private int añoNacimiento;
    private String direccion;
    private int estrato;

    public Paciente(int id, String nombre, int telefono, int añoNacimiento, String direccion, int estrato) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.añoNacimiento= añoNacimiento;
        this.direccion = direccion;
        this.estrato = estrato;
    }
    public int getEdad(){
        return 2024-añoNacimiento;
    }
    public String getNombre(){
        return nombre;
    }
    public int getEstrato(){
        return estrato;
    }
    
}
