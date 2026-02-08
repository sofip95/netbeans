package todoCode;

import java.util.Scanner;

public class Matrices {

    public static void main(String[] args) {
      // Declaración
      int matriz [][]= new int[3][3];
      //Asignación
      Scanner teclado = new Scanner (System.in);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Ingrese el valor de la posicion "+i+" en "+j);
                matriz[i][j]=teclado.nextInt();
                System.out.println("--------------------");
            }
        }
        
        //Recorrido
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("El valor de la posicion i: "+i+" j: "+j);
                System.out.println("Tiene un valor de: "+matriz[i][j]);
                System.out.println("--------------------");
            }
        }
    }
    
}
