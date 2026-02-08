
package todoCode;

import java.util.Scanner;

public class PruebaD2 {

    public static void main(String[] args) {
        int n;
        int c = 0;
        int r = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        n=teclado.nextInt();
        r=n;
        while (n>0){
            if (n%2==0) {
            c++;
            n=n/2;
            }
            else{
                break;
            }
        }
        System.out.println("La cantidad de veces que el numero "+r+" se puede dividir a la mitad es: "+c);
    }
    
}
