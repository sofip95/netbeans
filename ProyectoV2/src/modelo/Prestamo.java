package modelo;
public class Prestamo {
    private Horario horario;
    private Estudiante estudiante;
    private Laboratorio laboratorio;

    public Prestamo(Horario horario, Estudiante estudiante, Laboratorio laboratorio) {
        this.horario = horario;
        this.estudiante = estudiante;
        this.laboratorio = laboratorio;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }

    
    
}
