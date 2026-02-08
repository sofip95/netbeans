package controladores;

import excepciones.ExcepcionContraseñaNoIgual;
import excepciones.ExcepcionPasswordIncorrecta;
import excepciones.ExcepcionPasswordTemporal;
import excepciones.ExcepcionUsuarioNoEncontrado;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import modelo.Administrativo;
import modelo.Persona;
import singleton.Singleton;

public class ControladorLogin {
        ArrayList<Persona> listaPersonas;
    private Administrativo admin;
    
    public ControladorLogin() {
        this.listaPersonas = Singleton.getInstancia().getPersonas();
        crearAdminGeneral();
    }


    private void crearAdminGeneral() {
        // Crear el AdminGeneral "quemado" en el código
        String nombreAdmin = "Admin General";
        String usernameAdmin = "admin";
        String passwordAdmin = "admin123";
        String fechaComoTexto = "2024-01-01";
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fecha = null;
        try {
            fecha = LocalDate.parse(fechaComoTexto, formatoFecha); // Parsear la cadena a un objeto LocalDate
        } catch (Exception e) {
            System.err.println(e.getMessage());
        
    }
        admin = new Administrativo("1", "1", "1", "1", fecha, 1, "1", "1",false, "1");
        listaPersonas.add(admin);
    }
    public Persona buscarPersona(String username){
        for(Persona persona : listaPersonas){
            if(persona.getNombreUsuario().equals(username)){
                return persona;
            }
        }
        return null;
    }

    public Persona iniciarSesion(String username, String password) {
        
        Persona aux = buscarPersona(username);

            if (aux == null) {
            throw new ExcepcionUsuarioNoEncontrado("El usuario no existe.");
            }

            if (!aux.getPassword().equals(password)) {
            throw new ExcepcionPasswordIncorrecta("La contraseña es incorrecta.");
            }

            if (aux.isEsTemporalPassword()) {
            throw new ExcepcionPasswordTemporal("La contraseña es temporal. Debe cambiarla.");
            }
            return aux;
    }
    public void cambiarPassword(Persona persona, String nuevaPassword) throws ExcepcionContraseñaNoIgual{
        if(nuevaPassword.equals(persona.getPassword())){
            throw new ExcepcionContraseñaNoIgual(persona.getPassword(),nuevaPassword);
        }
        persona.setPassword(nuevaPassword);
        persona.setEsTemporalPassword(false);
        
        int indice = listaPersonas.indexOf(persona);
        if(indice != -1){
            listaPersonas.set(indice, persona);
        }
    }
       

}
