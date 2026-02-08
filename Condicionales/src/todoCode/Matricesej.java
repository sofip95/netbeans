package todoCode;

import java.util.Scanner;

public class Matricesej {

    public static void main(String[] args) {
        
        Double matriz[][]=new Double [4][4];
        Double suma = 0.0;
        Scanner teclado = new Scanner (System.in);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j <3 ; j++) {
                    System.out.println("Ingrese el alumno n "+i);
                    matriz[i][j]= teclado.nextDouble(); 
                    System.out.println("----------------");
                    suma=suma+matriz[i][j]; 
             }
            matriz[i][3]= suma/3;
            suma=0.0;
        }
        for (int i = 0; i < 4; i++) {
            System.out.println("Las notas del alumno n "+i+" son: ");
            for (int j = 0; j < 3; j++) {
                System.out.println("Nota n "+j +" "+ matriz[i][j]);
            }
            System.out.println("El promedio de las notas es: "+matriz[i][3]);
        }
        
    }
    
}
