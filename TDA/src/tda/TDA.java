/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tda;

import definicion.IFiguraGeometrica;
import implementacion.Circulo;
import implementacion.Triangulo;

/**
 *
 * @author sofia
 */
public class TDA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        IFiguraGeometrica triangulo = new Triangulo();
        IFiguraGeometrica circulo = new Circulo();
        System.out.println("-----------Triangulo---------");
        triangulo.dibujar();
        System.out.println("-----------Circulo-----------");
        circulo.dibujar();
        
    }
    
}
