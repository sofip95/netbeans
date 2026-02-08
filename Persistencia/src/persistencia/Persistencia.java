package persistencia;
import controladores.ControladorDos;
import controladores.ControladorUno;
import modelo.Persona;

public class Persistencia {

    public static void main(String[] args) {
        
        ControladorUno controlador = new ControladorUno();
        Persona persona = new Persona("Brandon",5);
        Persona personaDos = new Persona("Juan Manuel",4);
        controlador.agregar(persona);
       controlador.agregar(personaDos);

           ControladorDos controladorDos = new ControladorDos();
           controladorDos.recorrer();
           
    }
    
}
