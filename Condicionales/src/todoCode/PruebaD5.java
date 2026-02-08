package todoCode;

import java.util.Scanner;

public class PruebaD5 {
public static void main(String[] args) {
        //Atributos: Nombre, edad, dirección, carrera
        String nombre;
        int edad;
        String direccion;
        String carrera;
        Scanner teclado=new Scanner (System.in);
        System.out.println("Ingrese su nombre: ");
        nombre=teclado.next();
        System.out.println("Ingrese su  edad: ");
        edad=teclado.nextInt();
        System.out.println("Ingrese su direccion: ");
        direccion=teclado.next();
        System.out.println("Ingrese su carrera: ");
        carrera=teclado.next();
        System.out.println("Su nombre es: "+nombre+" con "+edad+" años, su direccion es: "+direccion+" de la carrera: "+carrera);
    }
    
}
