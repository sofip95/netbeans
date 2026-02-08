/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrices;
public class Ej2 {

    public static void main(String[] args) {
        // TODO code application logic here
         int [][]matriz ={
        {1, 1, 1},
        {4, 5, 6},
        {1, 1, 1}
        };
       
        System.out.println(sumarI(matriz));
    }
    public static int sumarI(int matriz[][]){
        if(matriz!=null&&matriz.length>0&&matriz[0]!=null){
        int acumulador = 0;
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    if(i%2==0){
                    acumulador+=matriz[i][j];
                    }
                }
            }return acumulador;
        }return 0;
    } 
    
}
