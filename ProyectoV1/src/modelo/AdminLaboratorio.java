package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class AdminLaboratorio extends Administrativo{
    
    private ArrayList<Laboratorio> laboratorios;

    public AdminLaboratorio(ArrayList<Laboratorio> laboratorios, String empleadoId, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, int edad, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(empleadoId, nombreUsuario, password, nombre, fechaNacimiento, edad, correo, telefono, esTemporalPassword, rol);
        this.laboratorios = laboratorios;
    }


    public ArrayList<Laboratorio> getLaboratorios() {
        return laboratorios;
    }

    public void setLaboratorios(ArrayList<Laboratorio> laboratorios) {
        this.laboratorios = laboratorios;
    }

   
    
}
