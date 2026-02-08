package todoCode;

import java.util.Scanner;

public class PruebaD3 {
public static void main(String[] args) {
 
    Scanner teclado = new Scanner(System.in);
    int [] a=new int[5];
    System.out.println("Ingrese los numeros del array: ");
    
    for (int i = 0; i < 5; i++) {
        
    
        System.out.println("Numero "+(i+1)+": ");
        a[i]= teclado.nextInt();
    }
     double b = calcularPromedio(a);
     int[] numerosFiltrados= filtrarNumeros(a,b);
     
     System.out.println("\nNumeros mayores al promedio y pares: ");
     
     for(int numero:numerosFiltrados){
         System.out.println(numero);
     }
}
     public static float calcularPromedio(int[] array){
         int sum=0;
         for(int numero:array){
             sum+=numero;
         }
         return(float) sum/array.length;
     }
     public static int[] filtrarNumeros(int[] array, double b){
         int count=0;
         for(int a : array){
             if(a>b&&a%2==0){
                 count++;
             }
         }
         int[] numerosFiltrados=new int [count];
         int index=0;
         
         for(int a : array){
             if(a>b&&a%2==0){
                 numerosFiltrados[index++]= a;
             }
         }
         return numerosFiltrados;
}   

    
}
