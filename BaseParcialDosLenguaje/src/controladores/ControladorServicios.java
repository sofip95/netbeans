package controladores;

import java.util.ArrayList;
import modelo.ServicioBaño;

public class ControladorServicios {
   private ArrayList<ServicioBaño> listaServicios;

    public ControladorServicios() {
        listaServicios  = new ArrayList<>();
    }
    public ArrayList<ServicioBaño> obtenerServicios(){
        return listaServicios;
    }
   
    public boolean agregarServicio(ServicioBaño servicio){
    
        listaServicios.add(servicio);
        return true;
        
    }
    
   
   
}
