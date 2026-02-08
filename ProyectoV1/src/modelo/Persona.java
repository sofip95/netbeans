package modelo;

import java.io.Serializable;
import excepciones.ExcepcionPasswordNoTemporal;
import java.time.LocalDate;

public class Persona implements Serializable{
    
    protected String nombreUsuario;
    protected String password;
    protected String nombre;
    protected LocalDate fechaNacimiento;
    protected int edad;
    protected String correo;
    protected String telefono;
    private boolean esTemporalPassword;
    private String rol;

    public Persona(String nombreUsuario, String password, String nombre, LocalDate fechaNacimiento, int edad, String correo, String telefono, boolean esTemporalPassword, String rol) {
        this.nombreUsuario = nombreUsuario;
        this.password = password;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.edad = edad;
        this.correo = correo;
        this.telefono = telefono;
        this.esTemporalPassword = esTemporalPassword;
        this.rol = rol;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isEsTemporalPassword() {
        return esTemporalPassword;
    }

    public void setEsTemporalPassword(boolean esTemporalPassword) {
        this.esTemporalPassword = esTemporalPassword;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
  public void cambiarPassword(String nuevaPassword) {
        if (esTemporalPassword) {
            password = nuevaPassword;
            esTemporalPassword = false;
        } else {
            throw new ExcepcionPasswordNoTemporal("La contraseña actual no es temporal.");
        }
    }

  

    
}