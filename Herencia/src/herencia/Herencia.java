package herencia;

import controlador.Controlador;
import java.util.ArrayList;
import modelo.Docente;
import modelo.Estudiante;
import modelo.Persona;

public class Herencia {
    public static void main(String[] args) {
        
        Persona persona = new Persona(123,"Sofia",19);
        Persona docente = new Docente("Ing",321,"Nombre",30);
        Persona estudiante = new Estudiante("s",1, 2, "S", 2);
           persona.darMensaje();
           docente.darMensaje();
           estudiante.darMensaje();
        
//       Controlador controlador = new Controlador();
//       controlador.agregarPersona(persona);
//       controlador.agregarPersona(docente);
//       controlador.agregarPersona(estudiante);
//       
//        for (int i = 0; i < controlador.getPersonas().size(); i++) {
//            System.out.println(controlador.getPersonas().get(i).getNombre());
//        }
//        System.out.println("------------------");
//        Persona resultado = controlador.buscarPersona(321);
//        System.out.println(resultado.getNombre());
// 
        ArrayList<Persona> lista = new ArrayList<>();
        lista.add(persona);
        lista.add(docente);
        lista.add(estudiante);
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i).getNombre());
            if(lista.get(i) instanceof Docente){
                Docente doc = (Docente) lista.get(i);
                System.out.println(doc.getProfesion());
            }
        }
        
    }
    
}
