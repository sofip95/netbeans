package modelo;

import java.time.LocalDate;

public class Administrativo extends Persona {
   private String empleadoId;

    public Administrativo(String empleadoId, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, int edad, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, edad, correo, telefono, esTemporalPassword, rol);
        this.empleadoId = empleadoId;
    }



    public String getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(String empleadoId) {
        this.empleadoId = empleadoId;
    }

 
   
}
