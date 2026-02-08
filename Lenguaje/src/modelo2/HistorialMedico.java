package modelo2;
public class HistorialMedico {
    
    private int id;
    private String diagnostico;
    private String tratamiento;
    private String cuidados;
    private String incapacidad;

    public HistorialMedico(int id, String diagnostico, String tratamiento, String cuidados, String incapacidad) {
        this.id = id;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.cuidados = cuidados;
        this.incapacidad = incapacidad;
    }
    
    public int getId(){
        return id;
    }
    
}
