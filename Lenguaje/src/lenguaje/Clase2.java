package lenguaje;

import modelo2.Cita;
import modelo2.Doctor;
import modelo2.HistorialMedico;
import modelo2.Paciente;

public class Clase2 {
    public static void main(String[] args) {
        
        //Constructores
        Paciente pacienteUno=new Paciente(1, "Sofia", 323, 17, "Circasia", 7);
        Doctor doctorUno= new Doctor(1, "Juanito", 333, "nose");
        HistorialMedico historialMedicoUno= new HistorialMedico(1, "Cáncer", "Nada", "Yaper", "si");
        Cita citaUno= new Cita(1, "222", 1, doctorUno, "n", pacienteUno);
        System.out.println("El costo de la cita es "+citaUno.calcularCosto());
        System.out.println("La edad del paciente es: "+pacienteUno.getEdad());
    }
    
}
