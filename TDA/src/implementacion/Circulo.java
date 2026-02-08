/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementacion;

import definicion.IFiguraGeometrica;

/**
 *
 * @author sofia
 */
public class Circulo implements IFiguraGeometrica {

    public Circulo() {
    }

    @Override
    public void dibujar() {
        System.out.println("Se dibuja un circulo");
    }
     
}
