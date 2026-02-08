package todoCode;

import java.util.Scanner;

public class PruebaD4 {
public static void main(String[] args) {
        int dia;
        int mes;
        int año;
        String m="";
        Scanner teclado = new Scanner (System.in);
        System.out.println("Ingrese el dia de nacimiento: ");
        dia=teclado.nextInt();
        System.out.println("Ingrese el mes de nacimiento: ");
        mes=teclado.nextInt();
        System.out.println("Ingrese el año de nacimiento: ");
        año=teclado.nextInt();
        
        switch(mes){
            case 1 -> m="Enero";
            case 2 -> m="Febrero";
            case 3 -> m="Marzo";
            case 4 -> m="Abril";
            case 5 -> m="Mayo";
            case 6 -> m="Junio";
            case 7 -> m="Julio";
            case 8 -> m="Agosto";
            case 9 -> m="Septiembre";
            case 10 -> m="Octubre";
            case 11 -> m="Noviembre";
            case 12 -> m="Diciembre";
            default -> System.out.println("Mes incorrecto");
        }
        System.out.println("Su fecha de nacimiento es el: "+dia+"/"+m+"/"+año);
    }
    
}
