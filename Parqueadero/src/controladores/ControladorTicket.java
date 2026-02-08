package controladores;

import java.util.ArrayList;
import modelo.Ticket;

public class ControladorTicket {
    
    ArrayList<Ticket> listaTickets;
    
    public ControladorTicket(){
        
        listaTickets = new ArrayList<>();
        
    }
    
    public boolean crearTicket(Ticket ticket){
        
        Ticket aux = buscarTicket(ticket.getId());
        if(aux==null&&listaTickets.size()<10){
            
            listaTickets.add(ticket);
            return true;
            
        }
        
        return false;
        
    }
    
    public Ticket buscarTicket(int id){
        
        for (int i = 0; i < listaTickets.size(); i++) {
            if(listaTickets.get(i).getId()==id){
                
                return listaTickets.get(i);
                
            }
        }
        
        return null;
        
    }
    
    public boolean eliminarTicket(int id){
        
        Ticket aux= buscarTicket(id);
        
        if(aux!=null){
            for (int i = 0; i < listaTickets.size(); i++) {
                if(listaTickets.get(i).getId()==id){
                    
                    listaTickets.remove(i);
                    return true;
                    
                }
            }
        }
        
        return false;
        
    }
}
