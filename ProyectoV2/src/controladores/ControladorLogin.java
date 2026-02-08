package controladores;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import modelo.Persona;
import singleton.Singleton;

public class ControladorLogin {
      ArrayList<Persona> listaPersonas;
  
    
    public ControladorLogin() {
        this.listaPersonas = Singleton.getInstancia().getPersonas();
        crearAdminGeneral();
    }
    
    private void crearAdminGeneral() {
        // Crear el AdminGeneral "quemado" en el código
        String fechaComoTexto = "2024-01-01";
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fecha = null;
        try {
            fecha = LocalDate.parse(fechaComoTexto, formatoFecha); 
        } catch (Exception e) {
            System.err.println(e.getMessage());
        
    }
       Persona admin = new Persona("1", "1", "1", fecha, "1", "1", false,"1");
        listaPersonas.add(admin);
        singleton.Singleton.getInstancia().escribirPersonas();
    }
    
    public Persona buscarPersona(String nombreUsuario , String password){
        for(Persona persona : listaPersonas){
            if(persona.getNombreUsuario().equals(nombreUsuario)&&persona.getPassword().equals(password)){
                return persona;
            }
        }
        return null;
    }
    
}
