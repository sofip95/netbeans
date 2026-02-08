/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionRepetido;
import modelo.AdminFlota;
import modelo.Caseta;
import modelo.Empresa;
import modelo.Usuario;

/**
 *
 * @author sofia
 */
public class ControladorGestionCaseta {
    ControladorCaseta controlador;
    ControladorEmpresa controladorE;
    ControladorUsuario controladorU;
    Caseta caseta;
    Caseta[][] lista;

    public ControladorGestionCaseta(Caseta caseta) {
         lista = singleton.Singleton.getInstancia().getCasetas();
        controlador = new ControladorCaseta();
        controladorU = new ControladorUsuario();
        controladorE = new ControladorEmpresa();
         this.caseta = caseta;
        
       
    }

    public void add( Caseta aux,Empresa empresa){
         for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista[i].length; j++) {
            if(lista[i][j].equals(aux)){
                    lista[i][j].asignar(empresa);
                    singleton.Singleton.getInstancia().escribirCasetas();
                } 
            }
        }
    }
    
    public void eliminar(){
        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista[i].length; j++) {
            if(lista[i][j].equals(caseta)){
            lista[i][j].getEmpresa().getFlota().clear();
        Usuario usuario = lista[i][j].getEmpresa().getAdministrador();
        controladorE.eliminarEmpresa(lista[i][j].getEmpresa().getNit());
        singleton.Singleton.getInstancia().escribirEmpresas();
        controladorU.eliminarUsuario(usuario.getId());
        singleton.Singleton.getInstancia().escribirUsuarios();
            lista[i][j].limpiar();
            singleton.Singleton.getInstancia().escribirUsuarios();
            }
            }

        }
    }
    
    public boolean isDisponible(){
    return caseta.isDisponible();
    }
    
    
    
}
