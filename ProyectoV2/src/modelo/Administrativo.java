package modelo;

import java.time.LocalDate;

public class Administrativo extends Persona {
  

    public Administrativo( String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento,  String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, correo, telefono, esTemporalPassword, rol);
    }

   
}
