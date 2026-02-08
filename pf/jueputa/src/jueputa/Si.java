/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jueputa;


/**
 *
 * @author sofia
 */
public class Si {
    
    
    public int[][] practicaJa(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(i>=j){
                   matriz[i][j] = 1;
                }else {
                    matriz[i][j] = 0;
                }
                
                
            }
           
        }
        return matriz;
        
    }
}
