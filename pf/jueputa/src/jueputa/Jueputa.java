/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jueputa;

import java.util.ArrayList;

/**
 *
 * @author sofia
 */
public class Jueputa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] matriz = new int[3][3];
        Si si = new Si();
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                        ejercicio(matriz);
                        System.out.println(matriz[i][j]);

            }
            System.out.println("");
        }
        
        
    }
    
    public static int [][] ejercicio (int matriz [][]){
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i >= j) {
                    matriz[i][j]=1;
                }else{
                    matriz[i][j] = 0;
                }
            }
        }
        return matriz;
    }
    
    
}
