package todoCode;

import java.util.Scanner;

public class Vectorej {

    public static void main(String[] args) {
       
        int vector [] =new int [15];
        int c=0;
        Scanner teclado = new Scanner(System.in);
        for (int i = 0; i < vector.length; i++) {
            System.out.println("Ingrese un numero:");
            vector[i]=teclado.nextInt();
            System.out.println("------------------------");
            if (vector[i]==3) {
                c++;
            }
        }
        if (c>=1) {
             System.out.println("El numero 3 se cargo "+c+" veces.");
        }
        else{
            System.out.println("El numero 3 no se cargo ninguna vez");
        }
       
    }
    
}
