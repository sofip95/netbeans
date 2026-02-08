package modelo;
public class Carro extends Vehiculo {
    
    private int puertas;

    public Carro(int puertas, String placa, int cilindraje, String color) {
        super(placa, cilindraje, color);
        this.puertas = puertas;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    
}
