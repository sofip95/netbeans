/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Casilla;

/**
 *
 * @author briantafur
 */
public class ControladorPrincipal {
 
    private Casilla[][] casillas;

    public ControladorPrincipal() {
        casillas = new Casilla[3][4];
        initCasillas();
    }
    
    private void initCasillas(){
        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[i].length; j++) {
                casillas[i][j] = new Casilla();
            }
        }
    }
    
    public Casilla entregarCasilla(int fila, int columna){
        return casillas[fila][columna];
    }
    
    
    
}
