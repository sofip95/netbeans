package crud;

import controladores.ControladorEstudiante;
import modelo.Estudiante;

public class CRUD {
    public static void main(String[] args) {
        
        ControladorEstudiante controlador = new ControladorEstudiante();
        
        Estudiante estudianteUno=new Estudiante("Juan",21,111);
        Estudiante estudianteDos=new Estudiante("Juana",31,131);
        Estudiante estudianteTres=new Estudiante("Juano",41,121);
        
        boolean respUno = controlador.agregarEstudiante(estudianteUno);
        boolean respDos = controlador.agregarEstudiante(estudianteDos);
        boolean respTres = controlador.agregarEstudiante(estudianteTres);
          
            if(respUno){
                System.out.println("Estudiante uno almacenado");
            }else{
                System.out.println("Estudiante uno no almacenado");
            }
             if(respDos){
                System.out.println("Estudiante dos almacenado");
            }else{
                System.out.println("Estudiante dos no almacenado");
            }
              if(respTres){
                System.out.println("Estudiante tres almacenado");
            }else{
                System.out.println("Estudiante tres no almacenado" );
            }
        
            System.out.println("------------------------------------");
        
        Estudiante estUno=controlador.buscarEstudiante(111);
        
        if(estUno != null){
            
            System.out.println("El nombre del estudiante es: "+estUno.getNombre());
            
        }else{
            
            System.out.println("No se encontro al estudiante de codigo: "+estUno);
            
        }
        
    }
    
}
