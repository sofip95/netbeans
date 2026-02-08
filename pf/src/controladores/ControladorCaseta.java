/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Caseta;

/**
 *
 * @author sofia
 */
public class ControladorCaseta {
      private Caseta[][] casetas;

    public ControladorCaseta() {
        this.casetas = singleton.Singleton.getInstancia().getCasetas();
    }

   public Caseta entregarCaseta(int fila, int col){
   return singleton.Singleton.getInstancia().entregarCaseta(fila, col);
   }
   

    
   
    
   
}
