package modelo;
public class Carro extends Vehiculo{
  
    private int puerta;

    public Carro(int puerta, String placa, String modelo) {
        super(placa, modelo);
        this.puerta = puerta;
    }

    public int getPuerta() {
        return puerta;
    }

    public void setPuerta(int puerta) {
        this.puerta = puerta;
    }
    
    
}
