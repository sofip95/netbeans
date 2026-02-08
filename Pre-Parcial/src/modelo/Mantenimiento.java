package modelo;

public class Mantenimiento {
  
    private String id;
    private Vehiculo vehiculo;
    private double valorEstandar = 100000;

    public Mantenimiento(String id, Vehiculo vehiculo) {
        this.id = id;
        this.vehiculo = vehiculo;
    }
    
    public String getPlaca(){
        return vehiculo.getPlaca();
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public double getValorEstandar() {
        return valorEstandar;
    }

    public void setValorEstandar(double valorEstandar) {
        this.valorEstandar = valorEstandar;
    }

    public double costoTotal (){
        double total = 0;
        int cilindraje=vehiculo.getCilindraje();
        if(cilindraje==0){
             return -1;
        }else{
            if(cilindraje<250){
            total = valorEstandar-(valorEstandar*0.35);
        }else if(cilindraje>250&&cilindraje<1000){
            total = valorEstandar;
        }else if(cilindraje>1000&&cilindraje<2500){
            total = valorEstandar+(valorEstandar*0.45);
        }else if(cilindraje>2500){
            total = (valorEstandar+(valorEstandar*0.75))+20000;
        }
            return total;
        }
    }
    
    
}
