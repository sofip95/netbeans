/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Usuario;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class ControladorLogin {
    
      private ListaEnlazada<Usuario> usuarios;

    public ControladorLogin() {
    this.usuarios = singleton.Singleton.getInstancia().getUsuarios();
    crearAdminGeneral();
    }
    
     private void crearAdminGeneral() {
        // Crear el AdminGeneral "quemado" en el código
       Usuario admin = new Usuario("1","1",1,"1","1","1","1");
        usuarios.add(admin);
        singleton.Singleton.getInstancia().escribirUsuarios();
    }
    
     public Usuario buscar(String id){
         for (int i = 0; i < usuarios.obtener().size(); i++) {
             if(usuarios.get(i).getId().equals(id)){
             return usuarios.get(i);
             }
         }
         return null;
     }
     
    public Usuario buscarUsuario(String id , String password){
        for (int i = 0; i < usuarios.obtener().size(); i++) {
            if(usuarios.get(i).getId().equals(id) && usuarios.get(i).getPassword().equals(password)){
            return usuarios.get(i);
            }
        }
        return null;
    }

    public ListaEnlazada<Usuario> getUsuarios() {
        return usuarios;
    }
      
    
}
