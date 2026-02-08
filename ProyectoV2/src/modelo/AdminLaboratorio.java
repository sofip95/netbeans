package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class AdminLaboratorio extends Administrativo{
    private String id;
    private ArrayList<Laboratorio> laboratorios;

    public AdminLaboratorio(String id, ArrayList<Laboratorio> laboratorios, String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, String correo, String telefono, boolean esTemporalPassword, String rol) {
        super(nombreUsuario, password, nombre, fechaNacimiento, correo, telefono, esTemporalPassword, rol);
        this.id = id;
        this.laboratorios = laboratorios;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ArrayList<Laboratorio> getLaboratorios() {
        return laboratorios;
    }

    public void setLaboratorios(ArrayList<Laboratorio> laboratorios) {
        this.laboratorios = laboratorios;
    }

   
    
}
