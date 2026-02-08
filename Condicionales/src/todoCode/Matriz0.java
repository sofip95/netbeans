package todoCode;

import java.util.Scanner;

public class Matriz0 {
    public static void main(String[] args) {
        
        int vuelos[][] = new int [6][3];
        
        Scanner teclado = new Scanner ( System.in);
        
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Ingrese la cantidad de asientos para el destino: "+i+" horario: "+j);
                vuelos[i][j]=teclado.nextInt();
            }
        }
        
    }
    
}
