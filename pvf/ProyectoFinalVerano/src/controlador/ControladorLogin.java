/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelado.Persona;
import modelado.Usuario;
import singleton.Singleton;

/**
 *
 * @author Victus
 */
public class ControladorLogin {
      ArrayList<Persona> listaPersonas;

    public ControladorLogin() {
        this.listaPersonas = Singleton.getINSTANCIA().getPersonas();
        crearAdmin();
    }

    private void crearAdmin() {
       Persona admin = new Usuario("a", "Admin", "a", "a", 1, 1);
        listaPersonas.add(admin);
        singleton.Singleton.getINSTANCIA().escribirPersona();
    }
    

    public Usuario buscarPersona(String id , String contraseña){
        for(Persona persona : listaPersonas){
            if(persona instanceof Usuario aux){
              if(aux.getId().equals(id)&&aux.getContraseña().equals(contraseña)){
                return aux;
            }
              }
        }
        return null;
    }
}