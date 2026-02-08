/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionRepetido;
import modelo.AdminFlota;
import modelo.Bus;
import modelo.Empresa;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class ControladorEmpresa {
    private ListaEnlazada<Empresa> empresas;

    public ControladorEmpresa() {
    empresas = singleton.Singleton.getInstancia().getEmpresas();
    }

    public ListaEnlazada<Empresa> getEmpresas() {
        return empresas;
    }
    
    
    public Bus buscarBuss(String placa){
        for (int i = 0; i < empresas.size(); i++) {
            if (empresas.get(i).buscarBus(placa)!=null) {
                return empresas.get(i).buscarBus(placa);
            }
            
        }
        return null;
    }
      public Empresa buscarPorAdmin(String id){
        for (int i = 0; i < empresas.size(); i++) {
            for (int j = 0; j < empresas.size(); j++) {
                if(empresas.get(i).getAdministrador().getId().equals(id)){
                return empresas.get(i);
                }
            }
        }
        return null;
    }
    
    public Empresa buscarPorPlaca(String placa){
        for (int i = 0; i < empresas.size(); i++) {
            for (int j = 0; j < empresas.get(i).getFlota().size(); j++) {
                if(empresas.get(i).getFlota().get(j).getPlaca().equals(placa)){
                return empresas.get(i);
                }
            }
        }
        return null;
    }
    
    public Empresa buscarEmpresa(String nit){
        for (int i = 0; i < empresas.size(); i++) {
            if(empresas.get(i).getNit().equals(nit)){
            return empresas.get(i);
            }
        }
        return null;
    }
            
    public void addEmpresa(Empresa empresa)throws ExceptionRepetido{
        if(buscarEmpresa(empresa.getNit())==null){
        empresas.add(empresa);
        singleton.Singleton.getInstancia().escribirEmpresas();
        }else{
            throw new ExceptionRepetido();
        }
    }
    
    
    public void eliminarEmpresa(String nit){
        for (int i = 0; i < empresas.size(); i++) {
            if(empresas.get(i).getNit().equals(nit)){
            empresas.remove(i);
            singleton.Singleton.getInstancia().escribirEmpresas();
            }
        }
    }
    
    
            
}
