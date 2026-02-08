/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrices;

/**
 *
 * @author sofia
 */
public class Matrices {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       String [][]matriz ={
        {"a8d4", "6gj1", "smk02"},
        {"djs82", "3nsj3", "jsk33"}
        };
       
        System.out.println(validarR(matriz));
    }
    public static String[] mult(String matriz[][]){
        if (validarR(matriz)) {
            for (int i = 0; i < matriz.length; i++) {
                String palabra;
                int valor;
                int a = 0;
                for (int j = 0; j < matriz[i].length; j++) {
                   palabra = matriz[i][j];
                   valor = palabra.length();
                    for (int k = 0; k < valor; k++) {
                        char v = palabra.charAt(k);
                        if(Character.isDigit(v)){
                        a*= v;
                        }
                    }
                }
            }
        }
        return null;
    }
    public static boolean validarR(String matriz[][]){
        
       if(matriz!=null&&matriz.length>0&&matriz[0]!=null){
           
           int columnas = matriz[0].length;
           for (int i = 0; i < matriz.length; i++) {
               if(matriz[i].length!=columnas){
                  return false;
               }
           }
           return true;
           
       }
       
       return false;
    }
    
    
    
}
