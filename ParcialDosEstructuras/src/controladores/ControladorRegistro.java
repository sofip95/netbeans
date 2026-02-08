/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Locker;
import modelo.Persona;

/**
 *
 * @author sofia
 */
public class ControladorRegistro {
    
    private Locker locker;
    private ControladorPrincipal controlador;

    public ControladorRegistro(Locker locker,ControladorPrincipal controlador) {
        this.locker = locker;
        this.controlador = controlador;
    }
    
   public void guardarPersona(Persona persona, String password) throws RuntimeException{
       if(controlador.personaRegistradaEnOtroCasillero(persona.getId())==null){
        locker.asignar(persona, password);
       }else{
       throw new RuntimeException("La persona ya tiene otro locker");
       }
   }
    
}
