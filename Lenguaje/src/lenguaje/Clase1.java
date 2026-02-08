package lenguaje;

import modelo.Curso;
import modelo.Estudiante;

public class Clase1 {
 public static void main(String[] args) {
       
        int id=123;
        String nombre= "Lenguaje";
        double notaUno= 1.0;
        double notaDos=3.0;
        double notaTres=4.0;
        
        //Constructores
        Curso cursoLen=new Curso(id,nombre,notaUno,notaDos,notaTres);
        Estudiante estudianteLen = new Estudiante(321,"Sofia",cursoLen);
        
        Curso cursoMate=new Curso(111,"Mate",1,2,1);
        Estudiante estudianteMate=new Estudiante(333,"Andres",cursoMate);
        
        System.out.println(" Nota final Lenguaje: "+estudianteLen.getNotaFinal());
        System.out.println("Nota Final Matemáticas: "+estudianteMate.getNotaFinal());
           estudianteMate.setNotaFinal(7);
        System.out.println("Nota Final Matemáticas: "+estudianteMate.getNotaFinal());   
    }
    
}
