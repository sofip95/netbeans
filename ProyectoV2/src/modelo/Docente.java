package modelo;

import java.time.LocalDate;

public class Docente extends Persona{
   
    private String empleadoId;

    public Docente(String empleadoId, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, correo, telefono, esTemporalPassword, rol);
        this.empleadoId = empleadoId;
    }



    public String getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(String empleadoId) {
        this.empleadoId = empleadoId;
    }

    @Override
    public String toString() {
        return empleadoId+" "+nombre; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }


    
    
}
