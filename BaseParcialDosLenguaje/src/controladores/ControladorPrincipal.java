package controladores;

import java.util.ArrayList;
import modelo.Mascota;

public class ControladorPrincipal {
    private ArrayList<Mascota> listaMascotas;

    public ControladorPrincipal() {
    listaMascotas = new ArrayList<>();
    }
    public ArrayList<Mascota> obtenerMascota(){
        return listaMascotas;
    }
    public Mascota buscarMascota(String codigo){
        for(Mascota mascota : listaMascotas){
            if(mascota.getCodigo().equals(codigo)){
                return mascota;
            }
        }
        return null;
    }
    public boolean agregarMascota(Mascota mascota){
        Mascota aux = buscarMascota(mascota.getCodigo());
        if(aux==null){
            listaMascotas.add(mascota);
            return true;
        }
        return false;
    }
    public boolean eliminarMascota ( String codigo){
        for(Mascota mascota : listaMascotas){
            if(mascota.getCodigo().equals(codigo)){
                listaMascotas.remove(mascota);
                return true;
            }
        }
        return false;
    }
    public boolean editarMascota(Mascota mascota){
        Mascota aux = buscarMascota(mascota.getCodigo());
        if(aux!=null){
            aux.setEdad(mascota.getEdad());
            aux.setNombre(mascota.getNombre());
            return true;
        }
        return false;
    }
    
}
