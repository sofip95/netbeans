
package todoCode;

import java.util.Scanner;

public class Condicion2 {
   
    public static void main(String[] args) {
       int numero;
         System.out.println("Ingrese el numero entero que desea dividir:");
         Scanner teclado = new Scanner (System.in);
         numero = teclado.nextInt();
         if(numero%2==0){
        int contador = contadorDivisiones(numero);
        System.out.println("El numero " + numero + " puede ser dividido " + contador + " veces.");
         }
         else{
             System.out.println("El número ingresado no es entero");
         }
    }

    public static int contadorDivisiones(int numero) {
        int contador = 0;
        while (numero > 0) {
            if (numero % 2 == 0) {
                contador++;
                numero/= 2;
            } else {
                break;
            }
        }
        return contador;
    }
    
}
