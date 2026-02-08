package modelo;
public class Moto extends Vehiculo{
   
    private int casco;

    public Moto(int casco, String placa, String modelo) {
        super(placa, modelo);
        this.casco = casco;
    }

    public int getCasco() {
        return casco;
    }

    public void setCasco(int casco) {
        this.casco = casco;
    }
    
    
}
