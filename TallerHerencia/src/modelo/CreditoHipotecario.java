package modelo;

import java.time.LocalDate;

public class CreditoHipotecario extends Credito{
    
    private LocalDate fechaSolicitud;
    private float avaluoComercial;
    private String direccion;
    private int estrato;

    public CreditoHipotecario(LocalDate fechaSolicitud, float avaluoComercial, String direccion, int estrato, String id, int numContrato, float montoTotal, int cantCuotas, Cliente cliente) {
        super(id, numContrato, montoTotal, cantCuotas,cliente);
        this.fechaSolicitud = fechaSolicitud;
        this.avaluoComercial = avaluoComercial;
        this.direccion = direccion;
        this.estrato = estrato;
    }
    
    
    public float getValorCuota(float montoTotal, int cantCuotas){
        
       float porcentaje;
            if(estrato<=3){
              porcentaje=(float) ((montoTotal *0.1)+0.2);
            }else{
              porcentaje = (float) ((montoTotal *0.1)+0.4);
            }
       float total =  (montoTotal/(cantCuotas+(montoTotal*porcentaje))); 
       return total;
       
    }
    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(int numContrato) {
        this.numContrato = numContrato;
    }

    public float getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(float montoTotal) {
        this.montoTotal = montoTotal;
    }

    public int getCantCuotas() {
        return cantCuotas;
    }

    public void setCantCuotas(int cantCuotas) {
        this.cantCuotas = cantCuotas;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public float getAvaluoComercial() {
        return avaluoComercial;
    }

    public void setAvaluoComercial(float avaluoComercial) {
        this.avaluoComercial = avaluoComercial;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getEstrato() {
        return estrato;
    }

    public void setEstrato(int estrato) {
        this.estrato = estrato;
    }
    
    
    
    
}
