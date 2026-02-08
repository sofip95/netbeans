package controlador;

import java.util.ArrayList;
import modelo.Carro;
import modelo.Moto;

public class ControladorVentana{
  
  private ArrayList<Carro> listaCarros;
  private ArrayList<Moto> listaMotos;

    public ControladorVentana() {
        listaCarros = new ArrayList<>();
        listaMotos = new ArrayList<>();
    }
  
    public ArrayList<Carro> obtenerCarro(){
        return listaCarros;
    }
    
    public ArrayList<Moto> obtenerMoto(){
        return listaMotos;
    }
    
   public Carro buscarCarro(String placa){
       for(Carro carro : listaCarros){
           if(carro.getPlaca().equals(placa)){
               return carro;
           }
       }
       return null;
   }
   public boolean agregarCarro(Carro carro){
       Carro aux = buscarCarro(carro.getPlaca());
       if(aux==null&&listaCarros.size()<=10&&listaMotos.isEmpty()){
           listaCarros.add(carro);
           return true;
       }
       return false;
   }
   
   public boolean eliminarCarro(String placa){
       for(Carro carro : listaCarros){
           if(carro.getPlaca().equals(placa)){
               listaCarros.remove(carro);
               return true;
           }
       }
       return false;
   }
   
   public boolean editarCarro(Carro carro){
       Carro aux = buscarCarro(carro.getPlaca());
       if(aux!=null){
           aux.setModelo(carro.getModelo());
           aux.setPuerta(carro.getPuerta());
           return true;
       }
       return false;
   }
   
   public Moto buscarMoto(String placa){
       for(Moto moto : listaMotos){
           if(moto.getPlaca().equals(placa)){
               return moto;
           }
       }
       return null;
   }
   
   public boolean agregarMoto(Moto moto){
       Moto aux = buscarMoto(moto.getPlaca());
       if(aux==null&&listaMotos.size()<=10&&listaCarros.isEmpty()){
           listaMotos.add(moto);
           return true;
       }
       return false;
   }
   public boolean eliminarMoto(String placa){
       for(Moto moto : listaMotos){
           if(moto.getPlaca().equals(placa)){
               listaMotos.remove(moto);
               return true;
           }
       }
       return false;
   }
   public boolean editarMoto(Moto moto){
       Moto aux = buscarMoto(moto.getPlaca());
       if(aux!=null){
           aux.setModelo(moto.getModelo());
           aux.setCasco(moto.getCasco());
           return true;
       }
       return false;
   }
   
}
