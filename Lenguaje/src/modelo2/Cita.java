package modelo2;
public class Cita {
    
    private int id;
    private String fecha;
    private int hora;
    private Doctor doctor;
    private String motivo;
    private Paciente paciente;

    public Cita(int id, String fecha, int hora, Doctor doctor, String motivo, Paciente paciente) {
        this.id = id;
        this.fecha = fecha;
        this.hora = hora;
        this.doctor = doctor;
        this.motivo = motivo;
        this.paciente = paciente;
    }
    
    public int calcularCosto(){
        int validar= paciente.getEstrato();
        int costoFinal;
        costoFinal = switch (validar) {
            case 1 -> 12000;
            case 2 -> 15000;
            case 3 -> 17000;
            case 4 -> 20000;
            case 5 -> 23000;
            default -> -1;
        };
        return costoFinal;
    }
    
}
