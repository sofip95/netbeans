package controlador;
import java.util.ArrayList;
import modelo.Cliente;
import modelo.CreditoHipotecario;
import modelo.CreditoLibreInversion;
public class Controlador {
    
    private ArrayList<CreditoLibreInversion> listaCreditoLibre;
    private ArrayList<CreditoHipotecario> listaCreditoHipotecario;
    private ArrayList<Cliente> listaCliente;

    public Controlador(ArrayList<CreditoLibreInversion> listaCreditoLibre, ArrayList<CreditoHipotecario> listaCreditoHipotecario, ArrayList<Cliente> listaCliente) {
        this.listaCreditoLibre = listaCreditoLibre;
        this.listaCreditoHipotecario = listaCreditoHipotecario;
        this.listaCliente = listaCliente;
    }
    
    public ArrayList<CreditoLibreInversion> obtenerCreditoLibre(){
        return listaCreditoLibre;
    }
    public ArrayList<CreditoHipotecario> obtenerCreditoHipotecario(){
        return listaCreditoHipotecario;
    }
    public ArrayList<Cliente> obtenerCliente(){
        return listaCliente;
    }
    
    public boolean agregarCreditoLibre(CreditoLibreInversion creditoLibre){
        CreditoLibreInversion aux = buscarCreditoLibre(creditoLibre.getId());
        if(aux==null){
            listaCreditoLibre.add(aux);
            return true;
        }
        return false;
    }
    public CreditoLibreInversion buscarCreditoLibre(String id){
        for (int i = 0; i < listaCreditoLibre.size(); i++) {
            if(listaCreditoLibre.get(i).getId().equals(id)){
                return listaCreditoLibre.get(i);
            }
        }
            return null;
    }
    public boolean editarCreditoLibre(CreditoLibreInversion creditoLibre){
        CreditoLibreInversion aux = buscarCreditoLibre(creditoLibre.getId());
        
        for (int i = 0; i < listaCreditoLibre.size(); i++) {
            if(listaCreditoLibre.get(i).getId().equals(creditoLibre.getId())){
                aux.setId(creditoLibre.getId());
                aux.setNumContrato(creditoLibre.getNumContrato());
                aux.setMontoTotal(creditoLibre.getMontoTotal());
                aux.setCantCuotas(creditoLibre.getCantCuotas());
                aux.setCliente(creditoLibre.getCliente());
                aux.setValorDataCredito(creditoLibre.getValorDataCredito());
                return true;
            }
        }
        return false;
    }
    
    public boolean eliminarCreditoLibre(String id){
        for (int i = 0; i < listaCreditoLibre.size(); i++) {
            if(listaCreditoLibre.get(i).getId().equals(id)){
            listaCreditoLibre.remove(i);
            return true;
            }
        }
    return false;
    }
    
     
}
