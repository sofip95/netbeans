/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import Excepciones.ExceptionNoEncontrado;
import Excepciones.ExceptionRepetido;
import modelo.Bus;
import modelo.Empresa;

/**
 *
 * @author sofia
 */
public class ControladorBuses {

    private ControladorEmpresa controlador;

    public ControladorBuses() {
    controlador = new ControladorEmpresa();
    }
   
    
    
    
    public Empresa buscarEmpresa(String placa){
    if(controlador.buscarPorPlaca(placa)!=null){
        return controlador.buscarPorPlaca(placa);
    }else{
        return null;
    }
    }

    
    public void addBus(Bus bus,String empresa)throws ExceptionRepetido{
       Empresa aux = controlador.buscarEmpresa(empresa);
        if(controlador.buscarBuss(bus.getPlaca())==null&&aux!=null){
        aux.addBus(bus);
        }else{
        throw new ExceptionRepetido();
        }
    }
    
   
    
    
    public void eliminar(String placa, Empresa empresa)throws ExceptionNoEncontrado{
      
       if (controlador.buscarBuss(placa)!=null){
       empresa.eliminar(placa);
      }else{
      throw new ExceptionNoEncontrado();
      }
    
    }
    
    
    
}
