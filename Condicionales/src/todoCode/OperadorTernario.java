package todoCode;
import java.util.Scanner;
public class OperadorTernario {
  public static void main(String[] args){
     double promedio;
     String condicionF;
     
     Scanner teclado=new Scanner(System.in);
     
      System.out.println("Ingrese el promedio general del almuno:");
      promedio=teclado.nextDouble();
      
      condicionF=promedio>=3?"Aprobado":"Desaprobado";
      System.out.println("La condicion final del almundo es: "+condicionF);
      
      
  }
  
    
}
