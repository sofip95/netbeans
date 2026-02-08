package controlador;

import java.util.ArrayList;
import modelo.Mantenimiento;
import modelo.Vehiculo;

public class Controlador {
    
    public ArrayList<Vehiculo>listaVehiculos;
    public ArrayList<Mantenimiento> listaMantenimientos;
   

    public Controlador() {
    listaVehiculos=new ArrayList<>();
    listaMantenimientos = new ArrayList<>();
    
    }
    
    public ArrayList<Vehiculo> obtenerVehiculo(){
        return listaVehiculos;
    }
    public ArrayList<Mantenimiento>obtenerMantenimiento(){
        return listaMantenimientos;
    }
    
    public Vehiculo buscarVehiculo(String placa){
        for(Vehiculo vehiculo : listaVehiculos){
            if(vehiculo.getPlaca().equals(placa)){
                return vehiculo;
            }
        }
        return null;
    }
    public boolean agregarVehiculo(Vehiculo vehiculo){
        Vehiculo aux = buscarVehiculo(vehiculo.getPlaca());
        if(aux==null){
            listaVehiculos.add(vehiculo);
            return true;
        }
        return false;
    }
    
   public boolean eliminarVehiculo(String placa){
       for(Vehiculo vehiculo : listaVehiculos){
           if(vehiculo.getPlaca().equals(placa)){
               listaVehiculos.remove(vehiculo);
               return true;
           }
       }
       return false;
   }
   public boolean editarVehiculo(Vehiculo vehiculo){
       Vehiculo aux = buscarVehiculo(vehiculo.getPlaca());
       if(aux!=null){
           aux.setColor(vehiculo.getColor());
           aux.setCilindraje(vehiculo.getCilindraje());
           return true;
       }
       return false;
   }
   public boolean agregarMantenimiento(Mantenimiento mantenimiento){
       listaMantenimientos.add(mantenimiento);
       return true;
   }
    
}
