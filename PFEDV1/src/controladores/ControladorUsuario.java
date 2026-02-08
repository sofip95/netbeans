/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionUsuarioExistente;
import modelo.Usuario;
/**
 *
 * @author sofia
 */
public class ControladorUsuario {
    ControladorLogin controlador;

    public ControladorUsuario() {
    controlador = new  ControladorLogin();
    
    }

    public ControladorLogin getControlador() {
        return controlador;
    }

    public void setControlador(ControladorLogin controlador) {
        this.controlador = controlador;
    }
    
    public Usuario buscarUsuario(String id){
        return controlador.buscar(id);
    }
    
    public void addUsuario(Usuario usuario)throws ExceptionUsuarioExistente {
        if(buscarUsuario(usuario.getId())==null){
        controlador.getUsuarios().add(usuario);
        singleton.Singleton.getInstancia().escribirUsuarios();
        }else{
        throw new ExceptionUsuarioExistente();
        }
    }
    
    public void editarUsuario(Usuario usuario)throws ExceptionNoEncontrado{
        Usuario aux = buscarUsuario(usuario.getId());
        if(aux!=null){
        aux.setEdad(usuario.getEdad());
        aux.setNombre(usuario.getNombre());
        aux.setPassword(usuario.getPassword());
        singleton.Singleton.getInstancia().escribirUsuarios();
        }else{
        throw new ExceptionNoEncontrado();
        }
    }
    
    public void eliminarUsuario(String id){
        for (int i = 0; i < controlador.getUsuarios().size(); i++) {
            if(controlador.getUsuarios().get(i).getId().equals(id)){
            controlador.getUsuarios().remove(i);
            singleton.Singleton.getInstancia().escribirUsuarios();
            }
        }
    }
    
}
