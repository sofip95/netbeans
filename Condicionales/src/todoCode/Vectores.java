
package todoCode;

import java.util.Scanner;

public class Vectores {

    public static void main(String[] args) {
        //Declaración
        int vector [] = new int [4];
        
        //Asignación (manual)
        Scanner teclado = new Scanner (System.in);
        for (int i = 0; i < vector.length; i++) {
            System.out.println("Ingrese el valor para el indice "+i);
            vector[i] = teclado.nextInt();
            System.out.println("--------------------");
        }
        
        //Recorrido
        for (int i = 0; i < vector.length; i++) {
            System.out.println("El indice "+i);
            System.out.println("Tiene un valor guardado de "+vector[i]); 
            System.out.println("-------------------------------");
        }
    }
    
}
